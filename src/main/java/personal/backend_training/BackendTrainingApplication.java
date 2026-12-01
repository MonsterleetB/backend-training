package personal.backend_training;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class BackendTrainingApplication {

	static void main(String[] args) {
		SpringApplication.run(BackendTrainingApplication.class, args);
	}

	@GetMapping("/test")
	public String test() {
		return "Hello world !";
	}

}
