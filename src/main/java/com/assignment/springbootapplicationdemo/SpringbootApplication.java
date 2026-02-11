package com.assignment.springbootapplicationdemo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringbootApplication {

	@Value("${company.name}")
	private String companyName;

	@Value("${company.location}")
	private String companyLocation;

	@Value("${company.employee.count}")
	private int employeeCount;
	public static void main(String[] args) {

		ApplicationContext context =
				SpringApplication.run(SpringbootApplication.class, args);

		SpringbootApplication app =
				context.getBean(SpringbootApplication.class);

		System.out.println("------ Custom Properties ------");
		System.out.println("Company Name: " + app.companyName);
		System.out.println("Company Location: " + app.companyLocation);
		System.out.println("Employee Count: " + app.employeeCount);
	}

}