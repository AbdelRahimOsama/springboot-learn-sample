package com.example.testapis.Config;

import com.example.testapis.Config.Filter.AuthFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
@EnableMethodSecurity
public class SecurityConfig {
    // memory
    /*@Bean
    public UserDetailsService userDetailsService() {
        UserDetails user1 = User.withUsername("user1").password("{bcrypt}$2a$12$veMGRhf.Do4WsIxseKEKFO9ZddGIpqzGz7W7/FILI2swsSVWDyUQW")
                        .roles("USER","ADMIN").build();
        UserDetails user2= User.withUsername("user2").password("{noop}password2").roles("USER").build();
        UserDetails user3= User.withUsername("user3").password("{noop}password3").roles("USER","MANAGER").build();
        return new InMemoryUserDetailsManager(user1, user2, user3);
    }*/
    //database
//    @Bean
//    public UserDetailsManager userDetailsManager(DataSource dataSource) {
//            JdbcUserDetailsManager userDetailsManager = new JdbcUserDetailsManager(dataSource);
//            return userDetailsManager;
//    }

    public static final String[] PUBLIC_APIS={
            "/auth/**",
            "/v3/**",
            "/swagger-ui/**",
    };

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, AuthFilter authFilter) throws Exception {
        http.csrf(AbstractHttpConfigurer::disable);
        http.sessionManagement(sessionManagement -> sessionManagement.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        http.authorizeHttpRequests(api -> api
                .requestMatchers(PUBLIC_APIS).permitAll()
                .anyRequest().authenticated());

        // خلي الـ AuthFilter يشتغل قبل الـ UsernamePasswordAuthenticationFilter
        http.addFilterBefore(authFilter, UsernamePasswordAuthenticationFilter.class);

        http.httpBasic(Customizer.withDefaults());

        return http.build();
    }

}
