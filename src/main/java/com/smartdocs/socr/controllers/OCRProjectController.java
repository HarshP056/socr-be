package com.smartdocs.socr.controllers;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.Optional;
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
import org.springframework.web.multipart.MultipartFile;

import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.dto.response.OCRConfigResponse;
import com.smartdocs.socr.dto.CustomFieldDto;
import com.smartdocs.socr.dto.OcrProjectDto;
import com.smartdocs.socr.model.OcrProject;
import com.smartdocs.socr.services.OcrProjectService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "ocr-project")
@CrossOrigin(origins = "*")
@RequestMapping("/ocrProject")
public class OCRProjectController {

	@Autowired
	private OcrProjectService ocrProjectService;

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER, example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PostMapping(value = "/create")
	public JsonResponse createOcrProject(@RequestBody OcrProjectDto ocrProjectDto) {
		return ocrProjectService.createOcrProject(ocrProjectDto);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER, example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/findAll")
	public List<OcrProject> getAllOcrProject() {
		return ocrProjectService.getAllOcrProject();
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER, example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/findById/{id}")
	public Optional<OcrProject> getOcrProjectById(@PathVariable String id) {
		return ocrProjectService.getOcrProjectById(id);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER, example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@DeleteMapping(value = "/delete/{id}")
	public JsonResponse deleteById(@PathVariable String id) {
		return ocrProjectService.remove(id);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER, example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/page")
	public Page<OcrProject> findOcrProjectPages(@RequestParam(name = "profileName", required = false) String name,
			@RequestParam("page") int page, @RequestParam("limit") int size, @RequestParam("order") String orderBy) {
		return ocrProjectService.findOcrProjectPages(name, page - 1, size, orderBy);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER, example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/names")
	public List<OCRConfigResponse> getAllNamesWithDeatils() {
		return ocrProjectService.getAllNames();
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER, example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PutMapping("/{id}")
	public JsonResponse updateOCRProject(@PathVariable String id, @RequestBody OcrProjectDto dto) {
		return ocrProjectService.updateOCRProject(id, dto);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER, example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PostMapping(value = "/duplicate/{id}")
	public JsonResponse createDuplicate(@PathVariable("id") String id) {
		return ocrProjectService.createDuplicate(id);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER, example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PutMapping(value = "/createCustomRule/{projectId}")
	public JsonResponse createCustomRule(@PathVariable("projectId") String projectId, @RequestBody CustomFieldDto customFieldDto) {
		return ocrProjectService.createCustomRule(customFieldDto,projectId);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER, example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PostMapping("/export")
	public ResponseEntity<byte[]> downloadOCRProjectData(
			@RequestParam(value = "projectNameOrGuid", required = false) String projectNameOrGuid,
			@RequestBody List<String> ids) throws IOException {
		Map<ByteArrayInputStream,String> byteInputStream = ocrProjectService.downloadOCRProjectData(projectNameOrGuid, ids);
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
			 
			headers.add("Content-Disposition", "attachment; filename=OCRProjects.zip");
			return ResponseEntity.ok().headers(headers).contentType(MediaType.APPLICATION_OCTET_STREAM).body(byteArrayOutputStream.toByteArray());
		}
		return ResponseEntity.noContent().build();
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PostMapping(value = "/upload")
	public JsonResponse uploadOCRProject(@RequestParam("file") MultipartFile multipartFile) throws IOException {
		InputStream inputStream = multipartFile.getInputStream();
		return ocrProjectService.convertExcelDataToOCRProject(inputStream);	
	}
	
	
}