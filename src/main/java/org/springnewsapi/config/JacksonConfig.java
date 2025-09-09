package org.springnewsapi.config;

import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

public class JacksonConfig {
    @Configuration
    public class JacksonConf{
        @Bean
        public JavaTimeModule javaTimeModule() {
            return new JavaTimeModule();
        }
    }
}
