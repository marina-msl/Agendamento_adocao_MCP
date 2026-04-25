package com.example.scheduler;

import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.scheduler.service.DogAdoptionScheduler;
import com.example.scheduler.service.DogCatalogService;

@SpringBootApplication
public class SchedulerApplication {


 	@Bean
    MethodToolCallbackProvider methodToolCallbackProvider(DogAdoptionScheduler scheduler, DogCatalogService catalog) {
        return MethodToolCallbackProvider
                .builder()
                .toolObjects(scheduler, catalog)
                .build();
    }

	public static void main(String[] args) {
		SpringApplication.run(SchedulerApplication.class, args);
	}

}
