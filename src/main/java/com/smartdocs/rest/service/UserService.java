package com.smartdocs.rest.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.smartdocs.dao.UserDao;
import com.smartdocs.dto.model.UpdatePasswordDto;
import com.smartdocs.dto.model.UserDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.User;
import com.smartdocs.repository.UserRepository;
import com.smartdocs.security.service.UserPrincipal;
import com.smartdocs.service.util.GeneralUtil;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private UserDao userDao;
    /**
    *  This method to create user and the user's password is securely stored in encoded form through the utilization of the Spring Security encoder {@link PasswordEncoder}
    */
	public JsonResponse create(UserDto dto) {
		if (!isValidEmail(dto.getEmail())) {
	        return new JsonResponse(JsonResponse.RESULT_FAILED, "Invalid email address", JsonResponse.STATUS_400);
	    }
		if (!GeneralUtil.isValidPassword(dto.getPassword())) {
	        return new JsonResponse(JsonResponse.RESULT_FAILED, "Invalid password", JsonResponse.STATUS_400);
	    }
		if (dto.getFirstName().length() > 40 || dto.getLastName().length() > 40) {
			return new JsonResponse(JsonResponse.RESULT_FAILED,
					"First name or last name exceeds maximum length of 40 characters", JsonResponse.STATUS_400);
		}

		 final User u = User.builder()
				    .email(dto.getEmail())
				    .firstName(dto.getFirstName())
				    .lastName(dto.getLastName())
				    .password(passwordEncoder.encode(dto.getPassword()))
				    .role(dto.getRole())
				    .channel(dto.getChannel())
				    .ocrProject(dto.getOcrProject())
	                .build();
		userRepository.save(u);
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "User created successfully", JsonResponse.STATUS_201);
	}
	
	
	private boolean isValidEmail(String email) {
		String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";	    
	    return email.matches(emailRegex);
	}

	/**
	 * This method to get user by id
	 */
	public User getUserById(String id) {
		return userRepository.findById(id).map(this::getUser)
				.orElseThrow(() -> new UsernameNotFoundException(String.format("User %s not found", id)));
	}
	
	/**
	 * retrieves {@link User} entities in a {@link Page} format
	 * 
	 * @param query Uses the query input parameter for searching based on email or
	 *              FirstName or LastName and role
	 * @return {@link Page}
	 */
	public Page<User> getAllUsers(String query,String role, int pageIndex, int pageSize, String orderBy) {
		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, pageIndex, pageSize);
		Page<User> findAllUsers = userDao.findAllUsers(query,role, pageable);
		return findAllUsers.map(this::getUser);
	}
	
	public User getUser(User user) {
		user.setAccessToken(null);
		user.setPassword("********");
		return user;
	}
	
	/**
	 * First checks if an User is present and then updates it with the provided
	 * information.
	 * 
	 * @param dto as UserDto carries {@link User} data to be processed for updating
	 * @return {@link JsonResponse}
	 * 
	 * @implNote This method always returns immediately, whether or not the update
	 *           User.
	 */
	public JsonResponse updateUser(UserPrincipal logedInUser,String id, UserDto dto) {
		
		if (!isValidEmail(dto.getEmail())) {
	        return new JsonResponse(JsonResponse.RESULT_FAILED, "Invalid email address", JsonResponse.STATUS_400);
	    }
		if (!"********".equalsIgnoreCase(dto.getPassword()) &&   !GeneralUtil.isValidPassword(dto.getPassword())) {
	        return new JsonResponse(JsonResponse.RESULT_FAILED, "Invalid password", JsonResponse.STATUS_400);
	    }

		Optional<User> existing=userRepository.findById(id) ;
		if (existing.isPresent() && dto != null) {
			
			if((logedInUser.isSystemAdmin() || logedInUser.isBusinessAdmin() || logedInUser.isCompanyUser()) 
					&& User.ROLE_SUPER_ADMIN.equalsIgnoreCase(existing.get().getRole()) ) {
				return new JsonResponse(JsonResponse.RESULT_FAILED, "You are not authorised to update Super Admin.", JsonResponse.STATUS_401);
			}

			if((logedInUser.isSystemAdmin() || logedInUser.isBusinessAdmin() || logedInUser.isCompanyUser() )
					&& User.ROLE_SUPER_ADMIN.equalsIgnoreCase(dto.getRole())) {
				return new JsonResponse(JsonResponse.RESULT_FAILED,
						"You are not authorized to update user role to Super Admin.", JsonResponse.STATUS_401);
			}
			
			if((logedInUser.isBusinessAdmin() || logedInUser.isCompanyUser()) 
					&& User.ROLE_SYSTEM_ADMIN.equalsIgnoreCase(existing.get().getRole()) ) {
				return new JsonResponse(JsonResponse.RESULT_FAILED, "You are not authorised to update System Admin.", JsonResponse.STATUS_401);
			}
			
			if((logedInUser.isBusinessAdmin() || logedInUser.isCompanyUser() )
					&& User.ROLE_SYSTEM_ADMIN.equalsIgnoreCase(dto.getRole())) {
				return new JsonResponse(JsonResponse.RESULT_FAILED,
						"You are not authorized to update user role to System Admin.", JsonResponse.STATUS_401);
			}
			
			if((logedInUser.isSystemAdmin() || logedInUser.isBusinessAdmin() || logedInUser.isCompanyUser() )
					&& !logedInUser.getEmail().equalsIgnoreCase(existing.get().getEmail())) {
				return new JsonResponse(JsonResponse.RESULT_FAILED,
						"You are not authorized to update the role of other users", JsonResponse.STATUS_401);
			}
			existing.get().setFirstName(dto.getFirstName());
			existing.get().setLastName(dto.getLastName());
			existing.get().setInvalidPasswordAttempts(dto.getInvalidPasswordAttempts());
			if (!"********".equalsIgnoreCase(dto.getPassword()))
			{
				existing.get().setAccessToken(null);
				existing.get().setPassword(passwordEncoder.encode(dto.getPassword()));
			}
			
			existing.get().setRole(dto.getRole());
			existing.get().setChannel(dto.getChannel());
			existing.get().setOcrProject(dto.getOcrProject());
			userRepository.save(existing.get());
			
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "User updated successfully", JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED,
				String.format(
						"The requested resource with ID %s was not found in the User or the provided data is null.",
						id),
				JsonResponse.STATUS_404);
	}
	
	/**
	 * This method deletes an {@link User} from the table.
	 * 
	 * @return {@link JsonResponse}
	 */
	public JsonResponse deleteUser(UserPrincipal logedInUser,String id) {
		
		Optional<User> existing=userRepository.findById(id) ;
		if (existing.isPresent()) {
			if(logedInUser.isSystemAdmin() && logedInUser.isBusinessAdmin() && logedInUser.isCompanyUser() 
					&& User.ROLE_SUPER_ADMIN.equalsIgnoreCase(existing.get().getRole()) ) {
				return new JsonResponse(JsonResponse.RESULT_FAILED, "You are not authorised to delete Super Admin.", JsonResponse.STATUS_401);
			}
		}
		long removedCount = userRepository.removeById(id);
				if (removedCount > 0) {
			
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "User deleted successfully", JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED,
				"The requested resource could not be deleted because it was not found.", JsonResponse.STATUS_404);
	}

	public Optional<User> getUserByEmail(String email) {
		if (email != null) {
			email = email.toLowerCase();
		}
		return userRepository.findFirstByEmail(email);
	}

	public JsonResponse updatePassword(UserPrincipal logedInUser, UpdatePasswordDto updatePasswordDto) {
		if (updatePasswordDto != null && updatePasswordDto.getOldPassword() != null
				&& updatePasswordDto.getNewPassword() != null) {
			try {
				
				if (!GeneralUtil.isValidPassword(updatePasswordDto.getNewPassword())) {
			        return new JsonResponse(JsonResponse.RESULT_FAILED, "Password should be as per policy.", JsonResponse.STATUS_400);
			    }
				
				Authentication authentication = authenticationManager
						.authenticate(new UsernamePasswordAuthenticationToken(logedInUser.getEmail(),
								updatePasswordDto.getOldPassword()));
				SecurityContextHolder.getContext().setAuthentication(authentication);
				UserPrincipal authenticatedUser = ((UserPrincipal) authentication.getPrincipal());
				if (authenticatedUser.getEmail().equalsIgnoreCase(logedInUser.getEmail())) {
					Optional<User> user = userRepository.findFirstByEmail(logedInUser.getEmail());
					if (user.isPresent()) {
						user.get().setPassword(passwordEncoder.encode(updatePasswordDto.getNewPassword()));
						user.get().setAccessToken(null);
						userRepository.save(user.get());
						return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Password updated successfully",
								JsonResponse.STATUS_200);
					}

				} else {
					return new JsonResponse(JsonResponse.RESULT_FAILED, "Current password is incorrect",
							JsonResponse.STATUS_400);
				}
			}

			catch (BadCredentialsException ex) {
				throw new BadCredentialsException("INCORRECT CREDENTIALS");

			}
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "UnAuthorized", JsonResponse.STATUS_401);
	}
	
}
