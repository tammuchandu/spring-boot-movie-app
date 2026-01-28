package com.nt;

import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.controller.controller;
import com.nt.module.MovieInformation;

@SpringBootApplication
public class BootProj07BootmainyProjectInsertData2Application {

	public static void main(String[] args) {
		//get IOC container
		ConfigurableApplicationContext ctx=SpringApplication.run(BootProj07BootmainyProjectInsertData2Application.class, args);
		//get controller class obj ref
		controller con=ctx.getBean("controller",controller.class);
		//read the inputs  from user
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your movie year:");
        int year = sc.nextInt();
        sc.nextLine(); // 🔹 Clear newline left after nextInt()

        System.out.println("Enter your Movie Name:");
        String Movie_Name = sc.nextLine(); // 🔹 Read full line

        System.out.println("Enter your movie Collection:");
        int Collection = sc.nextInt();
        sc.nextLine(); // 🔹 Optional: clear after nextInt()

		//creating moviesinformation  class obj
		MovieInformation emp=new MovieInformation();
		emp.setYear(year);emp.setMovie_Name(Movie_Name);emp.setCOLLECTIONS(Collection);
		
		try {
			String resultMsg=con.processMovieINF(emp);
			System.out.println(resultMsg);
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		((ConfigurableApplicationContext)ctx).close();
	
	}

}
