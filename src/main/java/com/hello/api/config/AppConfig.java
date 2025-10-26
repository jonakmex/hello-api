package com.hello.api.config;

import com.hello.api.handler.HelloHandler;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(AppProperties.class)
public class AppConfig {

    @Bean
    public HelloHandler helloHandler(AppProperties props) {
        return new HelloHandler(props.getHost());
    }
}
