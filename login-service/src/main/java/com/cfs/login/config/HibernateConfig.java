package com.cfs.login.config;

import com.cfs.login.interceptor.SQLLoggingInterceptor;

import jakarta.persistence.EntityManagerFactory;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class HibernateConfig {

    @Bean
    public SQLLoggingInterceptor sqlLoggingInterceptor(EntityManagerFactory entityManagerFactory) {
        return new SQLLoggingInterceptor();
    }
}
