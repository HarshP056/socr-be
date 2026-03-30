package com.smartdocs.security.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.smartdocs.model.User;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class UserPrincipal implements UserDetails {

	private static final long serialVersionUID = 1L;

	private String id;

	private String name;

	private String email;

	private String role;

	@JsonIgnore
	private String password;

	@JsonDeserialize(using = CustomAuthorityDeserializer.class)
	private Collection<? extends SimpleGrantedAuthority> authorities;

	private String dateformate;

	private String dateAndTimeFormate;
	private List<String> channel;
	private List<String> ocrProject;
	
	public UserPrincipal(User user, Collection<? extends SimpleGrantedAuthority> authorities ) {
		this.id = user.getId()+"";
		this.name = user.getFirstName() + " " + user.getLastName();
		this.email = user.getEmail();
		this.password = user.getPassword();
		this.role = user.getRole();
		this.authorities = authorities;
		this.setChannel(user.getChannel());
		this.setOcrProject(user.getOcrProject());
	}

	public String getDateformate() {
		return dateformate;
	}

	public void setDateformate(String dateformate) {
		this.dateformate = dateformate;
	}

	public String getDateAndTimeFormate() {
		return dateAndTimeFormate;
	}

	public void setDateAndTimeFormate(String dateAndTimeFormate) {
		this.dateAndTimeFormate = dateAndTimeFormate;
	}

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	@Override
	public String getUsername() {
		return email;
	}

	@Override
	public String getPassword() {
		return password;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return authorities;
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	public boolean isEnabled() {
		return true;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || getClass() != o.getClass())
			return false;

		UserPrincipal user = (UserPrincipal) o;
		return Objects.equals(id, user.id);
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((email == null) ? 0 : email.hashCode());

		result = prime * result + ((name == null) ? 0 : name.hashCode());
		return result;
	}


	public String getRole() {
		return role;
	}

	public boolean isSuperAdmin(){
		if(this.role==null) return false;
		return (this.role.equals(User.ROLE_SUPER_ADMIN));
	}

	public boolean isSystemAdmin(){
		if(this.role==null) return false;
		return (this.role.equals(User.ROLE_SYSTEM_ADMIN));
	}
	
	public boolean isBusinessAdmin(){
		if(this.role==null) return false;
		return (this.role.equals(User.ROLE_BUSINESS_ADMIN));
	}
	
	public boolean isCompanyUser(){
		if(this.role==null) return false;
		return (this.role.equals(User.ROLE_COMPANY_USER));
	}
	
	private static List<SimpleGrantedAuthority> getGrantAuthorities(User user) {
		log.info("UserPrinciple -> getGrantAuthorities for {}", user.getEmail());
		List<SimpleGrantedAuthority> authorities = new ArrayList<>();
		if (user.getRole().equals(User.ROLE_SUPER_ADMIN)) {
			authorities.add(new SimpleGrantedAuthority(com.smartdocs.constant.RoleName.ROLE_SUPER_ADMIN.name()));
		} 
		else if (user.getRole().equals(User.ROLE_SYSTEM_ADMIN)) {
			authorities.add(new SimpleGrantedAuthority(com.smartdocs.constant.RoleName.ROLE_SYSTEM_ADMIN.name()));
		} 
		else if (user.getRole().equals(User.ROLE_BUSINESS_ADMIN)) {
			authorities.add(new SimpleGrantedAuthority(com.smartdocs.constant.RoleName.ROLE_BUSINESS_ADMIN.name()));
		} 
		else if (user.getRole().equals(User.ROLE_COMPANY_USER)) {
			authorities.add(new SimpleGrantedAuthority(com.smartdocs.constant.RoleName.ROLE_COMPANY_USER.name()));
		} 
		return authorities;
	}

	public static UserPrincipal build(User user) {
		log.info("UserPrinciple -> build");
		List<SimpleGrantedAuthority> authorities = getGrantAuthorities(user);
		return new UserPrincipal(user, authorities
		);
	}

	public List<String> getChannel() {
		return channel;
	}

	public void setChannel(List<String> channel) {
		this.channel = channel;
	}

	public List<String> getOcrProject() {
		return ocrProject;
	}

	public void setOcrProject(List<String> ocrProject) {
		this.ocrProject = ocrProject;
	}



}
