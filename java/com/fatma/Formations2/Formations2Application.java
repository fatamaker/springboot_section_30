package com.fatma.Formations2;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.fatma.Formations2.entities.Formation;
import com.fatma.Formations2.entities.Role;
import com.fatma.Formations2.entities.Theme;
import com.fatma.Formations2.entities.User;
import com.fatma.Formations2.service.UserService;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.fatma.Formations2.repos")
public class Formations2Application implements CommandLineRunner {
	/*
	 * @Autowired UserService userService ;
	 */	
	@Autowired
	private RepositoryRestConfiguration repositoryRestConfiguration;

	public static void main(String[] args) {
		SpringApplication.run(Formations2Application.class, args);
	}
	
	
	/*
	 * @PostConstruct void init_users() { userService.addRole(new
	 * Role(null,"ADMIN")); userService.addRole(new Role(null,"AGENT"));
	 * userService.addRole(new Role(null,"USER")); userService.saveUser(new
	 * User(null,"admin","123",true,null)); userService.saveUser(new
	 * User(null,"nadhem","123",true,null)); userService.saveUser(new
	 * User(null,"user1","123",true,null)); userService.addRoleToUser("admin",
	 * "ADMIN"); userService.addRoleToUser("nadhem", "USER");
	 * userService.addRoleToUser("nadhem", "AGENT");
	 * userService.addRoleToUser("user1", "USER"); }
	 * 
	 * @Bean BCryptPasswordEncoder getBCE() { return new BCryptPasswordEncoder(); }
	 */
	
	@Override
	public void run(String... args) throws Exception {
	repositoryRestConfiguration.exposeIdsFor(Formation.class,Theme.class);
	}
	
	
	
	


}


