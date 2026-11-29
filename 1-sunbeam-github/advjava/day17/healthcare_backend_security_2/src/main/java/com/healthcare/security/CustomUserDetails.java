//package com.healthcare.security;
//
//import java.util.Collection;
//import java.util.List;
//
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.userdetails.UserDetails;
//
//import com.healthcare.entities.UserEntity;
//
//public class CustomUserDetails implements UserDetails {
//	
//	private final UserEntity userEntity;	
//
//	public CustomUserDetails(UserEntity userEntity) {
//		super();
//		this.userEntity = userEntity;
//	}
//
//	@Override
//	public Collection<? extends GrantedAuthority> getAuthorities() {
//		// TODO Auto-generated method stub
//		return List.of(new SimpleGrantedAuthority(userEntity.getUserRole().name()));
//				
//	}
//	@Override
//	public String getPassword() {		
//		return userEntity.getPassword();
//	}
//	@Override
//	public String getUsername() {		
//		return userEntity.getEmail();
//	}
//
//}
