package com.smartdocs.rest.service;

import com.smartdocs.socr.model.LLMData;
import com.smartdocs.socr.model.helper.LLMLogs;
import com.smartdocs.socr.repository.LLMDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LLMLoggingService {

    @Autowired
    private LLMDataRepository llmDataRepository;

    public void saveLogs(String requestId, LLMLogs llmLogs){
        if(llmDataRepository.existsById(requestId)){
            LLMData llmData = llmDataRepository.findById(requestId).orElse(null);
            if (llmData != null) {
                llmData.getLlmLogs().add(llmLogs);
                llmDataRepository.save(llmData);
            }
        } else {
            LLMData llmData = new LLMData();
            llmData.setRequestId(requestId);
            llmData.setLlmLogs(List.of(llmLogs));
            llmDataRepository.save(llmData);
        }
    }

    public Optional<LLMData> getLLMLogs(String requestId) {
        return llmDataRepository.findById(requestId);
    }
}
