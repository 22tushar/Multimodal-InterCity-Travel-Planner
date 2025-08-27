package com.travel.model;

public class Route {
    private String source;
    private String destination;
    private String mode;
    private double time;
    private double cost;

    public Route(String source, String destination, String mode, double time, double cost) {
        this.source = source;
        this.destination = destination;
        this.mode = mode;
        this.time = time;
        this.cost = cost;
    }

    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public String getMode() { return mode; }
    public double getTime() { return time; }
    public double getCost() { return cost; }
}
