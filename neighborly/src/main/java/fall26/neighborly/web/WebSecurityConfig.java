package fall26.neighborly.web;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class WebSecurityConfig  {

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

	@Bean
    public SecurityFilterChain configure(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(authorize -> authorize
                    .requestMatchers("/edit/**").hasAuthority("ADMIN")
                    .requestMatchers("/delete/**").hasAuthority("ADMIN")
                    .requestMatchers(HttpMethod.GET, "/api/**").hasAuthority("ADMIN")
                    .requestMatchers(HttpMethod.POST, "/api/**").hasAuthority("ADMIN")
                    .requestMatchers(HttpMethod.DELETE, "/api/**").hasAuthority("ADMIN")
                    .anyRequest().authenticated()
            )
            .httpBasic(Customizer.withDefaults())
            .csrf(csrf -> csrf.ignoringRequestMatchers("/api/**"))

            .formLogin(formlogin -> formlogin
                .loginPage("/home")
                .loginProcessingUrl("/login")
                .defaultSuccessUrl("/postlist", true)
                .permitAll()
            )
            .logout(logout -> logout
                .permitAll()
            );
        	return http.build();
            
    }


}