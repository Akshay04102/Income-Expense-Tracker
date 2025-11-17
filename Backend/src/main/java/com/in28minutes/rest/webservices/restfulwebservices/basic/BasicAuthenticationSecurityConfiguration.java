//package com.in28minutes.rest.webservices.restfulwebservices.basic;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.http.HttpMethod;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.http.SessionCreationPolicy;
//import org.springframework.security.web.SecurityFilterChain;
//
////@Configuration
//public class BasicAuthenticationSecurityConfiguration {
//
//	@Bean
//	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {   // HttpSecurity - allows us to congiure http security
//		http.authorizeHttpRequests(
//				auth ->auth
//				.antMatchers(HttpMethod.OPTIONS, "/**").permitAll()
//				.anyRequest().authenticated());
//		
//		http.httpBasic(Customizer.withDefaults());  // it provides login popup instead of login page
//		
//		//the above are default features 
//		
//		http.sessionManagement(
//				session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
//		//SessionCreationPolicy.STATELESS → Spring won’t create sessions.
//		//Each request must include credentials (like an API with Basic Auth or JWT).
//		http.csrf().disable();
//		return http.build();
//	}
//}
