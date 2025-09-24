package com.cfs.login.controller;

import com.cfs.login.model.JwtRequest;
import com.cfs.login.model.JwtResponse;
import com.cfs.login.security.JwtHelper;
import com.cfs.login.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;

class AuthControllerTest {

    @Mock
    private UserDetailsService userDetailsService;

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private JwtHelper jwtHelper;

    @Mock
    private UserService userService;   

    @InjectMocks
    private AuthController authController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testLogin() {
        // Mock input
        JwtRequest jwtRequest = new JwtRequest("ganga", "ganga");

        // Mock authentication
        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenReturn(null);

        // Mock UserDetails
        UserDetails mockUserDetails = mock(UserDetails.class);
        when(mockUserDetails.getUsername()).thenReturn("ganga");
        when(userDetailsService.loadUserByUsername("ganga")).thenReturn(mockUserDetails);

        // Mock user rights
        when(userService.fetchUserRightsByUsername("ganga"))
                .thenReturn(List.of("SCREEN_1", "SCREEN_2"));

        // Mock token generation with rights
        when(jwtHelper.generateToken(any(UserDetails.class), anyList()))
                .thenReturn("mock-jwt-token");

        // Execute the method
        ResponseEntity<?> response = authController.login(jwtRequest);

        // Validate the response
        JwtResponse jwtResponse = (JwtResponse) response.getBody();
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("mock-jwt-token", jwtResponse.getJwtToken());
        assertEquals("ganga", jwtResponse.getUsername());
        assertEquals(List.of("SCREEN_1", "SCREEN_2"), jwtResponse.getScreenRights());

        // Verify interactions
        verify(authenticationManager, times(1))
                .authenticate(any(UsernamePasswordAuthenticationToken.class));
        verify(userDetailsService, times(1))
                .loadUserByUsername("ganga");
        verify(userService, times(1))
                .fetchUserRightsByUsername("ganga");
        verify(jwtHelper, times(1))
                .generateToken(any(UserDetails.class), anyList());
    }
}
