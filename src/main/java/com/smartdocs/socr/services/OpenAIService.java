package com.smartdocs.socr.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.smartdocs.rest.service.LLMLoggingService;
import com.smartdocs.s1.model.PurchaseOrder;
import com.smartdocs.s1.repository.S1PurchaseOrderRepository;
import com.smartdocs.socr.model.helper.LLMLogs;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.smartdocs.azureopenai.dto.CompletionRequestDTO;
import com.smartdocs.azureopenai.dto.CompletionRequestDTO.Message;
import com.smartdocs.azureopenai.dto.CompletionRequestDTO.ResponseFormat;
import com.smartdocs.azureopenai.dto.CompletionResponseDTO;
import com.smartdocs.azureopenai.model.RfpAiPromptConfig;
import com.smartdocs.azureopenai.repository.RfpAiPromptConfigRepository;
import com.smartdocs.azureopenai.service.AzureOpenAiService;
import com.smartdocs.dto.openai.MatchedItems;
import com.smartdocs.s1.model.GLAccount;
//import com.smartdocs.dto.openai.Message;
//import com.smartdocs.dto.openai.ResponseFormat;
import com.smartdocs.socr.model.OcrProject;
import com.smartdocs.socr.model.helper.OpenAiLineItemDetermineConfig;
import com.smartdocs.socr.model.helper.SOCRResponseLineItem;
import com.smartdocs.socr.repository.OcrProjectRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OpenAIService {

	@Autowired
	private OcrProjectRepository ocrProjectRepository;

	@Value("${openai.secret.apikey}")
	private String openAiApiKey;

	@Value("${openai.model.completion}")
	private String modelName;

	@Value("${openai.completion.url}")
	private String openAiUrl;
	
	@Value("${openai.model.embeddging}")
	private String embeddingModel;
	
	@Value("${openai.embedding.url}")
	private String embeddingUrl;
	
	@Autowired
	private S1PurchaseOrderRepository purchaseOrderRepository;
	
	@Autowired
	private AzureOpenAiService azureOpenAiService;
	
	@Autowired
	private RfpAiPromptConfigRepository rfpAiPromptConfigRepository;

	@Autowired
	private LLMLoggingService llmLoggingService;


	public MatchedItems getLineItemMatchTestResponse(String invoiceData, List<String> purchaseOrderList, String projectId, String requestId, OcrProject ocrProject)
	        throws Exception {
		Map<String, String> listB = new HashMap<>();
		for (String poNoTemp : purchaseOrderList) {
			Optional<PurchaseOrder> purchaseOrder = purchaseOrderRepository.findByPurchaseOrderNumber(poNoTemp);
			if (purchaseOrder.isPresent()) {
				listB.put("PurchaseOrder no : " + poNoTemp,
						"lineItems of purchase order: " + purchaseOrder.get().getPoitms().toString());
			}
		}
		
	    Optional<OcrProject> ocrOptional = ocrProjectRepository.findById(projectId);
	    
	    if(ocrOptional.isPresent()) {
		    MatchedItems finalResponse = null;
		    CompletionRequestDTO completionRequestDTO = new CompletionRequestDTO();
			completionRequestDTO.setResponse_format(new ResponseFormat("json_object"));
			completionRequestDTO.setTemperature(0.1);
			OpenAiLineItemDetermineConfig openAiLineItemDetermineConfig = ocrOptional.get()
					.getOpenAiLineItemDetermineConfig();
			if(openAiLineItemDetermineConfig != null) {
				StringBuilder instruction = new StringBuilder();
				instruction.append(
						"You are an assistant that matches line items from an invoice to line items from a purchase order (PO) based on specified criteria.\n");
				instruction.append("Your task is to:\n");
				for (String s : openAiLineItemDetermineConfig.getInstructionList()) {
					instruction.append(s);
				}

				List<Message> messages = new ArrayList<>();
				// adding instruction
				messages.add(new Message("system", instruction.toString()));
				StringBuilder aboutContent = new StringBuilder();
				for (String s : openAiLineItemDetermineConfig.getContentDetails()) {
					aboutContent.append(s);
				}
				// adding content details.
				messages.add(new Message("system", aboutContent.toString()));

				StringBuilder responseContDes = new StringBuilder();
				for (String s : openAiLineItemDetermineConfig.getResponseFormatDetails()) {
					responseContDes.append(s);
				}

				// adding response format -
				messages.add(new Message("system", responseContDes.toString()));

				// adding original content
				messages.add(
						new Message("user", "Here is the unstructured invoice data (List A):\n```" + invoiceData + "```"));

				messages.add(
						new Message("user", "Here is the purchase order line item data (List B):\n```" + listB + "```"));

				completionRequestDTO.setMessages(messages);

				CompletionResponseDTO completionResponseDto = azureOpenAiService.generateCompletion("gpt-4o-mini",
						completionRequestDTO);
				String content = completionResponseDto.getChoices().get(0).getMessage().getContent();
				ObjectMapper objectMapper = new ObjectMapper();
				finalResponse = objectMapper.readValue(content, MatchedItems.class);

				if(ocrProject.isShowLlmLogs()){
					ObjectMapper mapper = new ObjectMapper();
					String request = mapper.writeValueAsString(completionRequestDTO);
					String response = mapper.writeValueAsString(completionResponseDto);
					LLMLogs llmLogs = new LLMLogs("LINE_ITEM_MATCH_PO", request, response);
					llmLoggingService.saveLogs(requestId,llmLogs);
				}
				return finalResponse;
			}

		} else {
			return null;
		}
		return null;
	   
	}
	
	public Map<String, List<String>> matchGlAccounts(List<GLAccount> glAccounts, List<SOCRResponseLineItem> lineFields)
			throws Exception {
		Optional<RfpAiPromptConfig> rfpAiPromptConfigOpt = rfpAiPromptConfigRepository.findByName("GL_ACCOUNT_IDENTIFICATION");
		if(rfpAiPromptConfigOpt.isEmpty()) throw new Exception("GL Account prompt config is not there");
		RfpAiPromptConfig rfpAiPromptConfig = rfpAiPromptConfigOpt.get();
		CompletionRequestDTO completionRequestDTO = new CompletionRequestDTO();
		completionRequestDTO.setResponse_format(new ResponseFormat(rfpAiPromptConfig.getResponseFormat()));
		completionRequestDTO.setTemperature(rfpAiPromptConfig.getTemperature());
		List<Message> messages = new ArrayList<>();

		for (String s : rfpAiPromptConfig.getMetaPrompt())
			messages.add(new Message("system", s));
		for (String s : rfpAiPromptConfig.getContextDetails())
			messages.add(new Message("system", s));
		messages.add(new Message("system", "here is the invoice content : " + lineFields.toString()));
		StringBuilder st = new StringBuilder();
		for (GLAccount gl : glAccounts) {
			st.append("{ accountNo: " + gl.getAccountNo());
			st.append("description: " + gl.getDescription());
			st.append("Description on which expenses should be matched: " + gl.getAiDescription());

			st.append("},");
		}
		messages.add(new Message("system",
				"here is the list and details of GL account and expense type : " + st.toString()));

		for (String s : rfpAiPromptConfig.getUserPrompt())
			messages.add(new Message("system", s));
		for (String s : rfpAiPromptConfig.getResponseFormatDetails())
			messages.add(new Message("system", s));
		completionRequestDTO.setMessages(messages);

		CompletionResponseDTO completionResponseDto = azureOpenAiService.generateCompletion("gpt-4o-mini",
				completionRequestDTO);
		String content = completionResponseDto.getChoices().get(0).getMessage().getContent();
		Map<String, List<String>> map = null;
		ObjectMapper objectMapper = new ObjectMapper();

		map = objectMapper.readValue(content, new TypeReference<Map<String, List<String>>>() {
		});

		return map;

	}

	
}
