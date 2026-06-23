package com.SpringBoot.LearningRESTAPIs.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Marks this class as a configuration class.

@Configuration
public class MapperConfig {

    // This allows to inject ModelMapper anywhere using @Autowired or constructor injection.

    @Bean
    public ModelMapper modelMapper(){
        //convert Entity objects to DTOs and DTOs to Entity objects automatically.
        return new ModelMapper();
    }
}
