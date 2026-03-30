package com.smartdocs.rest.controllers;

import com.smartdocs.rest.service.LLMLoggingService;
import com.smartdocs.socr.model.LLMData;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/llmLogs")
public class LLMLogsController {

    @Autowired
    private LLMLoggingService llmLoggingService;

    @Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
    @PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
    @GetMapping("/{requestId}")
    public Optional<LLMData> getLLMLogs(@PathVariable String requestId) {
        return llmLoggingService.getLLMLogs(requestId);
    }
}
