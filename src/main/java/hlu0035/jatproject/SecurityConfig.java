package hlu0035.jatproject;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		
		return http.authorizeHttpRequests(request -> request
				.requestMatchers("/").permitAll()
				.requestMatchers("/index.html").permitAll()
				.requestMatchers("/home").authenticated()
				
				.requestMatchers("/favourites").hasRole("MEMBER")
				.requestMatchers("/edit").hasRole("CASTER")
				
				.anyRequest().authenticated())
			//.httpBasic(Customizer.withDefaults()) // popup defaultneho prihlasovacieho dialogoveho okna
			.formLogin(form -> form
					.loginPage("/login") //file login.html pre vlastnu login streanku
					.defaultSuccessUrl("/home", true) //redirectne po uspesnom prihlaseni na home.html
					.permitAll())
			.logout(logout -> logout
					//.logoutSuccessUrl("/login?logout"))
					.logoutSuccessUrl("/"))
			.build();
	}
	
	//in memory user s danymi prihl. udajmi...for testing
	@Bean
	public InMemoryUserDetailsManager userDetailsService(PasswordEncoder passwordEncoder) {
		UserDetails caster = User.withUsername("caster")
				.password(passwordEncoder.encode("caster"))
				.roles("CASTER")
				.build();
		
		UserDetails member = User.withUsername("member")
				.password(passwordEncoder.encode("member"))
				.roles("MEMBER")
				.build();
		
		return new InMemoryUserDetailsManager(caster, member);
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		PasswordEncoder encoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();
		return encoder;
	}
}
