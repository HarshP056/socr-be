package com.smartdocs.socr.controllers;

import java.util.List;
import java.util.Map;

import com.smartdocs.socr.model.LlmRules;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.socr.dto.LlmRuleRequestDto;
import com.smartdocs.socr.services.LlmRulesService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "ocr-project")
@CrossOrigin(origins = "*")
@RequestMapping("/ocrProject/lm-rule")
public class LlmRuleController {

	@Autowired
	private LlmRulesService llmRulesService;

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER, example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PostMapping(value = "/create")
	public JsonResponse createOcrProject(@RequestBody LlmRuleRequestDto llmRuleRequestDto) {
		return llmRulesService.saveOrUpdate(llmRuleRequestDto);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER, example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@GetMapping(value = "/getByProject")
	public Map<String, List<String>> getByProjectAndVendor(@RequestParam String projectId, @RequestParam String vendorId) {
		return llmRulesService.getUserPromptsByProjectAndVendor(projectId,vendorId);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER, example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@GetMapping("/getRules")
	public Page<LlmRules> getRules(@RequestParam(required = false) String ruleName,
								   @RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "10") int size,
								   @RequestParam(defaultValue = "ruleName") String sortBy, @RequestParam(defaultValue = "ASC") String dir) {
		return llmRulesService.listRules(ruleName, page, size, sortBy, dir);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER, example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@GetMapping("/getRule")
	public List<LlmRules> getRule(@RequestParam String projectId, @RequestParam String vendorId)  {
		return llmRulesService.getRuleByProjectAndVendor(projectId, vendorId);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER, example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@DeleteMapping("/deleteRule/{id}")
	public JsonResponse deleteRule(@PathVariable String id) {
		return llmRulesService.deleteRule(id);
	}

}