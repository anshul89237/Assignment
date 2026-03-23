package com.lpu.ClassPractice.Config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;


@EnableMethodSecurity /// preauthorize and postauthorize
@Configuration
@EnableWebSecurity
public class WebSecurityConfig {
//	
//	@Bean
//	public SecurityFilterChain filterChain(HttpSecurity http)
//	{
//		http.authorizeHttpRequests((req) -> 
//				
//				req.requestMatchers("/reg", "/error").permitAll() // means for these two endpoints we don't need login page rest for all endpoint we need login page
//				.anyRequest().authenticated()); // check for logim
////				req.anyRequest().denyAll(); // reject all request
//			
//		http.formLogin(Customizer.withDefaults()); // chrome login page
//		http.httpBasic(Customizer.withDefaults()); // postman basic auth
//		
//		return http.build();
//	}	
	
	
//	@Bean
//	public SecurityFilterChain filterChain(HttpSecurity http)
//	{
//		http.authorizeHttpRequests((req) -> 
//			req.requestMatchers("/reg").permitAll()
//			.anyRequest().authenticated());
//		
//		http.formLogin(Customizer.withDefaults());
//		
//		return http.build();
//	}
	
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception
	{
//		http.csrf(c -> c.disable());
//		http.sessionManagement((s) -> s.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED));
		http.cors(c -> {});
		http.authorizeHttpRequests((req) -> 
				req.requestMatchers("/customer/register", "/customer/public", "/error").permitAll()
				.requestMatchers("/customer/delete/**").hasRole("ADMIN")
				.requestMatchers("/customer/update").hasAnyRole("ADMIN", "USER")
				.requestMatchers("/customer/findAll").hasRole("ADMIN")
				.anyRequest().authenticated());
		
		http.formLogin(Customizer.withDefaults());
		http.httpBasic(Customizer.withDefaults());
		return http.build();
	}
	
	@Bean
	public PasswordEncoder encoder() 
	{
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public CorsConfigurationSource corsConfigurationSource()
	{
		CorsConfiguration config = new CorsConfiguration();
		
		config.setAllowedOrigins(List.of("http://localhost:3000"));
		config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE"));
		config.setAllowedHeaders(List.of("*"));
		config.setAllowCredentials(true);
		
		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		
		source.registerCorsConfiguration("/**", config);
		
		return source;
	}
	
//	@Bean
//	public UserDetailsService detailsService()
//	{	
//		UserDetails user1 = User
//				.withUsername("ansh")
//				.password("{noop}123")
//				.roles("admin")
//				.build();
//		
//		UserDetails user2 = User
//				.withUsername("raju")
//				.password("{noop}321")
//				.roles("read")
//				.build();
//		
//		return new InMemoryUserDetailsManager(user1, user2);
//	}
	
}
