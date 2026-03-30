package com.smartdocs.socr.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.service.util.GeneralUtil;
import com.smartdocs.socr.dto.RulesDto;
import com.smartdocs.socr.dto.TestRuleRequest;
import com.smartdocs.socr.model.Rules;
import com.smartdocs.socr.services.RulesService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "rules")
@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/rules")
public class RulesController {

	@Autowired
	private RulesService rulesService;

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER, example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PostMapping("/create")
	public JsonResponse createRuleSet(@RequestBody RulesDto rulesDto, @RequestParam("projectId") String projectId) {
		return rulesService.createRuleSet(rulesDto, projectId);

	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER, example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/findAll")
	public List<Rules> getAllRules() {
		return rulesService.getAllRules();
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER, example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/{id}")
	public Rules getRulesById(@PathVariable(value = "id") String id) {
		return rulesService.getRulesById(id);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER, example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@DeleteMapping(value = "/{id}")
	public JsonResponse removeRulesById(@PathVariable(value = "id") String id) {
		return rulesService.removeRulesById(id);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER, example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PutMapping(value = "/{id}")
	public JsonResponse updateRules(@PathVariable(value = "id") String id, @RequestBody RulesDto rulesDto,
			@RequestParam("projectId") String projectId) {
		return rulesService.updateRules(id, rulesDto, projectId);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER, example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/getAll")
	public Page<Rules> getAllRulesPage(@RequestParam(value = "projectId", required = false) String projectId,
			@RequestParam(value = "page") int page, @RequestParam(value = "limit") int size,
			@RequestParam(value = "order") String orderBy) {
		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, page - 1, size);
		return rulesService.getAllRulesPage(projectId, pageable);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER, example = "Bearer access_token")
	@GetMapping("/ruleEngineLog/{requestId}")
	public JsonResponse getRuleEngineLog(@PathVariable("requestId") String requestId) {
		return rulesService.getRuleEngineLog(requestId);
	}
	
//	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
//	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PostMapping(value = "/test/{id}")
	public JsonResponse testRule(@PathVariable(value = "id") String id,@RequestBody TestRuleRequest request ) {
		return rulesService.test(id,request);
	}
	
}
