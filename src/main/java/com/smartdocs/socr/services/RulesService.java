package com.smartdocs.socr.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.smartdocs.dao.SequenceDao;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.DocIdRange;
import com.smartdocs.socr.dao.RulesDao;
import com.smartdocs.socr.dto.RulesDto;
import com.smartdocs.socr.dto.TestRuleRequest;
import com.smartdocs.socr.model.OCRReqExecutionLog;
import com.smartdocs.socr.model.OcrProject;
import com.smartdocs.socr.model.Rules;
import com.smartdocs.socr.model.helper.SOCRResponseField;
import com.smartdocs.socr.repository.OCRReqExecutionLogRepository;
import com.smartdocs.socr.repository.OcrProjectRepository;
import com.smartdocs.socr.repository.RulesRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RulesService {

	private final OcrProjectRepository ocrProjectRepository;
	private final RulesRepository rulesRepository;
	private final RulesDao rulesDao;
	private final SequenceDao sequenceDao;
	private final OCRReqExecutionLogRepository ocrReqExecutionLogRepository;
	private final RuleEngineService ruleEngineService;

	public JsonResponse createRuleSet(RulesDto rulesDto, String projectId) {
		Optional<OcrProject> project = ocrProjectRepository.findById(projectId);
		if (!project.isPresent()) {
			return new JsonResponse(JsonResponse.RESULT_FAILED, "OCR Field Profile not found", JsonResponse.STATUS_404);
		}

		List<Rules> rules = new ArrayList<>();
		if (rulesDto != null) {
			Rules rule = new Rules();
			rule.setId(sequenceDao.getNextSequenceIdString(DocIdRange.SEQUENCE_RULES));
			BeanUtils.copyProperties(rulesDto, rule);
			rule.setProjectId(projectId);
			rulesRepository.save(rule);
			rules.add(rule);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "RuleSet created successfully",
					JsonResponse.STATUS_200);
		}

		return new JsonResponse(JsonResponse.RESULT_FAILED, "Provided data is null", JsonResponse.STATUS_400);

	}

	public List<Rules> getAllRules() {
		return rulesRepository.findAll();
	}

	public Rules getRulesById(String id) {
		Optional<Rules> rules = rulesRepository.findById(id);
		return rules.isPresent() ? rules.get() : null;
	}

	public JsonResponse removeRulesById(String id) {
		Optional<Rules> rulesOptional = rulesRepository.findById(id);

		if (rulesOptional.isPresent()) {
			Rules rules = rulesOptional.get();
			rulesRepository.delete(rules);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Rules deleted successfully", JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, JsonResponse.STATUS_404);
	}

	public JsonResponse updateRules(String id, RulesDto rulesDto, String projectId) {
		if (rulesRepository.existsById(id) && rulesDto != null) {
			Rules rules = new Rules(rulesDto);
			rules.setId(id);
			rules.setProjectId(projectId);
			rulesRepository.save(rules);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Rules Successfully updated", JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "Requested resosurce with %id not present",
				JsonResponse.STATUS_400);
	}

	public Page<Rules> getAllRulesPage(String projectId, Pageable pageable) {
		return rulesDao.findAll(projectId, pageable);
	}

	public JsonResponse getRuleEngineLog(String requestId) {

		List<OCRReqExecutionLog> ocrExecutionLog = ocrReqExecutionLogRepository.findByRequestId(requestId);
		if (ocrExecutionLog != null) {
			return new JsonResponse(ocrExecutionLog, JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "Invalid requestId.", JsonResponse.STATUS_404);

	}

	public JsonResponse test(String id, TestRuleRequest request) {
		Optional<Rules> rules = rulesRepository.findById(id);
		SOCRResponseField field = new SOCRResponseField();
		field.setValue(request.getValue());
		if (rules.isPresent()) {
			String result = ruleEngineService.execute(rules.get(), field, null,null,null,null);
			if (result != null && !result.isEmpty()) {
				request.setResponse(result);
				return new JsonResponse(request, JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
			} else {
				return new JsonResponse(JsonResponse.RESULT_FAILED, "Rule execution failed", JsonResponse.STATUS_404);
			}
		} else {
			return new JsonResponse(JsonResponse.RESULT_FAILED, "Rule not found", JsonResponse.STATUS_404);
		}
	}
}
