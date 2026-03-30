package com.smartdocs.rest.controllers;

import java.util.List;
import java.util.Optional;

import com.smartdocs.security.service.UserPrincipal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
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

import com.smartdocs.dto.model.ChannelDto;
import com.smartdocs.dto.model.ChannelHeaderDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.Channels;
import com.smartdocs.rest.service.ChannelConfigService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "channel-config")
@CrossOrigin(origins = "*")
@RequestMapping("/channelConfig")
public class ChannelConfigController {
	
	@Autowired
	private ChannelConfigService channelConfigService;

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PostMapping(value = "/save")
	public JsonResponse save(@RequestBody ChannelDto channelDto) {
		return channelConfigService.create(channelDto);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PutMapping(value = "/{id}")
	public JsonResponse update(@Parameter(hidden = true) Authentication authentication, @PathVariable String id, @RequestBody ChannelDto channelDto) {
		UserPrincipal loggedInUser = (UserPrincipal) authentication.getPrincipal();
		return channelConfigService.updateChannelConfig(channelDto,id, loggedInUser);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/findAll")
	public List<Channels> findAll(){
		return channelConfigService.getAllChannels();
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/findById/{id}")
	public Optional<Channels> findById(@PathVariable String id){
		return channelConfigService.getById(id);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@DeleteMapping(value = "/deleteById/{id}")
	public JsonResponse deleteById(@PathVariable String id) {
		return channelConfigService.remove(id);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/page")
	public Page<Channels> findChannelPages(@RequestParam(name = "username", required = false) String username,
			@RequestParam(name = "type", required = false) String type,
			@RequestParam("page") int page,
			@RequestParam("limit") int size,
			@RequestParam("order") String orderBy){
		return channelConfigService.getChannelPages(username, type, orderBy,page-1,size);
	}
		
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/channelHeaderData")
	public Page<ChannelHeaderDto> findChannelHeaderData(
			@RequestParam(name = "order") String orderBy, 
			@RequestParam(name = "page") int pageIndex,
			@RequestParam(name = "limit") int pageSize){
		return channelConfigService.getChannelHeaderData(pageIndex-1, pageSize, orderBy);
	}
	
}