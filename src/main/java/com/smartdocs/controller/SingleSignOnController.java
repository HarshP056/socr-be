package com.smartdocs.controller;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.google.api.client.googleapis.auth.oauth2.GoogleBrowserClientRequestUrl;
import com.smartdocs.constant.OAuthConstants;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.dto.response.JwtResponse;
import com.smartdocs.model.SSOClientConfig;
import com.smartdocs.model.User;
import com.smartdocs.repository.SSOClientConfigRepository;
import com.smartdocs.repository.UserRepository;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.rest.service.OauthUtils;
import com.smartdocs.rest.service.UserService;
import com.smartdocs.security.jwt.JwtProvider;
import com.smartdocs.security.service.GoogleHttpHelper;
import com.smartdocs.security.service.UserPrincipal;
import com.smartdocs.service.util.HttpReqRespUtils;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/sso")
public class SingleSignOnController {
	
	@Value("${dateformate}")
	private String dateformat;

	@Value("${dateAndTimeFormate}")
	private String dateAndTimeFormat;
	
	public static final String API_HOST = "graph.microsoft.com/v1.0/me";
	public static final String DEFAULT_SCHEME = "https";

	@Autowired
	private SSOClientConfigRepository ssoClientConfigRepository;
	
	@Autowired
	private GoogleHttpHelper googleHttpHelper;
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private JwtProvider jwtProvider;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private ExceptionLogService exceptionLogService;
	
	@GetMapping("/google/signin")
	public void newToGoogleAuthSignin(HttpServletResponse httpServletResponse) 
	{
		SSOClientConfig googleClientConfig = ssoClientConfigRepository.findByType(SSOClientConfig.TYPE_GOOGLE);
		String callback = googleClientConfig.getRedirectURI();
		String csvScopes = googleClientConfig.getScope();
		List<String> scopes = Arrays.asList(csvScopes.split(","));
		String url = new GoogleBrowserClientRequestUrl(googleClientConfig.getClientId(), callback,
				scopes).set("access_type", "offline")
								.set("response_type", "code").set("prompt", "consent").build();

		try {
			httpServletResponse.sendRedirect(url);
		} catch (IOException e) {
			e.printStackTrace();
			exceptionLogService.addLog("SingleSignOnController", e, "newToGoogleAuthSignin");
		}

	}
	
	@GetMapping("/google/redirect")
	public String redirect(HttpServletRequest request, HttpServletResponse httpServletResponse)
			throws IOException {
		SSOClientConfig googleClientConfig = ssoClientConfigRepository.findByType(SSOClientConfig.TYPE_GOOGLE);
		String frontEndURL = googleClientConfig.getFrontEndUrl();
		String code = request.getParameter("code");
		httpServletResponse.sendRedirect(frontEndURL+"/auth/login?gcode="+code);
		return code;
	}
	
	@GetMapping("/google/validate")
    public ResponseEntity<JsonResponse> newToGoogleAuthSignin(HttpServletRequest request,HttpServletRequest response) throws JSONException, IOException {
		String code = request.getParameter("code");
		String app= request.getParameter("app");
		if(StringUtils.isBlank(app)) {
			app="default";
		}
		SSOClientConfig googleClientConfig = ssoClientConfigRepository.findByType(SSOClientConfig.TYPE_GOOGLE);
		return googleHttpHelper.getAccessToken(googleClientConfig.getRedirectURI(),code, googleClientConfig);
			
	}
	
	@GetMapping("/ms/signin")
	public void newToMSAuthSignin(HttpServletResponse httpServletResponse) {
		SSOClientConfig ssoClientConfig = ssoClientConfigRepository.findByType(SSOClientConfig.TYPE_MICROSOFT);
		String redirectUri = ssoClientConfig.getRedirectURI();
		
		String url = new StringBuilder(OAuthConstants.ONEDRIVE_AUTHORIZATION_URL).append("?client_id=")
				.append(ssoClientConfig.getClientId())
				.append("&").append(OAuthConstants.PROMPT).append("=login")
				.append("&").append(OAuthConstants.REDIRECT_URI).append("=").append(redirectUri)
				.append("&").append(OAuthConstants.RESPONSE_TYPE).append("=code")
				.toString();
				 
		try {
			httpServletResponse.sendRedirect(url);
		} catch (IOException e) {
			e.printStackTrace();
			exceptionLogService.addLog("SingleSignOnController", e, "newToMSAuthSignin");
		}

	}
	
	@GetMapping("/ms/redirect")
	public String redirectMS(HttpServletRequest request, HttpServletResponse httpServletResponse)
			throws IOException {
		SSOClientConfig ssoClientConfig = ssoClientConfigRepository.findByType(SSOClientConfig.TYPE_MICROSOFT);
		String frontEndURL = ssoClientConfig.getFrontEndUrl();
		String code = request.getParameter("code");
		httpServletResponse.sendRedirect(frontEndURL+"/auth/login?msaauth="+code);
		return code;
	}
	
	@GetMapping("/ms/validate")
    public ResponseEntity<?> authenticateUserMSA(HttpServletRequest request,HttpServletRequest response) throws JSONException, IOException {
		SSOClientConfig ssoClientConfig = ssoClientConfigRepository.findByType(SSOClientConfig.TYPE_MICROSOFT);

		String code = request.getParameter("code");
		
		JSONObject jsonObject = OauthUtils.getAccessToken(code, ssoClientConfig.getRedirectURI(),ssoClientConfig.getClientId(),ssoClientConfig.getClientSecret());
		System.out.println(jsonObject);
		if (jsonObject == null)
		{
			return	ResponseEntity.ok(new JsonResponse(JsonResponse.RESULT_FAILED,"Invalid url. ",JsonResponse.STATUS_400)); 
		}
		String accessToken = (String) jsonObject.get("access_token");
		if (accessToken != null) {
			String mail =  getOutlookName(accessToken);
			Optional<User> user = userService.getUserByEmail(mail);
			if(user!=null){    	 
				UserPrincipal userPrinciple = UserPrincipal.build(user.get());
				String jwt = jwtProvider.generateJwtTokenForMSAUser(userPrinciple,HttpReqRespUtils.getClientIpAddressIfServletRequestExist());
				Optional<User> entity = userRepository.findFirstByEmail(user.get().getEmail());
				if (entity.isPresent()) {
					entity.get().setAccessToken(jwt);
					userRepository.save(entity.get());
				}
				
				userPrinciple.setDateAndTimeFormate(dateAndTimeFormat);
				userPrinciple.setDateformate(dateformat);
	            return	ResponseEntity.ok(new JsonResponse(new JwtResponse(jwt,userPrinciple,JwtResponse.LOGIN_SSO),JsonResponse.RESULT_SUCCESS,JsonResponse.STATUS_200)); 
			} else{
					return	ResponseEntity.ok(new JsonResponse(JsonResponse.RESULT_FAILED,"Your Office 365 account "+mail+" is not Registered in Supplier PORTAL",JsonResponse.STATUS_401)); 
				}
				
		} else {
			return	ResponseEntity.ok(new JsonResponse(JsonResponse.RESULT_FAILED,"Invalid url",JsonResponse.STATUS_400)); 
		}	
    }
	
	public String getOutlookName(String accessToken) throws IOException {
		String responseString = null;
		String mail = null;
		URI uri;

		try {
			uri = new URIBuilder().setScheme(DEFAULT_SCHEME).setHost(API_HOST).build();
		} catch (URISyntaxException e) {
			throw new IllegalStateException("Invalid drives path", e);
		}
		try (CloseableHttpClient httpClient = HttpClients.createDefault()) {

			HttpGet httpGet = new HttpGet(uri);
			httpGet.setHeader("Authorization", "Bearer " + accessToken);
			HttpResponse rawResponse = httpClient.execute(httpGet);

			int statusCode = rawResponse.getStatusLine().getStatusCode();

			if (statusCode == 200) {
				HttpEntity responseEntity = rawResponse.getEntity();
				responseString = EntityUtils.toString(responseEntity);
				JSONObject objs = new JSONObject(responseString);
				mail = objs.get("userPrincipalName").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
			exceptionLogService.addLog("SingleSignOnController", e, "getOutlookName");
		}
		return mail;

	}


}
