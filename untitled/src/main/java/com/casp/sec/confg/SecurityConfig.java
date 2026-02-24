package com.casp.sec.confg;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * @author Hamid Khatami(khatami@caspco.ir)
 * @version 1.0 2026.0224
 * @since 1.0
 */
@Configuration
public class SecurityConfig {

  @Bean
  public PasswordEncoder passwordEncoder() {
    return NoOpPasswordEncoder.getInstance();
  }

  @Bean
  public SecurityFilterChain configure(HttpSecurity http) throws Exception {
    http.httpBasic(Customizer.withDefaults());
    //    http.authorizeHttpRequests(c->c.anyRequest().authenticated());
    http.authorizeHttpRequests(c -> c.anyRequest().authenticated());
    var user = User.withUsername("user").password("123456").authorities("read").build();
    var userDetailsService=new InMemoryUserDetailsManager(user);
    http.userDetailsService(userDetailsService);
    return http.build();
  }
}
