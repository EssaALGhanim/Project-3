package com.example.project3.Config;

import com.example.project3.MyUserDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@RequiredArgsConstructor
@EnableWebSecurity
public class ConfigSecurity {

    private final MyUserDetailsService myUserDetailsService;

    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider() {
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
        daoAuthenticationProvider.setUserDetailsService(myUserDetailsService);
        daoAuthenticationProvider.setPasswordEncoder(new BCryptPasswordEncoder());
        return daoAuthenticationProvider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf().disable()
                .sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                .and()
                .authenticationProvider(daoAuthenticationProvider())
                .authorizeHttpRequests()
                .requestMatchers("/api/v1/auth/get/all").hasAnyAuthority("ADMIN")
                .requestMatchers("/api/v1/auth/register").permitAll()
                .requestMatchers("/api/v1/account/activate/account/**").hasAnyAuthority("ADMIN")
                .requestMatchers("/api/v1/account/get/all").hasAnyAuthority("ADMIN")
                .requestMatchers("/api/v1/account/get/account/{id}").hasAnyAuthority("ADMIN")
                .requestMatchers("/api/v1/account/delete/my-account/**").hasAnyAuthority("CUSTOMER")
                .requestMatchers("/api/v1/account/delete/account/{id}").hasAnyAuthority("ADMIN")
                .requestMatchers("/api/v1/account/activate/account/**").hasAnyAuthority("ADMIN")
                .requestMatchers("/api/v1/account/ban/account/**").hasAnyAuthority("ADMIN")
                .requestMatchers("/api/v1/account/deposit/**").hasAnyAuthority("CUSTOMER")
                .requestMatchers("/api/v1/account/withdraw/**").hasAnyAuthority("CUSTOMER")
                .requestMatchers("/api/v1/account/transfer/**").hasAnyAuthority("CUSTOMER")
                .requestMatchers("/api/v1/customer/get/all").hasAnyAuthority("ADMIN")
                .requestMatchers("/api/v1/customer/register").permitAll()
                .requestMatchers("api/v1/customer/update/{id}").hasAnyAuthority("ADMIN","EMPLOYEE")
                .requestMatchers("/api/v1/customer/update/my-info/**").hasAnyAuthority("CUSTOMER")
                .requestMatchers("api/v1/customer/delete/my-account/**").hasAnyAuthority("CUSTOMER")
                .requestMatchers("api/v1/customer/delete/customer/**").hasAnyAuthority("ADMIN","EMPLOYEE")
                .requestMatchers("/api/v1/customer/add-new-account").hasAnyAuthority("CUSTOMER")
                .requestMatchers("/api/v1/employee/get/all").hasAnyAuthority("ADMIN")
                .requestMatchers("/api/v1/employee/register").permitAll()
                .requestMatchers("/api/v1/employee/update/my-info/**").hasAnyAuthority("EMPLOYEE")
                .requestMatchers("/api/v1/employee/update/**").hasAnyAuthority("ADMIN")
                .requestMatchers("/api/v1/employee/delete/my-account/**").hasAnyAuthority("EMPLOYEE")
                .anyRequest().authenticated()
                .and()
                .logout().logoutUrl("/api/v1/auth/logout")
                .deleteCookies("JSESSIONID")
                .invalidateHttpSession(true)
                .and()
                .httpBasic();

        return http.build();
    }



}
