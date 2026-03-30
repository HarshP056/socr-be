package com.smartdocs.exception;

import java.io.PrintWriter;
import java.io.StringWriter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.rest.service.ExceptionLogService;

import lombok.extern.slf4j.Slf4j;


@Slf4j
@Order(Ordered.HIGHEST_PRECEDENCE)
@ControllerAdvice
public class CustomExceptionHandler extends ResponseEntityExceptionHandler {

	@Autowired
	private ExceptionLogService exceptionLogService;

	public static final String EXCEPTION = "Exception";

	protected ResponseEntity<Object> handleHttpMessageNotReadable(HttpMessageNotReadableException ex,
			HttpHeaders headers, HttpStatus status, WebRequest request) {
		addLog("SSPERCEH0022121", ex, request);
		return buildResponseEntity(new JsonResponse(HttpStatus.BAD_REQUEST, ex.getLocalizedMessage()));
	}

	private ResponseEntity<Object> buildResponseEntity(JsonResponse apiError) {
		return new ResponseEntity<>(apiError, apiError.getHttpStatus());
	}

	@ExceptionHandler(DataAccessResourceFailureException.class)
	public final ResponseEntity<JsonResponse> handleDataAccessResourceFailureException(
			DataAccessResourceFailureException ex, WebRequest request) {

		String txId = addLog("SSPERCEH001", ex, request);
		JsonResponse json = new JsonResponse();
		json.setMessage(EXCEPTION);
		json.setStatus(JsonResponse.RESULT_FAILED);
		json.setResult(txId);
		return new ResponseEntity<>(json, HttpStatus.INTERNAL_SERVER_ERROR);
	}


	@ExceptionHandler(NullPointerException.class)
	public final ResponseEntity<JsonResponse> handleNullPointerException(NullPointerException ex, WebRequest request) {
		String txId = addLog("SSPERCEH003", ex, request);
		JsonResponse json = new JsonResponse();
		json.setResult(txId);
		json.setStatus(JsonResponse.RESULT_FAILED);
		json.setMessage(EXCEPTION);

		return new ResponseEntity<>(json, HttpStatus.INTERNAL_SERVER_ERROR);
	}

	@ExceptionHandler(BadCredentialsException.class)
	public final ResponseEntity<JsonResponse> badCredentialsException(BadCredentialsException ex, WebRequest request) {

		JsonResponse json = new JsonResponse();
		json.setMessage(ex.getMessage());
		return new ResponseEntity<>(json, HttpStatus.UNAUTHORIZED);
	}

	@ExceptionHandler(AccessDeniedException.class)
	public final ResponseEntity<JsonResponse> accessDeniedException(AccessDeniedException ex, WebRequest request) {

		JsonResponse json = new JsonResponse();
		json.setMessage(ex.getMessage());
		return new ResponseEntity<>(json, HttpStatus.UNAUTHORIZED);
	}

	@ExceptionHandler(InternalAuthenticationServiceException.class)
	public final ResponseEntity<JsonResponse> internalAuthenticationServiceException(
			InternalAuthenticationServiceException ex, WebRequest request) {
		JsonResponse json = new JsonResponse();
		json.setMessage(ex.getMessage());
		return new ResponseEntity<>(json, HttpStatus.UNAUTHORIZED);
	}

	@ExceptionHandler(Exception.class)
	public final ResponseEntity<JsonResponse> handleException1(Exception ex, WebRequest request) {
		String txId = addLog("SSPERCEH004", ex, request);
		JsonResponse json = new JsonResponse();
		json.setMessage(EXCEPTION);
		json.setResult(txId);
		json.setStatus(JsonResponse.RESULT_FAILED);
		return new ResponseEntity<>(json, HttpStatus.INTERNAL_SERVER_ERROR);
	}

	public String addLog(String errorCode, Exception ex, WebRequest request) {
		ex.printStackTrace();
		StringWriter sw = new StringWriter();
		PrintWriter pw = new PrintWriter(sw);
		ex.printStackTrace(pw);

		String errorLog = sw.toString();

		String uri = ((ServletWebRequest) request).getRequest().getRequestURI();
		log.error(uri , ":{}", ex.getMessage());
		log.error(errorLog);
		return exceptionLogService.addLog(ex.getMessage(), uri, null, errorCode, errorLog);

	}
}
