package com.karazin.rgr.io;

import com.karazin.rgr.models.Point2D;

import java.io.*;
import java.util.*;

public class DataIO {
    public static void writeToCSV(Collection<Point2D> points, String filename) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            pw.println("x,y");
            for (Point2D p : points) {
                pw.println(p.getX() + "," + p.getY());
            }
        }
    }

    public static Set<Point2D> readFromCSV(String filename) throws IOException {
        Set<Point2D> points = new TreeSet<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line = br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                if(line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    points.add(new Point2D(Double.parseDouble(parts[0].trim()), Double.parseDouble(parts[1].trim())));
                }
            }
        }
        return points;
    }
}
