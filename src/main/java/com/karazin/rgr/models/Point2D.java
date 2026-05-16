package com.karazin.rgr.models;

public class Point2D implements Comparable<Point2D> {
    private double x;
    private double y;

    public Point2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() { return x; }
    public double getY() { return y; }

    @Override
    public int compareTo(Point2D other) {
        return Double.compare(this.x, other.x);
    }
    
    @Override
    public String toString() {
        return String.format("(%.3f; %.3f)", x, y);
    }
}
