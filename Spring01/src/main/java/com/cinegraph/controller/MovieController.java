package com.cinegraph.controller;

import com.cinegraph.service.MovieService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/movies")
@CrossOrigin(origins="*")
public class MovieController {

    private final MovieService service;

    public MovieController(MovieService service) {
        this.service = service;
    }

    @GetMapping("/recommendations/{userId}")
    public List<Map<String, Object>> recommendations(@PathVariable String userId) {
        return service.recommendations(userId);
    }

    @GetMapping("/actor-path/{userId}")
    public List<Map<String, Object>> actorPath(@PathVariable String userId) {
        return service.actorPath(userId);
    }
}
