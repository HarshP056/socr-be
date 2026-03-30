package com.smartdocs.dao;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Collation;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import com.smartdocs.model.User;

@Repository
public class UserDao {
	
	@Autowired
	@Qualifier("socrMongoTemplate")
	private MongoTemplate mongoOperation;

	public Page<User> findAllUsers(String query, String role, Pageable pageable) {
		Criteria criteria = Criteria.where("id").ne("0");

		if (query != null && !query.trim().isEmpty()) {
			String[] nameParts = query.trim().split("\\s+");
			String firstNamePart = nameParts.length > 0 ? nameParts[0] : "";
			String lastNamePart = nameParts.length > 1 ? nameParts[1] : "";

			Criteria nameCriteria = new Criteria().orOperator(Criteria.where("firstName").regex("(?i)" + query),
					Criteria.where("lastName").regex("(?i)" + query),
					Criteria.where("firstName").regex("(?i)" + firstNamePart)
							.andOperator(Criteria.where("lastName").regex("(?i)" + lastNamePart)),
					Criteria.where("email").regex("(?i)" + query));

			criteria.andOperator(nameCriteria);
		}
		if (role != null) {
			criteria.and("role").is(role);
		}

		final Query mongoQuery = new Query(criteria).collation(Collation.of("en")).with(pageable);

		List<User> list = mongoOperation.find(mongoQuery, User.class);

		return new PageImpl<>(list, pageable, mongoOperation.count(new Query(criteria), User.class));
	}

}
