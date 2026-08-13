package com.example.demo.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Users;

@Repository
public interface UserRepo extends JpaRepository<Users, Long>{
	
	
	
	    @Query(value="select * from users where email_id = :name and is_deleted = false",nativeQuery = true)
	    Optional<Users> findByUserName(@Param("name")String username);

	 
	    boolean existsByEmailIdOrMobileNumber(String emailId,String mobileNumber);


		
	
	

}
