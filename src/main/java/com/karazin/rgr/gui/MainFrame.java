package com.karazin.rgr.gui;

import javax.swing.*;
import java.awt.*;
import java.util.*;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import com.karazin.rgr.models.Point2D;
import com.karazin.rgr.math.*;
import com.karazin.rgr.io.DataIO;

public class MainFrame extends JFrame {
    private XYSeries seriesOriginal;
    private XYSeries seriesDerivative;
    private XYSeries seriesInterpolation;
    private Set<Point2D> currentPoints;

    public MainFrame() {
        setTitle("РГР 1 - Крос-платформне програмування (Норiв Iлля КБ-22)");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        currentPoints = new TreeSet<>();

        seriesOriginal = new XYSeries("Original Function");
        seriesDerivative = new XYSeries("Derivative (Central Diff)");
        seriesInterpolation = new XYSeries("Lagrange Interpolation");
        
        XYSeriesCollection dataset = new XYSeriesCollection();
        dataset.addSeries(seriesOriginal);
        dataset.addSeries(seriesDerivative);
        dataset.addSeries(seriesInterpolation);

        JFreeChart chart = ChartFactory.createXYLineChart(
                "Math Function Analysis", "X", "Y", 
                dataset, PlotOrientation.VERTICAL, true, true, false
        );
        ChartPanel chartPanel = new ChartPanel(chart);
        add(chartPanel, BorderLayout.CENTER);

        JPanel controlPanel = new JPanel(new FlowLayout());
        JTextField functionField = new JTextField("sin(x)*x", 15);
        JButton btnGenerate = new JButton("Generate & Plot");
        JButton btnExport = new JButton("Export CSV");
        JButton btnImport = new JButton("Import CSV");
        
        controlPanel.add(new JLabel("Formula f(x):"));
        controlPanel.add(functionField);
        controlPanel.add(btnGenerate);
        controlPanel.add(btnExport);
        controlPanel.add(btnImport);
        add(controlPanel, BorderLayout.SOUTH);

        btnGenerate.addActionListener(e -> {
            String formula = functionField.getText();
            try {
                ExpressionFunction func = new ExpressionFunction(formula);
                clearPlot();

                for (double x = -10; x <= 10; x += 0.5) {
                    double y = func.evalf(x);
                    currentPoints.add(new Point2D(x, y));
                    seriesOriginal.add(x, y);

                    double dy = DerivativeCalculator.calculateCentralDifference(func, x, 0.001);
                    seriesDerivative.add(x, dy);
                }

                java.util.List<Point2D> pointList = new java.util.ArrayList<>(currentPoints);
                for (double x = -10; x <= 10; x += 0.1) {
                    double interpY = LagrangeInterpolator.interpolate(pointList, x);
                    seriesInterpolation.add(x, interpY);
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error in formula syntax: " + ex.getMessage());
            }
        });

        btnExport.addActionListener(e -> {
            if (currentPoints.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No points to export.");
                return;
            }
            try {
                DataIO.writeToCSV(currentPoints, "data.csv");
                JOptionPane.showMessageDialog(this, "Saved successfully to data.csv");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Export error: " + ex.getMessage());
            }
        });

        btnImport.addActionListener(e -> {
            try {
                Set<Point2D> pts = DataIO.readFromCSV("data.csv");
                clearPlot();
                currentPoints.addAll(pts);

                for(Point2D p : pts) {
                    seriesOriginal.add(p.getX(), p.getY());
                }
                
                java.util.List<Point2D> pointList = new java.util.ArrayList<>(pts);
                if(pointList.size() > 1) {
                    double minX = pointList.get(0).getX();
                    double maxX = pointList.get(pointList.size()-1).getX();
                    for (double x = minX; x <= maxX; x += 0.1) {
                        double interpY = LagrangeInterpolator.interpolate(pointList, x);
                        seriesInterpolation.add(x, interpY);
                    }
                }
                JOptionPane.showMessageDialog(this, "Loaded " + pts.size() + " points from data.csv");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Import error: " + ex.getMessage());
            }
        });
    }

    private void clearPlot() {
        seriesOriginal.clear();
        seriesDerivative.clear();
        seriesInterpolation.clear();
        currentPoints.clear();
    }
}
