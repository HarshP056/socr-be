package com.smartdocs.erp.service;

import java.time.ZonedDateTime;
import java.util.Date;

import org.apache.tomcat.util.codec.binary.Base64;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.smartdocs.model.Application;
import com.smartdocs.model.Channels;
import com.smartdocs.repository.ApplicationRepository;
import com.smartdocs.repository.ChannelRepository;
import com.smartdocs.security.jwt.JwtProvider;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class TokenProviderService {
	
	@Value("${com.smartdocs.jwtSecret}")
	private String jwtSecret;
	
	@Autowired
	private JwtProvider jwtProvider;
	
	@Autowired
	 private ApplicationRepository applicationDao;
	
	@Autowired
	private ChannelRepository channelRepository;
	 
	@Value("${secureapi}")
	private boolean secureapi;

	private String logicalSystem;
	private String systemType;
	private Channels channel;
	
	public static final long TOKEN_VALIDITY_IN_MILISECONDS = 600000;

	public boolean tokenValidation(HttpServletRequest request)  {
		if (!secureapi) {
			return true;
		}
		boolean tokenflag = false;
		String authHeader = request.getHeader("Authenticate");
		if (StringUtils.hasText(authHeader)) {
				String appIdAndAppSecret = new String(Base64.decodeBase64(authHeader.substring(6)));
		    	if(appIdAndAppSecret!=null) {
		    		int appIdIndex = appIdAndAppSecret.indexOf(":");
		    		 String appId = appIdAndAppSecret.substring(0, appIdIndex);
		    		 String appSecret = appIdAndAppSecret.substring(appIdIndex + 1);
		    		 Application application = applicationDao.findOneByAppIdAndAppSecret(appId,appSecret);
		    		 if (application != null && application.getAppId() != null && application.getExpiryDate() != null 
		    				 && ZonedDateTime.now().isBefore(application.getExpiryDate())) {
							this.logicalSystem = application.getLogicalSystem();
									tokenflag = true;
							} 

						} 
		    	

			} else {
				log.info("tokenflag false");
				tokenflag = false;
			}

		return tokenflag;
	}

	
	public String getLogicalSystem() {
		return logicalSystem;
	}

	public String getSystemType() {
		return systemType;
	}


	public boolean scannerTokenValidation(HttpServletRequest request) {
		boolean tokenflag = false;
		String authHeader = request.getHeader("Authenticate");
		if (StringUtils.hasText(authHeader)) {
			String appIdAndAppSecret = new String(Base64.decodeBase64(authHeader.substring(6)));
			if (appIdAndAppSecret != null) {
				int appIdIndex = appIdAndAppSecret.indexOf(":");
				String appId = appIdAndAppSecret.substring(0, appIdIndex);
				String appSecret = appIdAndAppSecret.substring(appIdIndex + 1);
				Channels channel = channelRepository
						.findByChannelRestAPIConfig_AppIdAndChannelRestAPIConfig_AppSecret(appId, appSecret);
				if (channel != null && channel.getChannelRestAPIConfig().getAppId() != null
						&& channel.getChannelRestAPIConfig().getExpiryDate() != null
						&& ZonedDateTime.now().isBefore(channel.getChannelRestAPIConfig().getExpiryDate())) {
					this.logicalSystem = channel.getLogicalSystem();
					this.channel = channel;
					tokenflag = true;
				}
			}
		} else {
			log.info("tokenflag false");
			tokenflag = false;
		}
		return tokenflag;
	}
	
	public Channels getChannel() {
		return this.channel;
	}

	public boolean tokenValidations(HttpServletRequest request) {
		if (!secureapi) {
			return true;
		}
		boolean tokenflag = false;
		String jwtToken = resolveToken(request);

		if (StringUtils.hasText(jwtToken)) {
			tokenflag = jwtProvider.validateJwtTokens(jwtToken);
			if (tokenflag) {
				String appId = getApplication(jwtToken);
				Application application = applicationDao.findOneByAppId(appId);
				if (application != null && application.getAppId() != null) {
					this.logicalSystem = application.getLogicalSystem();
					tokenflag = true;
				}

			} else {
				log.info("tokenflag false");
				tokenflag = false;
			}
		}
		return tokenflag;
	}
	
	public String resolveToken(HttpServletRequest request) {
		String bearerToken = request.getHeader("Authenticate");
		String jwtToken = request.getParameter("jwtToken");
		if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
			return bearerToken.substring(7, bearerToken.length());
		} else if (jwtToken != null) {
			return jwtToken;
		}
		return null;
	}
	
	public String getApplication(String token) {
		Claims claims = Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(token).getBody();
		return  claims.getSubject();
	}


	public String createToken(String appId) {
		long now = (new Date()).getTime();
		Date validity;
		validity = new Date(now + TOKEN_VALIDITY_IN_MILISECONDS);
		return Jwts.builder()
				.setSubject(appId)
				.signWith(SignatureAlgorithm.HS512, jwtSecret)
				.setExpiration(validity)
				.compact();
	}
	
	
	
}
