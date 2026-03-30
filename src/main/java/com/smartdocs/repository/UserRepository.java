package com.smartdocs.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.model.User;

/**
 * Extension of  to provide repository methods to persist and retrieve information for the User entity 
 *
 * @author Smartdocs R&D Team
 * @version  1.0
 */
@Repository
public interface UserRepository extends MongoRepository<User, String> {
	
	 /**
     *  This method returns the entity with the given identifier if one exists or null otherwise
     */
	User findOneByAccessToken(String accessToken);
	
     /**
     *  This method retrieves data from the start of a set of records by email
     */
	Optional<User> findFirstByEmail(String email);
		
	long removeById(String id);

}
