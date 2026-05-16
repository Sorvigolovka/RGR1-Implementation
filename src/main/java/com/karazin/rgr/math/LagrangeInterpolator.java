package com.karazin.rgr.math;

import com.karazin.rgr.models.Point2D;
import java.util.List;

public class LagrangeInterpolator {
    public static double interpolate(List<Point2D> points, double x) {
        double result = 0.0;
        int n = points.size();

        for (int i = 0; i < n; i++) {
            double term = points.get(i).getY();
            for (int j = 0; j < n; j++) {
                if (i != j) {
                    term *= (x - points.get(j).getX()) / (points.get(i).getX() - points.get(j).getX());
                }
            }
            result += term;
        }

        return result;
    }
}
