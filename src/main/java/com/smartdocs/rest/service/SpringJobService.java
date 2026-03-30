package com.smartdocs.rest.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.smartdocs.dto.model.SpringJobDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.log.model.SpringJobLog;
import com.smartdocs.model.SpringJobDetail;
import com.smartdocs.repository.SpringJobLogRepository;
import com.smartdocs.repository.SpringJobRepository;
import com.smartdocs.service.util.GeneralUtil;

@Service
public class SpringJobService {

	@Autowired
	private SpringJobRepository springJobRepository;
	
	@Autowired
	private SpringJobLogRepository springJobLogRepository;
	
	public JsonResponse scheduling(SpringJobDto springJobDto) {
		if (springJobDto != null) {
			springJobDto.setJobName(UUID.randomUUID().toString());
			springJobRepository.save(new SpringJobDetail(springJobDto));
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Action perform successfully.",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "Job Name is empty.", JsonResponse.STATUS_500);
	}

	public Page<SpringJobDetail> getAll(int page, int size, String orderBy) {
		return springJobRepository.findAll(GeneralUtil.getSortPageRequest(orderBy, page, size));
	}

	public Page<SpringJobLog> getLogs(String jobName, int page, int size, String orderBy) {
		return springJobLogRepository.findByJobId(jobName,GeneralUtil.getSortPageRequest(orderBy, page, size));
	}

}
