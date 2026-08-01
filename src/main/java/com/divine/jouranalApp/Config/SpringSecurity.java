package com.divine.jouranalApp.Config;

import com.divine.jouranalApp.filter.JwtFilter;
import java.util.List;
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
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
public class SpringSecurity {

 @Autowired
 private UserDetailServiceImpl userDetailsService;

 @Autowired
 private JwtFilter jwtFilter ;

 @Bean
 public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
  http
          .cors(cors -> cors.configurationSource(corsConfigurationSource()))
          .csrf(csrf -> csrf.disable())
          .authenticationProvider(authenticationProvider())
          .authorizeHttpRequests(auth -> auth
                  .requestMatchers("/public/**").permitAll()
                  .requestMatchers("/admin/**").hasRole("ADMIN")
                  .requestMatchers("/user/**").authenticated()
                  .anyRequest().permitAll()
          )
          .sessionManagement(session ->
                  session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
          );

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
 @Bean
 public CorsConfigurationSource corsConfigurationSource() {
  CorsConfiguration configuration = new CorsConfiguration();

  // FIX: Separate each URL with commas and quotes.
  // Make sure there are NO trailing slashes at the end of the URLs.
  configuration.setAllowedOrigins(List.of(
          "http://localhost:5173",
          "http://localhost:5174",
          "https://jdh7stwg-5173.inc1.devtunnels.ms",
          "https://jdh7stwg-5174.inc1.devtunnels.ms"
  ));

  configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
  configuration.setAllowedHeaders(List.of("*"));
  configuration.setAllowCredentials(true);

  UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
  source.registerCorsConfiguration("/**", configuration);

  return source;
 }


}

