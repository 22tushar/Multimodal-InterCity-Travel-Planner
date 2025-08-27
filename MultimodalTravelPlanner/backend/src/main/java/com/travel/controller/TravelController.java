package com.travel.controller;

import com.travel.model.Route;
import com.travel.service.GraphService;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class TravelController {

    private final GraphService graphService;

    public TravelController(GraphService graphService) {
        this.graphService = graphService;

        // Seed with example data, can later connect to DB
        graphService.addRoute(new Route("Neemuch", "Indore", "Cab", 4, 1500));
        graphService.addRoute(new Route("Neemuch", "Udaipur", "Cab", 3, 1200));
        graphService.addRoute(new Route("Indore", "Mumbai", "Flight", 1, 3000));
        graphService.addRoute(new Route("Udaipur", "Mumbai", "Flight", 1.5, 2500));
        graphService.addRoute(new Route("Neemuch", "Mumbai", "Train", 12, 800));
    }

    @GetMapping("/path")
    public List<Map<String, Object>> getPath(@RequestParam String from,
                                             @RequestParam String to,
                                             @RequestParam String type) {
        List<Route> steps = graphService.findPath(from, to, type);
        List<Map<String, Object>> result = new ArrayList<>();
        for (Route r : steps) {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("source", r.getSource());
            m.put("destination", r.getDestination());
            m.put("mode", r.getMode());
            m.put("time", r.getTime());
            m.put("cost", r.getCost());
            result.add(m);
        }
        return result;
    }
}
