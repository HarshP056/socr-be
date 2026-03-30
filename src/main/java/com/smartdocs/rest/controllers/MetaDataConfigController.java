package com.smartdocs.rest.controllers;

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
import com.smartdocs.dto.model.MetaDataConfigDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.MetaDataConfig;
import com.smartdocs.rest.service.MetaDataConfigService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "metaData-config")
@CrossOrigin(origins = "*")
@RequestMapping("/metaDataConfig")
public class MetaDataConfigController {

	@Autowired
	private MetaDataConfigService metaDataConfigService;

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PostMapping(value = "/create")
	public JsonResponse createMetaDataConfig(@RequestBody MetaDataConfigDto metaMapperConfigDto) {
		return metaDataConfigService.createMetaDataConfig(metaMapperConfigDto);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/findAll")
	public List<MetaDataConfig> getAllMetaDataConfig() {
		return metaDataConfigService.getAllMetaDataConfig();
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/findById/{id}")
	public Optional<MetaDataConfig> getMetaMapperConfigById(@PathVariable String id) {
		return metaDataConfigService.getMetaMapperConfigById(id);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@DeleteMapping(value = "delete/{id}")
	public JsonResponse deleteById(@PathVariable String id) {
		return metaDataConfigService.remove(id);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/page")
	public Page<MetaDataConfig> findMetaMapperConfigPages(@RequestParam(name = "name", required = false) String name,
			@RequestParam("page") int page, @RequestParam("limit") int size, @RequestParam("order") String orderBy) {
		return metaDataConfigService.findMetaMapperConfigPages(name, page - 1, size, orderBy);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PutMapping(value = "/{id}")
	public JsonResponse updateMetaMapperConfig(@PathVariable String id,@RequestBody MetaDataConfigDto metaMapperConfigDto) {
		return metaDataConfigService.updateMetaMapperConfig(metaMapperConfigDto, id);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/findByName/{name}")
	public Optional<MetaDataConfig> getMetaMapperConfigByName(@PathVariable String name) {
		return metaDataConfigService.getMetaMapperConfigByName(name);
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PostMapping("/export")
	public ResponseEntity<byte[]> downloadMetaDataMapping(
			@RequestParam(value = "name", required = false) String name,
			@RequestBody List<String> ids) throws IOException {
		Map<ByteArrayInputStream,String> byteInputStream = metaDataConfigService.downloadMetaDataMapping(name, ids);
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
			 
			headers.add("Content-Disposition", "attachment; filename=MetaData Field Mapping.zip");
			return ResponseEntity.ok().headers(headers).contentType(MediaType.APPLICATION_OCTET_STREAM).body(byteArrayOutputStream.toByteArray());
		}
		return ResponseEntity.noContent().build();
	}

}
