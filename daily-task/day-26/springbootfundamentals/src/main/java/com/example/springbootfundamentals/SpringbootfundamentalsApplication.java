package com.example.springbootfundamentals;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class SpringbootfundamentalsApplication
{

	public static void main(String[] args)
	{

		SpringApplication.run(
				SpringbootfundamentalsApplication.class, args
		);
	}
}