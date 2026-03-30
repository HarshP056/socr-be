package com.smartdocs.rest.service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import jakarta.servlet.http.HttpServletRequest;


import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.ParseException;
import org.apache.hc.core5.http.io.entity.ByteArrayEntity;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.google.api.client.http.GenericUrl;
import com.smartdocs.constant.OAuthConstants;
import com.smartdocs.service.util.HttpClientUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class OauthUtils {
	
	@Autowired
	private static ExceptionLogService exceptionLogService;
			
	public static String authorize(HttpServletRequest httpServletRequest,String appId,String state) {
		log.info("OauthUtils -> authorize");

		return new StringBuilder(OAuthConstants.ONEDRIVE_AUTHORIZATION_URL).append("?client_id=")
				.append(appId)
				.append("&").append(OAuthConstants.REDIRECT_URI).append("=").append(getRedirectUri(httpServletRequest))
				.append("&").append(OAuthConstants.RESPONSE_TYPE).append("=code")
				.append("&").append(OAuthConstants.STATE).append("=").append(state).toString();
	}

	public static String getRedirectUri(HttpServletRequest req) {
		log.info("OauthUtils -> getRedirectUri");
		GenericUrl url = new GenericUrl(req.getRequestURL().toString());
		url.setRawPath("/microservices/sso/ad/redirect");
		   if(!url.getHost().equalsIgnoreCase("localhost")){
			   url.setScheme("https");
		   }
		return url.build();

	}

	public static JSONObject getAccessToken(String code, String redirectUri,String appId, String appSecreat)
			throws JSONException {
		log.info("OauthUtils -> getAccessToken");
		String requestBody = new StringBuilder(OAuthConstants.CLIENT_ID).append("=")
				.append(appId).append("&").append(OAuthConstants.CLIENT_SECRET)
				.append("=").append(appSecreat).append("&").append(OAuthConstants.CODE)
				.append("=").append(code).append("&").append(OAuthConstants.REDIRECT_URI).append("=")
				.append(redirectUri).append("&").append(OAuthConstants.RESOURCE).append("=")
				.append(OAuthConstants.ONEDRIVE_RESOURCE_URL)

				.append("&").append(OAuthConstants.GRANT_TYPE).append("=authorization_code").append("&prompt=none").toString();

		JSONObject jsonObject = null;
		try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
			HttpPost httpPost = new HttpPost(OAuthConstants.ONEDRIVE_ACCESS_TOKEN_URL);
			ByteArrayEntity byteArrayEntity = new ByteArrayEntity(requestBody.getBytes(),
					ContentType.APPLICATION_FORM_URLENCODED);
			httpPost.setEntity(byteArrayEntity);
			CloseableHttpResponse response = HttpClientUtil.executePost(httpPost);
			log.debug("Raw Response: {}", response.getEntity());
			HttpEntity entity = response.getEntity();
            if (entity != null) {
                // return it as a String
                String result = EntityUtils.toString(entity);
                log.info(result);
                jsonObject = new JSONObject(result);
            }
			
		} catch (Exception e) {	
			log.error("Exception: {}", e.getMessage());
			exceptionLogService.addLog("OauthUtils", e, "getAccessToken");
		}

		return jsonObject;
	}
	
	public static JSONObject getSMTPAccessToken(String code,  String redirectUri,String appId, String appSecreat,String tenantId)
			throws JSONException {
		String requestBody = new StringBuilder(OAuthConstants.CLIENT_ID).append("=")
				.append(appId).append("&").append(OAuthConstants.CLIENT_SECRET)
				.append("=").append(appSecreat).append("&").append(OAuthConstants.CODE)
				.append("=").append(code).append("&").append(OAuthConstants.REDIRECT_URI).append("=")
				.append(redirectUri)

				.append("&").append(OAuthConstants.GRANT_TYPE).append("=authorization_code").append("&prompt=none").toString();
		 
		JSONObject jsonObject = null;
		try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
			String accessTokenURL=OAuthConstants.SMTP_OAUTH_ACCESS_TOKEN_URL.replace("{tenantId}", tenantId);
			HttpPost httpPost = new HttpPost(accessTokenURL);
			ByteArrayEntity byteArrayEntity = new ByteArrayEntity(requestBody.getBytes(),
					ContentType.APPLICATION_FORM_URLENCODED);
			httpPost.setEntity(byteArrayEntity);

			CloseableHttpResponse response = HttpClientUtil.executePost(httpPost);
			log.debug("Raw Response: {}", response.getEntity());
			HttpEntity entity = response.getEntity();
            if (entity != null) {
                // return it as a String
                String result = EntityUtils.toString(entity);
                log.info(result);
            }
			jsonObject = new JSONObject("{}");

		} catch (Exception e) {
			e.printStackTrace();
			log.error(e.getMessage());
			exceptionLogService.addLog("OauthUtils", e, "getSMTPAccessToken");
		}

		return jsonObject;
	}
	
	public static JSONObject getGraphAccessToken(String code,  String redirectUri,String appId, String appSecreat,String tenantId)
			throws JSONException {
		log.info("OauthUtils -> getIMAPAccessToken");
		String requestBody = new StringBuilder(OAuthConstants.CLIENT_ID).append("=")
				.append(appId).append("&").append(OAuthConstants.CLIENT_SECRET)
				.append("=").append(appSecreat)
				.append("&").append(OAuthConstants.CODE).append("=").append(code)
				.append("&").append(OAuthConstants.REDIRECT_URI).append("=")
				.append(redirectUri)
				.append("&").append(OAuthConstants.GRANT_TYPE).append("=authorization_code").append("&prompt=none").toString();
		JSONObject jsonObject = null; 
		try {
			String accessTokenURL=OAuthConstants.SMTP_OAUTH_ACCESS_TOKEN_URL.replace("{tenantId}", tenantId);
			HttpPost httpPost = new HttpPost(accessTokenURL);
			ByteArrayEntity byteArrayEntity = new ByteArrayEntity(requestBody.getBytes(),
					ContentType.APPLICATION_FORM_URLENCODED);
			httpPost.setEntity(byteArrayEntity);
			CloseableHttpResponse response = HttpClientUtil.executePost(httpPost);
			log.debug("Raw Response: {}", response.getEntity());
			HttpEntity entity = response.getEntity();
            if (entity != null) {
                String result = EntityUtils.toString(entity);
                log.debug(result);
                jsonObject = new JSONObject(result);
            }						
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Exception occured: {}", e.getMessage());		
			exceptionLogService.addLog("OauthUtils", e, "getGraphAccessToken");
		}
		return jsonObject;
	}
	
	public static JSONObject getGoogleAccessToken(String code,  String redirectUri,String appId, String appSecreat)
			throws JSONException {
		String requestBody = new StringBuilder(OAuthConstants.CLIENT_ID).append("=")
				.append(appId).append("&").append(OAuthConstants.CLIENT_SECRET)
				.append("=").append(appSecreat)
				.append("&").append(OAuthConstants.CODE).append("=").append(code)
				.append("&").append(OAuthConstants.REDIRECT_URI).append("=")
				.append(redirectUri)
				.append("&").append(OAuthConstants.GRANT_TYPE).append("=authorization_code").toString();
		JSONObject jsonObject = null;
		try  {
			String accessTokenURL=OAuthConstants.GOOGLE_ACCESS_TOKEN_URI;
			HttpPost httpPost = new HttpPost(accessTokenURL);
			ByteArrayEntity byteArrayEntity = new ByteArrayEntity(requestBody.getBytes(),
					ContentType.APPLICATION_FORM_URLENCODED);
			httpPost.setEntity(byteArrayEntity);
			
			CloseableHttpResponse response = HttpClientUtil.executePost(httpPost);
			
			log.debug("Raw Response: {}", response.getEntity());
			HttpEntity entity = response.getEntity();
            if (entity != null) {
                String result = EntityUtils.toString(entity);
                log.debug(result);
                jsonObject = new JSONObject(result);
            }	
			
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e.getMessage());
			exceptionLogService.addLog("OauthUtils", e, "getGoogleAccessToken");
		}
		return jsonObject;
	}
	public static JSONObject getGoogleIMAPAccessToken(String code,  String redirectUri,String appId, String appSecreat)
			throws JSONException {
		String requestBody = new StringBuilder(OAuthConstants.CLIENT_ID).append("=")
				.append(appId).append("&").append(OAuthConstants.CLIENT_SECRET)
				.append("=").append(appSecreat)
				.append("&").append(OAuthConstants.CODE).append("=").append(code)
				.append("&").append(OAuthConstants.REDIRECT_URI).append("=")
				.append(redirectUri)
				.append("&").append(OAuthConstants.GRANT_TYPE).append("=authorization_code").toString();
		JSONObject jsonObject = null;
		try  {
			String accessTokenURL=OAuthConstants.GOOGLE_ACCESS_TOKEN_URI;
			HttpPost httpPost = new HttpPost(accessTokenURL);
			ByteArrayEntity byteArrayEntity = new ByteArrayEntity(requestBody.getBytes(),
					ContentType.APPLICATION_FORM_URLENCODED);
			httpPost.setEntity(byteArrayEntity);
			
			CloseableHttpResponse response = HttpClientUtil.executePost(httpPost);
			
			log.debug("Raw Response: {}", response.getEntity());
			HttpEntity entity = response.getEntity();
            if (entity != null) {
                String result = EntityUtils.toString(entity);
                log.debug(result);
                jsonObject = new JSONObject(result);
            }	
			
		} catch (Exception e) {
			e.printStackTrace();
			log.error(e.getMessage());
			exceptionLogService.addLog("OauthUtils", e, "getGoogleIMAPAccessToken");
		}
		log.info("jsonObject {}", jsonObject);
		return jsonObject;
	}
	public static JSONObject refreshMSToken(String refreshToken,String clientId,String redirectURI, String clientSecret, String tenantId) throws JSONException {
		log.info("refreshIMAPToken ...");
		String requestBody = new StringBuilder(OAuthConstants.CLIENT_ID).append("=")
				.append(clientId).append("&").append(OAuthConstants.CLIENT_SECRET)
				.append("=").append(clientSecret).append("&").append(OAuthConstants.REFRESH_TOKEN)
				.append("=").append(refreshToken).append("&").append(OAuthConstants.REDIRECT_URI).append("=")
				.append(redirectURI)
				.append("&").append(OAuthConstants.GRANT_TYPE).append("=").append(OAuthConstants.REFRESH_GRANT_TYPE)
				.toString();

		log.info("request Body : {}");
		String accessTokenURL=OAuthConstants.SMTP_OAUTH_ACCESS_TOKEN_URL.replace("{tenantId}", tenantId);
		HttpPost httpPost = new HttpPost(accessTokenURL);
		ByteArrayEntity byteArrayEntity = new ByteArrayEntity(requestBody.getBytes(),
				ContentType.APPLICATION_FORM_URLENCODED);
		httpPost.setEntity(byteArrayEntity);
		CloseableHttpResponse httpResponse = HttpClientUtil.executePost(httpPost);
		JSONObject jsonObject = null;
		try {
			log.info("response code: {}",httpResponse.getCode());
			if (httpResponse.getCode() == 200) {
				HttpEntity entity = httpResponse.getEntity();
	            if (entity != null) {
	                String result = EntityUtils.toString(entity);
	                jsonObject = new JSONObject(result);
	            }
			}
		} catch (IOException | ParseException e) {
			log.error("Exception: ",e);
			exceptionLogService.addLog("OauthUtils", e, "refreshMSToken");
		}
		
		return jsonObject;
	}
	public static JSONObject refreshGoogleToken(String refreshToken,String clientId,  String clientSecret) throws JSONException {
		log.info("refreshIMAPToken ...");
		String requestBody = new StringBuilder(OAuthConstants.CLIENT_ID).append("=").append(clientId).append("&")
				.append(OAuthConstants.CLIENT_SECRET).append("=").append(clientSecret).append("&")
				.append(OAuthConstants.REFRESH_TOKEN).append("=").append(refreshToken).append("&")
				.append(OAuthConstants.GRANT_TYPE).append("=").append(OAuthConstants.REFRESH_GRANT_TYPE)
				.toString();

		log.info("request Body : {}",requestBody);
		String accessTokenURL=OAuthConstants.GOOGLE_ACCESS_TOKEN_URI;
		HttpPost httpPost = new HttpPost(accessTokenURL);
		ByteArrayEntity byteArrayEntity = new ByteArrayEntity(requestBody.getBytes(),
				ContentType.APPLICATION_FORM_URLENCODED);
		httpPost.setEntity(byteArrayEntity);
		CloseableHttpResponse httpResponse = HttpClientUtil.executePost(httpPost);
		JSONObject jsonObject = null;
		try {
			log.info("response code: {}",httpResponse.getCode());
			if (httpResponse.getCode() == 200) {
				HttpEntity entity = httpResponse.getEntity();
	            if (entity != null) {
	                String result = EntityUtils.toString(entity);
	                jsonObject = new JSONObject(result);
	            }
			}
		} catch (IOException | ParseException e) {
			log.error("Exception: ",e);
			exceptionLogService.addLog("OauthUtils", e, "refreshGoogleToken");
		}
		
		return jsonObject;
	}
	
	@SuppressWarnings("deprecation")
	public static String getGoogleEmail(String accessToken) throws IOException {
		log.info("accessToken: {} ", accessToken);
		String mail = null;
		try(CloseableHttpClient httpClient = HttpClients.createDefault()){
			final HttpGet httpGet = new HttpGet(OAuthConstants.GOOGLE_API_HOST+OAuthConstants.GOOGLE_API_USER_INFO);
			httpGet.setHeader("Authorization", "Bearer " + accessToken);
			try (CloseableHttpResponse response = httpClient.execute(httpGet)) {
				int statusCode = response.getCode();
				log.info("statusCode: {} ", statusCode);
				if (statusCode == 200) {
					String responseBody = EntityUtils.toString(response.getEntity(), StandardCharsets.UTF_8);
					log.info("Response: {} ", responseBody);
					JSONObject objs = new JSONObject(responseBody);
					mail = objs.get("email").toString();
				}
		    }
			
		} catch (Exception e) {
			e.printStackTrace();
			exceptionLogService.addLog("OauthUtils", e, "getGoogleEmail");
		}
		return mail;

	}
	
}
