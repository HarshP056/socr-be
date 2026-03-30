package com.smartdocs.socr.services;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.socr.model.OpenAiPromptConfig;
import com.smartdocs.socr.repository.OpenAiPromptConfigRepository;

@Service
public class OpenAiPromptConfigService {

	private final OpenAiPromptConfigRepository repository;

    public OpenAiPromptConfigService(OpenAiPromptConfigRepository repository) {
        this.repository = repository;
    }


    public JsonResponse createConfig(OpenAiPromptConfig config) {
       repository.save(config);
       return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Open AI Prompt Config created", JsonResponse.STATUS_200);
    }

    public JsonResponse getConfigById(String promptName) {
        Optional<OpenAiPromptConfig> aiPromptOpt = repository.findByPromptName(promptName);
		if (aiPromptOpt.isPresent()) {
			return new JsonResponse(aiPromptOpt.get(), JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "AI Prompt Config not found.", JsonResponse.STATUS_404);
    }


    public JsonResponse updateConfig(String promptName, OpenAiPromptConfig config) {
    	Optional<OpenAiPromptConfig> aiPromptOpt = repository.findByPromptName(promptName);
        if (aiPromptOpt.isPresent()) {
            config.setPromptName(promptName);
            repository.save(config);
            return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Open AI Prompt Config updated", JsonResponse.STATUS_200);
        } else {
        	return new JsonResponse(JsonResponse.RESULT_FAILED, "AI Prompt Config Not Found",
					JsonResponse.STATUS_404);
        }
    }

    public JsonResponse deleteConfig(String promptName) throws Exception {
        long removeCount = repository.removeByPromptName(promptName);
		if (removeCount > 0) {
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "AI Prompt Config deleted successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED,
				"The requested resource could not be deleted because it was not found.", JsonResponse.STATUS_404);
    }
	
}
