package com.smartdocs.dto.request;

import java.io.Serializable;

import lombok.Data;

@Data
public class AuthenticationRequest implements Serializable {

	private static final long serialVersionUID = 1L;
	private String username;
    private String password;

    public AuthenticationRequest() { }

    public AuthenticationRequest(String username, String password) {
        this.setUsername(username);
        this.setPassword(password);
    }
}
