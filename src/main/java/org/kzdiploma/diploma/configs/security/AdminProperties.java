package org.kzdiploma.diploma.configs.security;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "app.swagger-admin")
public class AdminProperties {

    private String username;
    private String password;
}