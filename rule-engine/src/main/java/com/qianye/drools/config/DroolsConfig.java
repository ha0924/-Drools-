package com.qianye.drools.config;

import org.kie.api.KieServices;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DroolsConfig {
    @Bean
    public KieServices getKieServices() {
        return KieServices.Factory.get();
    }
}
