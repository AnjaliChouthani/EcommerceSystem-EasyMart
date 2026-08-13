package com.example.demo.jwt;

import java.io.IOException;

import org.apache.catalina.startup.UserDatabase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
	
	@Autowired
	private JwtUtil jwtUtil;
	
	
	@Autowired
	private CustomUserDetail customUserDetail;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		
	String header=	request.getHeader("Authorization");
	
	if(header==null || !header.startsWith("Bearer ")) {
		filterChain.doFilter(request, response);
		return;
	}
		
		
	String token=header.substring(7);
	
	
	
String userName=jwtUtil.extractUserName(token);

if(SecurityContextHolder.getContext()==null ) {
UserDetails userDetails= customUserDetail.loadUserByUsername(userName);
 


boolean isValid=jwtUtil.validateToken(token, userDetails);

if(isValid) {
	
	UsernamePasswordAuthenticationToken authToken=new UsernamePasswordAuthenticationToken(userDetails, null,userDetails.getAuthorities());
	 authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
	SecurityContextHolder.getContext().setAuthentication(authToken);
}
}

filterChain.doFilter(request, response);	
	}

}
