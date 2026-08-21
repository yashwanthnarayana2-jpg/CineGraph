package com.cinegraph.service;

import org.neo4j.driver.Driver;
import org.neo4j.driver.Session;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class MovieService {

    private final Driver driver;

    public MovieService(Driver driver) {
        this.driver = driver;
    }

    // Recommendations based on common genres
    public List<Map<String, Object>> recommendations(String userId) {
        String query = """
                MATCH (u:User {id: $userId})-[:RATED]->(m:Movie)
                      -[:HAS_GENRE]->(g:Genre)<-[:HAS_GENRE]-(rec:Movie)
                WHERE rec.id <> m.id
                RETURN DISTINCT rec.id AS id, rec.title AS title
                ORDER BY rec.title
                """;

        try (Session session = driver.session()) {
            return session.executeRead(tx ->
                    tx.run(query, Map.of("userId", userId))
                            .list(record -> record.asMap())
            );
        }
    }

    // Recommendations based on actors
    public List<Map<String, Object>> actorPath(String userId) {
        String query = """
                MATCH (u:User {id: $userId})-[:RATED]->(m:Movie)
                      <-[:ACTED_IN]-(a:Actor)-[:ACTED_IN]->(rec:Movie)
                WHERE rec.id <> m.id
                RETURN DISTINCT rec.id AS id, rec.title AS title, a.name AS actor
                ORDER BY rec.title
                """;

        try (Session session = driver.session()) {
            return session.executeRead(tx ->
                    tx.run(query, Map.of("userId", userId))
                            .list(record -> record.asMap())
            );
        }
    }
}
