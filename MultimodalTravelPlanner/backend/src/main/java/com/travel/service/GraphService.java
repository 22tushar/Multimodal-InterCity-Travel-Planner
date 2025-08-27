package com.travel.service;

import com.travel.model.Route;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class GraphService {
    private Map<String, List<Route>> routes = new HashMap<>();

    public void addRoute(Route route) {
        routes.computeIfAbsent(route.getSource(), k -> new ArrayList<>()).add(route);
    }

    public List<Route> findPath(String start, String end, String type) {
        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingDouble(n -> n.weight));
        pq.add(new Node(start, 0, new ArrayList<>()));
        Set<String> visited = new HashSet<>();

        while (!pq.isEmpty()) {
            Node node = pq.poll();
            if (visited.contains(node.city)) continue;
            visited.add(node.city);

            if (node.city.equals(end)) {
                return node.path;
            }

            for (Route r : routes.getOrDefault(node.city, new ArrayList<>())) {
                if (!visited.contains(r.getDestination())) {
                    double w = type.equals("cost") ? r.getCost() : r.getTime();
                    List<Route> newPath = new ArrayList<>(node.path);
                    newPath.add(r);
                    pq.add(new Node(r.getDestination(), node.weight + w, newPath));
                }
            }
        }
        return new ArrayList<>();
    }

    static class Node {
        String city;
        double weight;
        List<Route> path;

        Node(String city, double weight, List<Route> path) {
            this.city = city;
            this.weight = weight;
            this.path = path;
        }
    }
}
