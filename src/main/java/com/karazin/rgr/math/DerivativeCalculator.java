package com.karazin.rgr.math;

import com.karazin.rgr.models.Evaluatable;

public class DerivativeCalculator {
    public static double calculateCentralDifference(Evaluatable func, double x, double h) {
        return (func.evalf(x + h) - func.evalf(x - h)) / (2 * h);
    }
}
