package com.smartdocs.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.rest.service.OAuthClientService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Tag(name = "oauth2-controller")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/auth2")
public class Oauth2SignInController {

	@Autowired
	private OAuthClientService oauthClientService;
	
	@Autowired
	private ExceptionLogService exceptionLogService;
	
	/**
	 * This method initiates the OAuth2 sign-in process for a specific clientId and redirects the user to the OAuth2 signIn URL
	 * 
	 * @param httpServletResponse The HttpServletResponse used to redirect the user to the OAuth2 signIn URL
	 * 
	 * @param clientId The unique id of the OAuth2 client for which the signIn process is initiated
	 * 
	 */
	
	@GetMapping("/signin/{clientId}")
	public void oauth2SignIn(HttpServletResponse httpServletResponse, @PathVariable("clientId") String clientId,
			@RequestParam(required = false) String userEmail) {
		log.info("Oauth2SignInController -> /auth2/signin/{} : oauth2SignIn", clientId);
		String signInURL =oauthClientService.signInURL(clientId,userEmail);
		if(signInURL!=null) {
				try {
					httpServletResponse.sendRedirect(signInURL);
				} catch (IOException e) {
					log.error("IOException: {}", e.getMessage());
					e.printStackTrace();
					exceptionLogService.addLog("Oauth2SignInController", e, "oauth2SignIn");
				}
		}

	}
	
	/**
	 * This method handles redirection after OAuth2 authentication and validates the received response
	 * 
	 * It extracts the authentication code and state from the request parameters
	 * 
	 * @param request The HttpServletRequest containing the authentication code and state as request parameters
	 * 
	 * @param httpServletResponse The HttpServletResponse handles the response
	 * 
	 * @return {@link ResponseEntity} indicating the response of the OAuth2 authentication and token generation
	 * 
	 * @throws IOException If an error occurs while handling the HTTP response
	 */
	
	@GetMapping("/redirect")
	public ResponseEntity<?> redirect(HttpServletRequest request, HttpServletResponse httpServletResponse)
			throws IOException{
		log.info("Oauth2SignInController : /auth2/redirect -> redirect");
		String code = request.getParameter("code");
		String state = request.getParameter("state");
		try{
			oauthClientService.validateResponse(code,state);
			return new ResponseEntity<>("Access Token generated successfully!!", HttpStatus.OK);
		}catch (Exception e) {
			e.printStackTrace();
			exceptionLogService.addLog("Oauth2SignInController", e, "redirect");
		}
		return null;
	}
}
