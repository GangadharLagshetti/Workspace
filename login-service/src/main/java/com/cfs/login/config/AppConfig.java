package com.cfs.login.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;


@Configuration
@EnableJpaRepositories(basePackages = "com.cfs.login.repository")
public class AppConfig {


	/*
	@Bean
	public UserDetailsService userDetailsService() {
		UserDetails userAdminDetails = User.builder()
				.username("ganga")
				.password(passwordEncoder().encode("ganga"))
				.roles("ADMIN")
				.build();
		UserDetails userOperationDetails = User.builder()
				.username("mamta")
				.password(passwordEncoder().encode("mamta"))
				.roles("ADMIN")
				.build();
		return new InMemoryUserDetailsManager(userAdminDetails,userOperationDetails);
	}
    @Bean
    public UserDetailsService userDetailsService() {
        return new DatabaseUserDetailsService(); // Your custom implementation that loads user from DB
    }
	@Bean
	public PasswordEncoder passwordEncoder() {
		// TODO Auto-generated method stub
		return new BCryptPasswordEncoder();
	}
	 */

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration builder) throws Exception {
		return builder.getAuthenticationManager();
	}
}
