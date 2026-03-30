package com.smartdocs.constant;

public class OAuthConstants {

    public static final String ACCESS_TOKEN = "access_token";
    public static final String CLIENT_ID = "client_id";
    public static final String CLIENT_SECRET = "client_secret";
    public static final String CODE = "code";
    public static final String PROMPT = "prompt";
    public static final String REDIRECT_URI = "redirect_uri";
    public static final String GRANT_TYPE = "grant_type";
    public static final String REFRESH_GRANT_TYPE="refresh_token";
    public static final String RESPONSE_TYPE = "response_type";
    public static final String STATE = "state";
    public static final String SCOPE = "scope";
    public static final String RESOURCE = "resource";
    public static final String REFRESH_TOKEN="refresh_token";
    public static final String ACCESS_TYPE="access_type";


    public static final String GOOGLE_AUTHORIZATION_URL = "https://accounts.google.com/o/oauth2/auth";
    public static final String GOOGLE_ACCESS_TOKEN_URI = "https://oauth2.googleapis.com/token"; 
	public static final String GOOGLE_API_HOST = "https://www.googleapis.com";
	public static final String GOOGLE_API_USER_INFO="/oauth2/v1/userinfo";
	public static final String GOOGLE_API_ME = "/plus/v1/people/me";
	public static final String GOOGLE_API_TOKEN= "/oauth2/v3/token";
    
    
    public static final String ONEDRIVE_AUTHORIZATION_URL = "https://login.microsoftonline.com/common/oauth2/authorize";
    public static final String ONEDRIVE_ACCESS_TOKEN_URL = "https://login.microsoftonline.com/common/oauth2/token";
    public static final String ONEDRIVE_RESOURCE_URL = "https://graph.microsoft.com/";


    public static final String SMTP_OAUTH_AUTHORIZATION_URL = "https://login.microsoftonline.com/{tenantId}/oauth2/v2.0/authorize";
    public static final String SMTP_OAUTH_ACCESS_TOKEN_URL = "https://login.microsoftonline.com/{tenantId}/oauth2/v2.0/token";
    public static final String SMTP_OAUTH_RESOURCE_URL = "https://graph.microsoft.com/";

}
