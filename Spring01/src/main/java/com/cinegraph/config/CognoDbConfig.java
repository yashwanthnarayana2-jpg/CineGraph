package com.cinegraph.config;

import org.neo4j.driver.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CognoDbConfig {
    @Bean
    Driver driver(@Value("${cognodb.uri}") String uri,
                  @Value("${cognodb.username}") String user,
                  @Value("${cognodb.password}") String password) {
        return GraphDatabase.driver(uri, AuthTokens.basic(user, password));
    }
}
