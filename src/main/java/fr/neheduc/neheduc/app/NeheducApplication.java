package fr.neheduc.neheduc.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.domain.EntityScan;


@SpringBootApplication(scanBasePackages = "fr.neheduc.neheduc")  // important !
@EnableJpaRepositories("fr.neheduc.neheduc.NHInterfaces")
@EntityScan("fr.neheduc.neheduc.NHModele") 
public class NeheducApplication {

	public static void main(String[] args) {
		SpringApplication.run(NeheducApplication.class, args);
	}

}
