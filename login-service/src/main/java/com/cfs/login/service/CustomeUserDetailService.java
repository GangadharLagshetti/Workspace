package com.cfs.login.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.cfs.login.model.User;
import com.cfs.login.repository.UserRepository;


@Service
public class CustomeUserDetailService implements UserDetailsService {

	@Autowired
    private UserRepository userRepository;
    
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		User user = null;
		System.out.println("dbtun : "+username);
		try {
			user = userRepository.findByUsername(username);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}

	    if (user == null) {
	        System.out.println("User not found for username: " + username);
	        throw new UsernameNotFoundException("User not found");
	    }
		System.out.println("dbtun data kadla ahe:: "+user);
		return user;
	}

}
