package com.smartdocs.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import com.smartdocs.security.jwt.JwtAuthEntryPoint;
import com.smartdocs.security.jwt.JwtAuthTokenFilter;
import com.smartdocs.security.jwt.RestAccessDeniedHandler;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class WebSecurityConfig {
	
	private final RestAccessDeniedHandler accessDeniedHandler;
	private final JwtAuthEntryPoint unauthorizedHandler;
	
	public WebSecurityConfig(RestAccessDeniedHandler accessDeniedHandler, JwtAuthEntryPoint unauthorizedHandler) {
		this.accessDeniedHandler = accessDeniedHandler;
		this.unauthorizedHandler = unauthorizedHandler;
	}

	@Bean
    BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
	
	@Bean
	AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
		return authConfig.getAuthenticationManager();
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		return http.cors(corsConfigurer -> corsConfigurer.configurationSource(request -> {
			CorsConfiguration corsConfig = new CorsConfiguration();
			corsConfig.applyPermitDefaultValues();
			corsConfig.addAllowedOrigin("*");
			corsConfig.addAllowedMethod("*");
			corsConfig.addAllowedHeader("*");
			return corsConfig;
		})).csrf(AbstractHttpConfigurer::disable)
				.authorizeHttpRequests(
						auth -> auth.requestMatchers(AUTH_WHITELIST).permitAll().anyRequest().permitAll())
				.exceptionHandling(exception -> exception.accessDeniedHandler(accessDeniedHandler)
						.authenticationEntryPoint(unauthorizedHandler))
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.addFilterBefore(authenticationJwtTokenFilter(), UsernamePasswordAuthenticationFilter.class).build();
	}
	
	private static final String[] AUTH_WHITELIST = {"/auth/**",
			"/swagger-ui/**",
			"/swagger-ui.html/**",
			"/v3/api-docs/**",
			"/v2/api-docs",
			"/swagger-resources/**",
			"/webjars/**",
			"/v3/api-docs/swagger-config"
	};
	
  
	@Bean
	WebSecurityCustomizer webSecurityCustomizer() {
		return web -> web.ignoring().requestMatchers("/js/**",
													 "/css/**",
													 "/views/**",
													 "/");
	}

	@Bean
	JwtAuthTokenFilter authenticationJwtTokenFilter() {
		return new JwtAuthTokenFilter();
	}

}

 