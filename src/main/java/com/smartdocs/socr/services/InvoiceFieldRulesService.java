package com.smartdocs.socr.services;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.smartdocs.socr.model.MDIResponse;
import com.smartdocs.socr.model.MdiResponsePreview;
import com.smartdocs.socr.model.OCRRuleEngineLog;
import com.smartdocs.socr.model.OcrProject;
import com.smartdocs.socr.model.Rules;
import com.smartdocs.socr.model.SOCRResponse;
import com.smartdocs.socr.model.helper.OCRProjectFieldMapping;
import com.smartdocs.socr.model.helper.SOCRResponseField;
import com.smartdocs.socr.repository.OCRRuleEngineLogRepository;
import com.smartdocs.socr.repository.RulesRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InvoiceFieldRulesService {
	
	private final RulesRepository rulesRepository;
	private final RuleEngineService ruleEngineService;
	private final OCRRuleEngineLogRepository ocrRuleEngineLogRepository ;

	public SOCRResponse executeAllRules(SOCRResponse socrResponse, OcrProject ocrFieldProfile,MDIResponse mdiResponse,MdiResponsePreview mdiResponsePreview) {
		if (socrResponse.getHeaderFields() != null) {
			socrResponse.getHeaderFields().forEach(field -> {
				Optional<OCRProjectFieldMapping> ocrFieldMapping = ocrFieldProfile.getHeaderMappings().stream()
						.filter(mapping -> mapping.getDataField().equals(field.getName())).findFirst();
				executeAllRules(socrResponse, ocrFieldMapping, field,mdiResponse,mdiResponsePreview);

			});
		}
		if (socrResponse.getCustomFields() != null) {
			socrResponse.getCustomFields().forEach(field -> {
				Optional<OCRProjectFieldMapping> ocrFieldMapping = ocrFieldProfile.getCustomMappings().stream()
						.filter(mapping -> mapping.getDataField().equals(field.getName())).findFirst();
				executeAllRules(socrResponse, ocrFieldMapping, field,mdiResponse,mdiResponsePreview);

			});
		}
		if (socrResponse.getLineFields() != null) {
			socrResponse.getLineFields().forEach(line -> {
				line.getFields().forEach(field -> {
					Optional<OCRProjectFieldMapping> ocrFieldMapping = ocrFieldProfile.getLineMappings().stream()
							.filter(mapping -> mapping.getDataField().equals(field.getName())).findFirst();
					executeAllRules(socrResponse, ocrFieldMapping, field,mdiResponse,mdiResponsePreview);
				});

			});
		}
		return socrResponse;
	}

	private void executeAllRules(SOCRResponse socrResponse, Optional<OCRProjectFieldMapping> ocrFieldMapping,
			SOCRResponseField field, MDIResponse mdiResponse, MdiResponsePreview mdiResponsePreview) {
		if (ocrFieldMapping.isPresent() && ocrFieldMapping.get().getRules() != null) {
			ocrFieldMapping.get().getRules().forEach(ruleId -> {
				Optional<Rules> rule = rulesRepository.findById(ruleId);
				if (rule.isPresent()) {
					String newValue = ruleEngineService.execute(rule.get(), field,socrResponse,mdiResponse,mdiResponsePreview,ocrFieldMapping.get());
					if (newValue != null && !newValue.equals(field.getValue())) {

						OCRRuleEngineLog log = new OCRRuleEngineLog(socrResponse.getRequestId(), rule.get().getId(),
								field.getType(), field.getName(), field.getValue(), newValue);
						field.setValue(newValue);
						ocrRuleEngineLogRepository.save(log);

					}

				}

			});

		}
	}
}
