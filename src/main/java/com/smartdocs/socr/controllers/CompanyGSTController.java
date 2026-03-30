package com.smartdocs.socr.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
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
import com.smartdocs.socr.dto.CompanyGSTNumbersDto;
import com.smartdocs.socr.model.CompanyGSTNumbers;
import com.smartdocs.socr.services.CompanyGSTService;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Tag(name = "gst")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping(value = "/gst")
@RequiredArgsConstructor
public class CompanyGSTController {
	
	@Autowired
	private CompanyGSTService gstService;
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@PostMapping(value = "/create")
	public JsonResponse createGST(@RequestBody CompanyGSTNumbersDto dto) {
		log.info("Create GST for corresponding Id:{}");
		return gstService.createGST(dto);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@PutMapping(value = "/{id}")
	public JsonResponse updateGST(@PathVariable("id") String id,@RequestBody CompanyGSTNumbersDto dto) {
		log.info("Update GST for corresponding Id:{}", id);
		return gstService.updateGST(id, dto);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/{id}",  produces = MediaType.APPLICATION_JSON_VALUE)
	public JsonResponse getGSTById(@PathVariable("id") String id) {
		log.info("Get GST");
		return gstService.getGSTById(id);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@DeleteMapping(value = "/delete/{id}")
	public JsonResponse deleteGST(@PathVariable("id") String id) {
		log.info("Delete GST for corresponding Id:{}", id);
		return gstService.deleteGST(id);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER, example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/page")
	public Page<CompanyGSTNumbers> findGSTPages(@RequestParam(name = "gstNo", required = false) String gstNo,
			@RequestParam(name = "logicalSystem", required = false) String logicalSystem,
			@RequestParam("page") int page, @RequestParam("limit") int size, @RequestParam("order") String orderBy) {
		return gstService.findGSTPages(gstNo, logicalSystem, page - 1, size, orderBy);
	}

}
