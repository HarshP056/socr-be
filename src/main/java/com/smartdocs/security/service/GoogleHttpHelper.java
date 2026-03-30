package com.smartdocs.security.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.google.api.client.http.HttpTransport;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.dto.response.JwtResponse;
import com.smartdocs.log.model.ApplicationLog;
import com.smartdocs.model.SSOClientConfig;
import com.smartdocs.model.User;
import com.smartdocs.repository.ApplicationLogRepository;
import com.smartdocs.repository.UserRepository;
import com.smartdocs.rest.service.OauthUtils;
import com.smartdocs.rest.service.UserService;
import com.smartdocs.security.jwt.JwtProvider;
import com.smartdocs.service.util.HttpReqRespUtils;
import org.json.JSONObject;
@Service
public class GoogleHttpHelper {

	@Autowired
	private UserService userService;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private JwtProvider jwtProvider;

	@Autowired
	private ApplicationLogRepository authLogRepository;

	public static final HttpTransport HTTP_TRANSPORT = new NetHttpTransport();
	//public static final JacksonFactory JSON_FACTORY = new JacksonFactory();
	private static final String USERINFO_ENDPOINT = "https://openidconnect.googleapis.com/v1/userinfo";

	public ResponseEntity<JsonResponse> getAccessToken(String callback, String authCode, SSOClientConfig googleSso) {

		UserPrincipal userPrinciple = null;
		try {
			JSONObject jsonObject=OauthUtils.getGoogleAccessToken(authCode, callback, googleSso.getClientId(), googleSso.getClientSecret());
			
			Object accessTokenObj = jsonObject.get("access_token");
			if (accessTokenObj != null) {

				String accessToken = (String) accessTokenObj;
				String email = OauthUtils.getGoogleEmail(accessToken);
				Optional<User> user = userService.getUserByEmail(email);
				if (user.isPresent()) {
					userPrinciple = UserPrincipal.build(user.get());
					String jwt = jwtProvider.generateJwtTokenForMSAUser(userPrinciple,
							HttpReqRespUtils.getClientIpAddressIfServletRequestExist());
					authLogRepository.save(new ApplicationLog(HttpReqRespUtils.getClientIpAddressIfServletRequestExist(),
							ApplicationLog.TYPE_USER_SIGNIN, user.get().getEmail(), ApplicationLog.TYPE_USER_SIGNIN,
							user.get().getFirstName() + " SSO Successfully sign in", "/sso/google/validate", "Sign In"));
					user.get().setAccessToken(jwt);
					userRepository.save(user.get());

					return ResponseEntity.ok(new JsonResponse(new JwtResponse(jwt, userPrinciple, JwtResponse.LOGIN_SSO),
							JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200));
				} else {
					return ResponseEntity.ok(new JsonResponse(JsonResponse.RESULT_FAILED, "User not exist into system",
							JsonResponse.STATUS_400));
				}
			}
			else {
				return ResponseEntity.ok(new JsonResponse(JsonResponse.RESULT_FAILED, "User not exist into system",
						JsonResponse.STATUS_400));
			}
			

		} catch (Exception ex) {
			ex.printStackTrace();
			return ResponseEntity
					.ok(new JsonResponse(JsonResponse.RESULT_FAILED, "Invalid url. ", JsonResponse.STATUS_400));
		}
	}


}
