package com.smartdocs.rest.controllers;

import java.util.ArrayList;
import java.util.List;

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

import com.smartdocs.dto.model.UpdatePasswordDto;
import com.smartdocs.dto.model.UserDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.User;
import com.smartdocs.rest.service.UserService;
import com.smartdocs.security.service.UserPrincipal;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Tag(name = "user-controller", description = "User")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/users")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN')")
	@PostMapping
	public JsonResponse create(@Parameter(hidden = true) Authentication authentication,@RequestBody UserDto dto) {
		log.info("User is created");
		UserPrincipal logedInUser = (UserPrincipal) authentication.getPrincipal();
		if(logedInUser.isSystemAdmin() && logedInUser.isBusinessAdmin() && logedInUser.isCompanyUser() 
				&& User.ROLE_SUPER_ADMIN.equalsIgnoreCase(dto.getRole()) ) {
			return new JsonResponse(JsonResponse.RESULT_FAILED, "You are not authorised to create Super Admin.", JsonResponse.STATUS_401);
		}
		return userService.create(dto);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/{id}")
	public User get(@Parameter(hidden = true) Authentication authentication,@PathVariable String id) {
		log.info("get User for corresponding Id:{}",id);
		return userService.getUserById(id);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/page")
	public Page<User> getAll(@Parameter(hidden = true) Authentication authentication,@RequestParam(name = "query", required = false) String query,
			@RequestParam(name = "role", required = false) String role,
			@RequestParam(name = "order") String orderBy, 
			@RequestParam(name = "page") int pageIndex,
			@RequestParam(name = "limit") int pageSize) {
		log.info("gets all Users");
		return userService.getAllUsers(query,role, pageIndex - 1, pageSize, orderBy);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN')")
	@PutMapping("/{id}")
	public JsonResponse update(@Parameter(hidden = true) Authentication authentication,@PathVariable String id, @RequestBody UserDto dto) {
		log.info("update User for corresponding Id:{}",id);
		UserPrincipal logedInUser = (UserPrincipal) authentication.getPrincipal();
		return userService.updateUser(logedInUser,id, dto);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN')")
	@DeleteMapping("/{id}")
	public JsonResponse delete(@Parameter(hidden = true) Authentication authentication,@PathVariable String id) {
		log.info("delete User for corresponding Id:{}",id);
		UserPrincipal logedInUser = (UserPrincipal) authentication.getPrincipal();
		return userService.deleteUser(logedInUser,id);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/getAllRoles")
	public List<String> getAllRoles(){
		log.info("Get all roles");
		List<String> roles = new ArrayList<>();
		roles.add(User.ROLE_SUPER_ADMIN);
		roles.add(User.ROLE_SYSTEM_ADMIN);
		roles.add(User.ROLE_BUSINESS_ADMIN);
		roles.add(User.ROLE_COMPANY_USER);
		return roles;
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN')")
	@PutMapping("/update/password")
	public JsonResponse updatePassword(@Parameter(hidden = true) Authentication authentication, @RequestBody UpdatePasswordDto updatePasswordDto) {
		log.info("Update Password");
		UserPrincipal logedInUser = (UserPrincipal) authentication.getPrincipal();
		return userService.updatePassword(logedInUser, updatePasswordDto);
	}
}
