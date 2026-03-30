package com.smartdocs.socr.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.socr.model.OpenAiPromptConfig;
import com.smartdocs.socr.services.OpenAiPromptConfigService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;

@RestController
@RequestMapping("/api/prompt-configs")
public class OpenAiPromptConfigController {

    private final OpenAiPromptConfigService service;

    public OpenAiPromptConfigController(OpenAiPromptConfigService service) {
        this.service = service;
    }

    @Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
    @PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
    @PostMapping
    public JsonResponse createConfig(@RequestBody OpenAiPromptConfig config) {
        return service.createConfig(config); 
    }

    @Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
    @GetMapping("/{promptName}")
    public JsonResponse getConfigById(@PathVariable String promptName) throws Exception {
    	return service.getConfigById(promptName);
    }

    @Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
    @PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
    @PutMapping("/{promptName}")
    public JsonResponse updateConfig(
            @PathVariable String promptName,
            @RequestBody OpenAiPromptConfig config) {
        return service.updateConfig(promptName, config);
    }

    @Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
    @PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
    @DeleteMapping("/{promptName}")
    public JsonResponse deleteConfig(@PathVariable String promptName) throws Exception {
    	return service.deleteConfig(promptName);
    }
}
