package com.example.demo.jwt;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.example.demo.entity.Users;
import com.example.demo.repo.UserRepo;

@Component
public class CustomUserDetail  implements UserDetailsService{

	
	@Autowired
	private UserRepo userRepo;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	
		
		  Optional<Users>optionalUser=  userRepo.findByUserName(username);
		  if(!optionalUser.isPresent()) {
			  throw new  UsernameNotFoundException("Not Found user with username "+ username);
		  }
		  
		 Users userData= optionalUser.get();
		 
		  List<SimpleGrantedAuthority> authority= List.of(new SimpleGrantedAuthority("ROLE_"+ userData.getRole().toString()));
		  
		return new User(userData.getName(),userData.getPassword(),authority);
	}

	
}
