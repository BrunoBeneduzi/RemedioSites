package com.bruno.lembreteDeRemedios.config;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

//essa classe é a primeira a ser chamada quando tem uma requisição, depois vai para o controller e faz as verificações 

@Configuration//coloca a classe como uma classe de configuração	
@EnableWebSecurity//indica para o spring que vamos personalizar as confg de segurança 
public class SecurityConfiguration {
	
	@Autowired
	private SecurityFilter securityFilter;
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
		 return http
			        .csrf(csrf -> csrf.disable()) // Desativa CSRF
			        .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // Stateless
			        .authorizeHttpRequests(auth -> auth
			            .requestMatchers(HttpMethod.POST, "/login").permitAll()
			            .requestMatchers(HttpMethod.POST, "/login/cadastro").permitAll()
			            .requestMatchers(HttpMethod.POST, "/relatorio").authenticated()
			            .requestMatchers(HttpMethod.POST, "/email").authenticated()
			            .requestMatchers(HttpMethod.POST, "/cadastrar").authenticated()
			            .anyRequest().authenticated() // Protege qualquer outra rota
			        )
			        .addFilterBefore(securityFilter, UsernamePasswordAuthenticationFilter.class) // Adiciona o filtro JWT antes da autenticação padrão.
			        .build(); // Finaliza a configuração     
	}
	
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
		return configuration.getAuthenticationManager();//cria o objeto authenticationManager 
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();//decodifica a senha 
	}
	
}