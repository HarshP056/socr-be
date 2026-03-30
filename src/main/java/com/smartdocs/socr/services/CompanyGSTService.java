package com.smartdocs.socr.services;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.smartdocs.dao.CommonDao;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.service.util.GeneralUtil;
import com.smartdocs.socr.dto.CompanyGSTNumbersDto;
import com.smartdocs.socr.model.CompanyGSTNumbers;
import com.smartdocs.socr.repository.CompanyGstRepository;

@Service
public class CompanyGSTService {
	
	@Autowired
	private CompanyGstRepository companyGstRepository;
	
	@Autowired
	private CommonDao commonDao;

	public JsonResponse createGST(CompanyGSTNumbersDto dto) {
		if (dto != null) {
			CompanyGSTNumbers companyGSTNumbers = new CompanyGSTNumbers(dto);
			Optional<CompanyGSTNumbers> gstExists = companyGstRepository.findByGstNo(dto.getGstNo());
			if(gstExists.isPresent()) {
				return new JsonResponse(JsonResponse.RESULT_FAILED, "GST Number already exists",JsonResponse.STATUS_400);
			}
			companyGstRepository.save(companyGSTNumbers);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "GST created successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "The provided data is null.", JsonResponse.STATUS_404);
	}

	public JsonResponse updateGST(String id, CompanyGSTNumbersDto dto) {
		if (companyGstRepository.existsById(id) && dto != null) {
			CompanyGSTNumbers companyGSTNumbers = new CompanyGSTNumbers(dto);
			companyGSTNumbers.setId(id);
			companyGstRepository.save(companyGSTNumbers);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "GST updated successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "The provided data is null.", JsonResponse.STATUS_404);
	}

	public JsonResponse getGSTById(String id) {
		Optional<CompanyGSTNumbers> companyOptional = companyGstRepository.findById(id);
		if (companyOptional.isPresent()) {
			return new JsonResponse(companyOptional.get(), JsonResponse.RESULT_SUCCESS, "GST found.",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "GST not found.",
				JsonResponse.STATUS_200);
	}

	public JsonResponse deleteGST(String id) {
		companyGstRepository.deleteById(id);
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "GST deleted successfully",
				JsonResponse.STATUS_200);
	}

	public Page<CompanyGSTNumbers> findGSTPages(String gstNo, String logicalSystem, int pageIndex, int size, String orderBy) {
		Map<String, Object> queryParam = new HashMap<>();
		if (!StringUtils.isBlank(gstNo)) {
			queryParam.put("gstNo", gstNo);
		}
		if (!StringUtils.isBlank(logicalSystem)) {
			queryParam.put("logicalSystem", logicalSystem);
		}

		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, pageIndex, size);
		return commonDao.findGSTPages(queryParam, pageable);
	}

}