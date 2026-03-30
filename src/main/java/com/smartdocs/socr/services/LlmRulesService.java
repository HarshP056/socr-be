package com.smartdocs.socr.services;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.socr.dto.LlmRuleRequestDto;
import com.smartdocs.socr.model.LlmRules;
import com.smartdocs.socr.repository.LlmRulesRepository;

@Service
public class LlmRulesService {

	@Autowired
	private LlmRulesRepository llmRulesRepository;

	public Map<String, List<String>> getUserPromptsByProjectAndVendor(String projectId, String vendorId) {
		List<LlmRules> rules = llmRulesRepository.findByProjectIdAndVendorId(projectId, vendorId);

		Map<String, List<String>> rulePromptMap = new LinkedHashMap<>();

		if (rules != null) {
			for (LlmRules rule : rules) {
				if (rule != null && rule.getUserPrompt() != null) {
					rulePromptMap.put(rule.getId(), rule.getUserPrompt());
				}
			}
		}

		return rulePromptMap;
	}

	public JsonResponse saveOrUpdate(LlmRuleRequestDto llmRuleRequestDto) {
		return llmRulesRepository
				.findById(llmRuleRequestDto.getId())
				.map(existing -> {
					existing.setUserPrompt(llmRuleRequestDto.getUserPrompts());
					existing.setRuleType("LLM_RULE");
					existing.setVendorSpecific(true);
					existing.setRuleName(llmRuleRequestDto.getRuleName());
					existing.setVendorName(llmRuleRequestDto.getVendorName());
					existing.setLineEnabled(llmRuleRequestDto.isLineEnabled());
					llmRulesRepository.save(existing);
					return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Updated successfully",
							JsonResponse.STATUS_200);
				}).orElseGet(() -> {
					LlmRules newRule = new LlmRules();
					newRule.setProjectId(llmRuleRequestDto.getProjectId());
					newRule.setVendorId(llmRuleRequestDto.getVendorId());
					newRule.setUserPrompt(llmRuleRequestDto.getUserPrompts());
					newRule.setRuleType("LLM_RULE");
					newRule.setVendorSpecific(true);
					newRule.setRuleName(llmRuleRequestDto.getRuleName());
					newRule.setVendorName(llmRuleRequestDto.getVendorName());
					newRule.setLineEnabled(llmRuleRequestDto.isLineEnabled());
					llmRulesRepository.save(newRule);
					return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Successfully Created",
							JsonResponse.STATUS_200);
				});
	}

	public Page<LlmRules> listRules(String ruleName, int page, int size, String sortBy, String dir) {
		int pageIndex = Math.max(page, 1) - 1;
		Sort.Direction direction = Sort.Direction.fromString(dir);
		Pageable pageable = PageRequest.of(pageIndex, size, Sort.by(direction, sortBy));

		if (ruleName == null || ruleName.isBlank()) {
			return llmRulesRepository.findAll(pageable);
		} else {
			return llmRulesRepository.findByRuleNameContainingIgnoreCase(ruleName, pageable);
		}
	}

	public List<LlmRules> getRuleByProjectAndVendor(String projectId, String vendorId) {
		return llmRulesRepository.findByProjectIdAndVendorId(projectId, vendorId);
	}

	public JsonResponse deleteRule(String id) {
		Optional<LlmRules> opt = llmRulesRepository.findById(id);

		if (opt.isEmpty()) {
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Rule does not exist",
					JsonResponse.STATUS_200);
		}
		llmRulesRepository.delete(opt.get());
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Rule deleted successfully.",
				JsonResponse.STATUS_200);
	}

}