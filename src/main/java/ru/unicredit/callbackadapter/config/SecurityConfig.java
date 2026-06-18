package ru.unicredit.callbackadapter.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

	private static final String ROLE_CALLBACK = "CALLBACK";
	private static final String ROLE_MS = "MS";

	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		return http
				.csrf(AbstractHttpConfigurer::disable)
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.authorizeHttpRequests(authorize -> authorize
						.requestMatchers("/api/v4/organisation/callback/**").hasRole(ROLE_CALLBACK)
						.requestMatchers("/api/ms/**").hasRole(ROLE_MS)
						.anyRequest().authenticated())
				.httpBasic(Customizer.withDefaults())
				.build();
	}

	@Bean
	UserDetailsService userDetailsService(
			@Value("${app.security.callback.username}") String callbackUsername,
			@Value("${app.security.callback.password}") String callbackPassword,
			@Value("${app.security.ms.username}") String msUsername,
			@Value("${app.security.ms.password}") String msPassword) {
		return new InMemoryUserDetailsManager(
				User.withUsername(callbackUsername)
						.password("{noop}" + callbackPassword)
						.roles(ROLE_CALLBACK)
						.build(),
				User.withUsername(msUsername)
						.password("{noop}" + msPassword)
						.roles(ROLE_MS)
						.build()
		);
	}
}
