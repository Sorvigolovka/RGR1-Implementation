package com.karazin.rgr.math;

import com.karazin.rgr.models.Evaluatable;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class ExpressionFunction implements Evaluatable {
    private Expression expr;

    public ExpressionFunction(String formula) {
        this.expr = new ExpressionBuilder(formula).variables("x").build();
    }

    @Override
    public double evalf(double x) {
        return expr.setVariable("x", x).evaluate();
    }
}
