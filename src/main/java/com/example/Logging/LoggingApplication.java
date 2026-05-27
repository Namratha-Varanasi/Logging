package com.example.Logging;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LoggingApplication {


	private static Log4JExample log4JExample;

	public LoggingApplication(Log4JExample log4JExample)
	{
		this.log4JExample =log4JExample;
	}

	public static void main(String[] args) {


		SpringApplication.run(LoggingApplication.class, args);
		log4JExample.process();

	}

}
