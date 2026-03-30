package com.smartdocs.security.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.smartdocs.model.User;
import com.smartdocs.repository.UserRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

	@Autowired
	private UserRepository userRepository;

	public boolean logoutDeleteToken(String app, String email) {
		log.info("UserDetailsServiceImpl -> logoutDeleteToken for: {}", email);
		Optional<User> user = userRepository.findFirstByEmail(email);
		if (user.isPresent()) {
			user.get().setAccessToken(user.get().getAccessToken());
			userRepository.save(user.get());
		}
		return true;
	}

	@Override
	@Transactional
	public UserDetails loadUserByUsername(String username)
			throws UsernameNotFoundException, LockedException, DisabledException {
		log.debug("loadUserByUsername {}", username);
		User user = userRepository.findFirstByEmail(username).orElseThrow(
				() -> new UsernameNotFoundException("User Not Found with -> username or email : " + username));
		
		if(user.getInvalidPasswordAttempts() > 6) {
			log.error("{} Account is locked due to incorrect password attempts.", user.getEmail());
    		throw new LockedException("ACOUNT_LOCKED_INVALID_ATTEMPTS") ;
    	}
		
		log.debug("user Found {}", user.getId());
		return UserPrincipal.build(user);
	}
	

}