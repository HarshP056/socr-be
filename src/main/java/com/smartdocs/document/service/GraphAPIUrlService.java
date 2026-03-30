package com.smartdocs.document.service;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

import org.apache.http.HttpHeaders;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPatch;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;

import com.smartdocs.rest.service.ExceptionLogService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class GraphAPIUrlService {

	@Value("${microsoft.graph.url}")
	private String graphUrl;
	
	@Autowired
	private ExceptionLogService exceptionLogService;
		
	public InputStream getAttachmentValue(String attachmentId, String accessToken, String mailId) {
		HttpURLConnection httpConn = null;
		try {
			String fileURL = graphUrl + "/Inbox/messages/" + mailId + "/attachments/" + attachmentId
					+ "/$value";
			URL url = new URL(fileURL);
			httpConn = (HttpURLConnection) url.openConnection();
			httpConn.setRequestMethod("GET");
			httpConn.setRequestProperty("Authorization", "Bearer " + accessToken);
			httpConn.setRequestProperty("Content-Type", "application/pdf");
			int responseCode = httpConn.getResponseCode();
			if(responseCode == HttpURLConnection.HTTP_OK) {
				return httpConn.getInputStream();
			}
		} catch (Exception e) {
			e.printStackTrace();
			exceptionLogService.addLog("GraphAPIUrlService", e, "getAttachmentValue");
		}
		return null;
	}
	
	public void updateMessageAsRead(String accessToken, String messageId) {
		String url = graphUrl + "/Inbox/messages/" + messageId;
		CloseableHttpClient httpClient = null;
		try {
			httpClient = HttpClients.createDefault();
			HttpPatch httpGet = new HttpPatch(url);
			JSONObject obj = new JSONObject();
			obj.put("isRead", true);
			log.info("obj: {}", obj);	
			httpGet.setEntity(new StringEntity(obj.toString(), org.apache.http.entity.ContentType.APPLICATION_JSON));
			httpGet.setHeader("Authorization", "Bearer " + accessToken);
			httpGet.setHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE);
			CloseableHttpResponse rawResponse = httpClient.execute(httpGet);
			int statusCode = rawResponse.getStatusLine().getStatusCode();
			log.info("updateMessageAsRead: statusCode: {}" , statusCode);
		} catch (Exception e) {
			e.printStackTrace();
			exceptionLogService.addLog("GraphAPIUrlService", e, "updateMessageAsRead");
		}
	}
	
	public void moveMessage(String accessToken, String messageId) throws Exception {
		URI uri = new URI(graphUrl + "/Inbox/messages/" + messageId + "/move");
		CloseableHttpClient httpClient = null;
		try {
			httpClient = HttpClients.createDefault();
			HttpPost httpPost = new HttpPost(uri);
			JSONObject obj = new JSONObject();
			httpPost.setEntity(new StringEntity(obj.toString(), org.apache.http.entity.ContentType.APPLICATION_JSON));
			httpPost.setHeader("Authorization", "Bearer " + accessToken);
			httpPost.setHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE);
			CloseableHttpResponse rawResponse = httpClient.execute(httpPost);
			int statusCode = rawResponse.getStatusLine().getStatusCode();
			log.info("Message moved successfully! {}" , statusCode);
		} catch (Exception e) {
			e.printStackTrace();
			exceptionLogService.addLog("GraphAPIUrlService", e, "moveMessage");
		}
	}
}


