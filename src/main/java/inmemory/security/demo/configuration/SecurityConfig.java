package inmemory.security.demo.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    /*Users and passwords are stored in memory (RAM).

Once the application stops, the data is gone.

Usually, we don’t have registration endpoints, because users are hardcoded*/

    //two users stored in memory.
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        UserDetails user1 = User.withUsername("thara")
                .password(passwordEncoder.encode("password123"))
                .roles("USER")
                .build();

        UserDetails admin = User.withUsername("admin")
                .password(passwordEncoder.encode("admin123"))
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(user1, admin);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers("/user/register","/user/login").permitAll()
                                .requestMatchers("/public/**").permitAll() // anyone can access
                                .requestMatchers("/secure/**").hasAnyRole("USER","ADMIN") //both roles can access
                                .requestMatchers("/admin/**").hasRole("ADMIN") //admin can access
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form.disable())
                .httpBasic(); // For simple testing via Postman
        return http.build();
    }
    @Bean
    public PasswordEncoder passwordEncoder() {
        //encodes passwords.
        return new BCryptPasswordEncoder();
    }

}
