package com.divine.jouranalApp.Config;

import com.divine.jouranalApp.filter.JwtFilter;
import com.divine.jouranalApp.service.UserDetailServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SpringSecurity {

 @Autowired
 private UserDetailServiceImpl userDetailsService;

 @Autowired
 private JwtFilter jwtFilter ;

 @Bean
 public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

  http
          .authenticationProvider(authenticationProvider())
          .authorizeHttpRequests(auth -> auth
                  .requestMatchers("/journal/**", "/user/**").authenticated()
                  .requestMatchers("/admin/**").hasRole("ADMIN")
                  .anyRequest().permitAll()
          )
          .sessionManagement(session ->
                  session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
          )
          .csrf(csrf -> csrf.disable());
          http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

  return http.build();
 }

 @Bean
 public AuthenticationProvider authenticationProvider() {
  org.springframework.security.authentication.dao.DaoAuthenticationProvider provider =
          new org.springframework.security.authentication.dao.DaoAuthenticationProvider();

  provider.setUserDetailsService(userDetailsService);
  provider.setPasswordEncoder(passwordEncoder());

  return provider;
 }

 @Bean
 public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
  return config.getAuthenticationManager();
 }

 @Bean
 public PasswordEncoder passwordEncoder(){
  return new BCryptPasswordEncoder();
 }


}

