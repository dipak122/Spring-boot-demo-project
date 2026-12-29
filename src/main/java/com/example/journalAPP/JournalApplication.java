package com.example.journalAPP;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.MongoTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
@EnableTransactionManagement
public class JournalApplication {

//	@Autowired
//	private ObjectMapper objectMapper;
//
//	@PostConstruct
//	public void testJackson() {
//		System.out.println(
//				objectMapper.isEnabled(
//						MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES
//				)
//		);
//	}
	public static void main(String[] args) {
		System.out.println("I am in main before Spring application");
		SpringApplication.run(JournalApplication.class, args);
		System.out.println("I am in main after Spring application");
	}

	// any function name can be give here
	@Bean
	public PlatformTransactionManager add(MongoDatabaseFactory dbFactory){
		return new MongoTransactionManager(dbFactory);
	}

	@Bean
	public RestTemplate restTemplate(){
		return new RestTemplate();
	}


}
//PlatformTransactionManager
//MongoTransactionManager
