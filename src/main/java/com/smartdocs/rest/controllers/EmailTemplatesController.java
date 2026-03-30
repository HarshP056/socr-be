package com.smartdocs.rest.controllers;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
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

import com.smartdocs.constant.EmailTemplatesConstants;
import com.smartdocs.dto.model.EmailTemplatesDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.EmailTemplates;
import com.smartdocs.rest.service.EmailTemplatesService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Tag(name = "email-templates")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping(value = "/email-templates", produces = "application/json")
public class EmailTemplatesController {

	@Autowired
	private EmailTemplatesService emailTemplatesService;

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PostMapping
	public JsonResponse create(@RequestBody EmailTemplatesDto dto) {
		log.info("EmailTemplates is created");
		return emailTemplatesService.createEmailTemplates(dto);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PutMapping("/{id}")
	public JsonResponse update(@PathVariable String id, @RequestBody EmailTemplatesDto dto) {
		log.info("update EmailTemplate for corresponding id:{}", id);
		return emailTemplatesService.updateEmailTemplates(id, dto);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/page")
	public Page<EmailTemplates> getAll(@RequestParam(name = "type", required = false) String type,
			@RequestParam(name = "order") String orderBy, @RequestParam(name = "page") int pageIndex,
			@RequestParam(name = "limit") int pageSize) {
		log.info("gets all EmailTemplates");
		return emailTemplatesService.getAll(type, pageIndex - 1, pageSize, orderBy);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/getAll")
	public List<EmailTemplates> getAllEmailTemplates() {
		return emailTemplatesService.getAllEmailTemplates();
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/{id}")
	public JsonResponse getById(@PathVariable String id) {
		log.info("get EmailTemplate for corresponding id:{}", id);
		return emailTemplatesService.getById(id);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/getAllEmailTemplateTypes")
	public List<String> getAllEmailTemplateTypes() {
		return Arrays.asList(EmailTemplatesConstants.OCR_SUCCESS, EmailTemplatesConstants.OCR_NO_ATTACHMENT,
				EmailTemplatesConstants.OCR_FILE_SIZE_EXCEEDED, EmailTemplatesConstants.OCR_NON_SUPPORTED_FILE,
				EmailTemplatesConstants.ALERT_LICENSE_EMAIL, EmailTemplatesConstants.LICENSE_EXHAUSTED, 
				EmailTemplatesConstants.EMAIL_SUBJECT_VALIDATION, EmailTemplatesConstants.SMARTSTORE_UPLOAD_FAILED,
				EmailTemplatesConstants.OCR_NOTIFICATION_TO_SUPPORT_ON_INV_STUCK);
	}

	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@DeleteMapping("/{id}")
	public JsonResponse delete(@PathVariable String id) {
		log.info("delete EmailTemplates for corresponding id:{}", id);
		return emailTemplatesService.deleteEmailTemplates(id);
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PostMapping("/export")
	public ResponseEntity<byte[]> downloadEmailTemplatesData(@RequestBody List<String> ids) throws IOException {
		Map<ByteArrayInputStream,String> byteInputStream = emailTemplatesService.downloadEmailTemplatesData(ids);
		HttpHeaders headers = new HttpHeaders();
		if (byteInputStream != null && !byteInputStream.isEmpty()) {
			ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
			 
			 try (ZipOutputStream zipOutputStream = new ZipOutputStream(byteArrayOutputStream)) {
				 int  count=1;
				 for(Map.Entry getInputStream:byteInputStream.entrySet()) {
	                InputStream inputStream =  (ByteArrayInputStream) getInputStream.getKey();
	            
	                zipOutputStream.putNextEntry(new ZipEntry(getInputStream.getValue()+" ("+count+")"+".xlsx"));
	                count++;
	                byte[] buffer = new byte[1024];
	                int len;
	                while ((len = inputStream.read(buffer)) > 0) {
	                    zipOutputStream.write(buffer, 0, len);
	                }
	                
	                zipOutputStream.closeEntry();
	                
	             }
		        }
			 
			headers.add("Content-Disposition", "attachment; filename=EmailTemplates.zip");
			return ResponseEntity.ok().headers(headers).contentType(MediaType.APPLICATION_OCTET_STREAM).body(byteArrayOutputStream.toByteArray());
		}
		return ResponseEntity.noContent().build();
	}
	
}
