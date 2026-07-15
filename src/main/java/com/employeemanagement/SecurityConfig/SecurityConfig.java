package com.employeemanagement.SecurityConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	@Bean
	public SecurityFilterChain securityfilterchain(HttpSecurity http)throws Exception{
		http
		.csrf(csrf-> csrf.disable())
		.authorizeHttpRequests(auth->auth
		.requestMatchers("/api/employees/**").authenticated()
		.anyRequest().permitAll())
        .formLogin(form->form.permitAll())
        .httpBasic();
        return http.build();
		
	}

}
