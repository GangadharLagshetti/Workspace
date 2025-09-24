package com.cfs.login.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cfs.login.model.JwtRequest;
import com.cfs.login.model.JwtResponse;
import com.cfs.login.model.User;
import com.cfs.login.security.JwtHelper;
import com.cfs.login.service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private UserService userService;

    @Autowired
    private JwtHelper helper;

    private Logger logger = LoggerFactory.getLogger(AuthController.class);


    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@RequestBody JwtRequest request) {
        System.out.println("50 request.getUsername(): "+request.getUsername()+"   ::  request.getPassword():: "+request.getPassword());
        this.doAuthenticate(request.getUsername(), request.getPassword());
        System.out.println("52 request.getUsername(): "+request.getUsername()+"   ::  request.getPassword():: "+request.getPassword());
        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());
        // Fetch user rights (e.g., screen IDs) from the database or service
        List<String> userRights = userService.fetchUserRightsByUsername(request.getUsername());
    	System.out.println("ithe pan allaa ::"+userRights);
        String token = this.helper.generateToken(userDetails, userRights);
        System.out.println("token:: "+token);
        JwtResponse jwtResponse = new JwtResponse(token, userDetails.getUsername(),userRights);
        return new ResponseEntity<>(jwtResponse, HttpStatus.OK);
 
        //return new ResponseEntity<>( HttpStatus.OK);
    }

	private void doAuthenticate(String email, String password) {
		System.out.println("authentication:: ");
        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(email, password);
        try {
    		System.out.println("authentication:: "+authentication);
            manager.authenticate(authentication);
        } catch (BadCredentialsException e) {
            throw new BadCredentialsException(" Invalid Username or Password  !!");
        }
    }

    @ExceptionHandler(BadCredentialsException.class)
    public String exceptionHandler() {
        return "Credentials Invalid !!";
    }

    // Validate JWT Token
    @GetMapping("/validate")
    public ResponseEntity<String> validateToken(@RequestHeader("Authorization") String token) {
        try {
        	System.out.println("isValid:: ");
            // Remove "Bearer " prefix from the token (if it exists)
            if (token != null && token.startsWith("Bearer ")) {
                token = token.substring(7); // Extract the token part
            }
			String username = helper.getUsernameFromToken(token);
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);

            // Validate the token using JwtHelper
            boolean isValid = helper.validateToken(token,userDetails);
        	System.out.println("isValid:: "+isValid);
            if (isValid) {
                return new ResponseEntity<>("Token is valid", HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Token is invalid or expired", HttpStatus.UNAUTHORIZED);
            }
        } catch (Exception e) {
            // Handle any errors during token validation
            logger.error("Token validation failed: {}", e.getMessage());
            return new ResponseEntity<>("Token validation failed", HttpStatus.BAD_REQUEST);
        }
    }
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody User user) {
        try {
            userService.registerUser(user);
            return ResponseEntity.ok("User registered successfully!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
