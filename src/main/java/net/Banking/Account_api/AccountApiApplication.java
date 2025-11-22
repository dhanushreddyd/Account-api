package net.Banking.Account_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AccountApiApplication {

	public void added(){
		System.out.println("Added new Method");
	}

	public static void main(String[] args) {
		SpringApplication.run(AccountApiApplication.class, args);
	}

}
