package com.smartdocs.dto.response;

import org.springframework.http.HttpStatus;


import lombok.Data;
/**
 * This Plain Old Java Object (POJO) facilitates the transmission of customized responses from REST operations.
 *
 * @author Smartdocs R&D Team
 * @version  1.0
 */
@Data
public class JsonResponse {

	private HttpStatus httpStatus;
	public static final String RESULT_FAILED = "failed";
	public static final String RESULT_SUCCESS = "success";
	
	/**
	 * 200 OK :- This status code indicates that the request has been successful
	 */
	public static final String STATUS_200 = "200";
	
	/**
	 * 201 Created :- This indicates that the waste has succeeded and that a new resource has been created as a result
	 */
	public static final String STATUS_201 = "201";
	public static final String STATUS_403 = "403";
	
	/**
	 * 404 Not Found :- This status code means that the server is unable to find the requested resource
	 */
	public static final String STATUS_404 = "404";
	
	public static final String STATUS_400 = "400";
	
	/**
	 * 500 Internal Server Error :- This HTTP status code is a generic error message that indicates a condition was encountered unexpectedly
	 */
	public static final String STATUS_500 = "500";
	public static final String STATUS_501 = "501";
	
	public static final String MFA_REQUIRE = "450";
	
	public static final String STATUS_401 = "401";
	
	public static final String NOT_FOUND = "Not Found";

	private Object result = null;
	private String status = null;
	private String message = null;

	private long count = 0;

	private String statusCode = null;

	public JsonResponse(){

	}
	
	public JsonResponse(HttpStatus status,  String ex) {
	       this();
	       this.httpStatus = status;
	       this.message = ex;
	}
	
	public JsonResponse(String status,String statusCode){
		this.result = null;
		this.status = status;
		this.message = "";
		this.statusCode = statusCode;
	}
	public JsonResponse(Object data,String status, String statusCode){
		this.result = data;
		this.status = status;
		this.message = "";
		this.statusCode = statusCode;
	}
	public JsonResponse(Object data,String status, String msg,String statusCode){
		this.result = data;
		this.status = status;
		this.message = msg;
		this.statusCode = statusCode;
	}
	public JsonResponse(String status, String msg,String statusCode){
		this.result = null;
		this.status = status;
		this.message = msg;
		this.statusCode = statusCode;
	}
	public JsonResponse(String otp,String status, String msg,String statusCode){
		this.result = otp;
		this.status = status;
		this.message = msg;
		this.statusCode = statusCode;
	}
	
	public JsonResponse(int count,String status, String msg,String statusCode){
		this.count = count;
		this.status = status;
		this.message = msg;
		this.statusCode = statusCode;
		
	}

	@Override
	public String toString() {

		if (result == null) {
			return "{\"status\":\"" + status + "\",\"result\":null}";
		}
		return "{\"status\":\"" + status + "\",\"result\":" + result.toString()
				+ "}";

	}

}

