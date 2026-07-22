package com.codewithsudha.blog.config;

import com.codewithsudha.blog.security.JwtAuthenticationEntryPoint;
import com.codewithsudha.blog.security.JwtAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@EnableMethodSecurity
@EnableWebSecurity
@Configuration
public class SecurityConfig {

     public static final String[] PUBLIC_URLS = {

             "/auth/**",
             "/v3/api-docs/**",
             "/swagger-resources/**",
             "/swagger-ui/**",
             "/swagger-ui.html",
             "/webjars/**"
     };


    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        //configuration

        http.csrf(csrf->csrf.disable())
                .cors(cors->cors.disable())
                .authorizeHttpRequests(
                        auth->

                                auth.requestMatchers(PUBLIC_URLS).permitAll()
                                        .requestMatchers("/auth/login").permitAll()
                                        .requestMatchers("/auth/create-user").permitAll()

                                        // Sirf ADMIN kar sakta hai users delete
                                        .requestMatchers(HttpMethod.DELETE, "/api/users/**").hasRole("ADMIN")

                                        // Sirf ADMIN dekh sakta hai sab users
                                        .requestMatchers(HttpMethod.GET, "/api/users/**").hasRole("ADMIN")

                                        // Normal USER apna data update kar sakta hai
                                        .requestMatchers(HttpMethod.PUT, "/api/users/**").hasAnyRole("ADMIN", "USER")

                                        // Posts aur Categories — dono ke liye
                                        .requestMatchers("/api/**").hasAnyRole("ADMIN", "USER")

                                        .anyRequest().authenticated())
                                     .exceptionHandling(ex->ex.authenticationEntryPoint(jwtAuthenticationEntryPoint))
                .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));


           http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

           return http.build();
    }

    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider() {

        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);
        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration builder) throws Exception{
        return builder.getAuthenticationManager();
    }
}



