package com.smartdocs.controller;

import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartdocs.dto.request.AuthenticationRequest;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.dto.response.JwtResponse;
import com.smartdocs.log.model.ApplicationLog;
import com.smartdocs.model.User;
import com.smartdocs.repository.ApplicationLogRepository;
import com.smartdocs.repository.UserRepository;
import com.smartdocs.security.jwt.JwtProvider;
import com.smartdocs.security.service.UserDetailsServiceImpl;
import com.smartdocs.security.service.UserPrincipal;
import com.smartdocs.service.util.HttpReqRespUtils;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Tag(name = "auth-controller")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private JwtProvider jwtProvider;
	@Autowired
	private UserDetailsServiceImpl userDetailService;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private ApplicationLogRepository applicationLogRepository;
	
	@Value("${dateformate}")
	private String dateformate;

	@Value("${dateAndTimeFormate}")
	private String dateAndTimeFormate;
	
	
	/**
	 * This method Authenticates a user by their username and password, generating a JWT token upon successful authentication
	 * 
	 * @param loginRequest as this authentication request containing the username and password
	 * 
	 * @return {@link ResponseEntity} containing a {@link JwtResponse}
	 * 
	 * @throws BadCredentialsException if the credentials are incorrect, an exception is thrown
	 * 
	 */
	
	@PostMapping("/signin")
	public ResponseEntity<JwtResponse> authenticateUser(@RequestBody AuthenticationRequest loginRequest) {
		log.info("AuthRestAPIs -> /auth/signin : authenticateUser");

		try {
						
			Authentication authentication = authenticationManager.authenticate(
	                new UsernamePasswordAuthenticationToken(
	                        loginRequest.getUsername(),
	                        loginRequest.getPassword()
	                )
	        );
			SecurityContextHolder.getContext().setAuthentication(authentication);
			UserPrincipal user = ((UserPrincipal) authentication.getPrincipal());
			String jwt = jwtProvider.generateJwtToken(authentication,
					HttpReqRespUtils.getClientIpAddressIfServletRequestExist());
			log.debug("Token generated for user : {}", user.getEmail());
			applicationLogRepository.save(new ApplicationLog("", ApplicationLog.TYPE_USER_SIGNIN, user.getEmail(), 
					user.getName() + " Successfully sign in ", "AuthController:authenticateUser()", "/auth/signin", 
					"User Logged in Successfully"));

			Optional<User> entity = userRepository.findFirstByEmail(loginRequest.getUsername());
			if (entity.isPresent()) {
				if(entity.get().getInvalidPasswordAttempts()>0) {
					entity.get().setInvalidPasswordAttempts(0);
				}
				entity.get().setAccessToken(jwt);
				userRepository.save(entity.get());
			}
			
			user.setDateAndTimeFormate(dateAndTimeFormate);
			user.setDateformate(dateformate);
			return ResponseEntity.ok(new JwtResponse(jwt, user, JwtResponse.LOGIN_BASIC_UP));
		}
		catch (BadCredentialsException ex) {
			log.info("BadCredentialsException during signin: {}", ex.getMessage());
			Optional<User> user = userRepository.findFirstByEmail(loginRequest.getUsername());
			if (user.isPresent()) {
				log.info("Update invalid password Attempt.");
				user.get().addInvalidPasswordAttempt();
				userRepository.save(user.get());
				throw new BadCredentialsException("INCORRECT_LOGIN_DETAIL___"+(7 - user.get().getInvalidPasswordAttempts()));
			} else {
				throw new BadCredentialsException("INCORRECT_LOGIN_DETAIL");
			}
		}
	}

	/**
	 * This method Logs out a user by deleting their access token
	 * 
	 * @param request The HttpServletRequest containing information about the request
	 * 
	 * @param authentication The authentication object represents the current login user
	 * 
	 * @return {@link ResponseEntity} containing {@link JsonResponse}
	 * 
	 */
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/signout")
	public ResponseEntity<JsonResponse> logout(HttpServletRequest request, @Parameter(hidden = true) Authentication authentication) {
		log.info("AuthRestAPIs -> /auth/signout : logout");
		JsonResponse jsonResponse = new JsonResponse();

		UserPrincipal loggedInUser = (UserPrincipal) authentication.getPrincipal();

		String app = request.getParameter("app");
		if (StringUtils.isBlank(app)) {
			app = "default";
		}

		if (loggedInUser != null) {
			boolean result = userDetailService.logoutDeleteToken(app, loggedInUser.getEmail());
			if (result) {
				log.info("User logged out successfully");
				jsonResponse.setResult("Logout successfully");
				jsonResponse.setStatus(JsonResponse.RESULT_SUCCESS);
			} else {
				log.info("Logged out failed");
				jsonResponse.setResult("Some issue in logout");
				jsonResponse.setStatus(JsonResponse.RESULT_FAILED);
			}
		} else {
			log.info("User logged out successfully");
			jsonResponse.setResult("Logout successfully");
			jsonResponse.setStatus(JsonResponse.RESULT_SUCCESS);
		}
		return ResponseEntity.ok(jsonResponse);
	}

}
