package postman.postman_crud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan("postman.postman_crud.entity")
@EnableJpaRepositories("postman.postman_crud.repository")
public class PostmanCrudApplicationTests {
	public static void main(String[] args) {
		SpringApplication.run(PostmanCrudApplication.class, args);
	}
}