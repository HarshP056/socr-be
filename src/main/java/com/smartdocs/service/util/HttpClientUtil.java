package com.smartdocs.service.util;

import java.io.IOException;

import org.apache.hc.client5.http.classic.HttpClient;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.impl.classic.HttpClientBuilder;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.HttpResponse;


public class HttpClientUtil {
    private static final HttpClient httpClient = HttpClientBuilder.create().build();

    public static HttpResponse executeGet(HttpGet httpGet){
        try {
            return httpClient.execute(httpGet);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

 public static CloseableHttpResponse executePost(HttpPost request){
    	
	 	CloseableHttpClient httpClient = HttpClients.createDefault();
        try {
        	CloseableHttpResponse response = httpClient.execute(request);

           return response;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        
    }

}
