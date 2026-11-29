package com.healthcare.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration //To declare a java config class (equivalent to bean config xml file)
@EnableWebSecurity //to enable spring security
@EnableMethodSecurity //optional to add method level authorization rules
public class SecurityConfiguration {
/*
 * Configure Spring sec filter chain as a spring bean (@Bean) , to override the spring sec defaults
 * - Disable CSRF protection
 * - Disable HttpSession 
 * - Disable login / logout page generation (i.e disable form login)
 * - retain Basic Authentication scheme.
 * - Add authorization rules 
 *  - swagger , sign in , sign up , listing doctors.. 
 *   - public end points
 *  - any other request
 *   - authenticate
 *  Add HttpSecurity  as the dependency
 *   - to build sec filter chain
 */
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
		//disable CSRF protection
		http.csrf(csrf->csrf.disable());
		//disable HttpSession creation 
		http.sessionManagement(session-> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
		//enable Basic Auth support (to be kept only till JWT)
		http.httpBasic(Customizer.withDefaults());
		//add url based authentication rules 
		http.authorizeHttpRequests(request ->
//configure public end points
		request.requestMatchers("/v3/api-docs/**","/swagger-ui/**","/users/signin","/doctors/signup","/patients/signup").permitAll()
		//For HTTP method - GET , to access all doctors - public
		.requestMatchers(HttpMethod.GET, "/doctors").permitAll()
		//authenticate any other remaining request
		.anyRequest().authenticated()
		);
		return http.build();
	}
}
