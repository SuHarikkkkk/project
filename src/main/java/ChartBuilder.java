package main.java;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import java.util.Map;

public class ChartBuilder {

    public static void showTopTeamsBarChart(Map<String, Double> teamCosts) {

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        teamCosts.forEach((team, cost) ->
                dataset.addValue(cost, "Стоимость", team)
        );

        JFreeChart barChart = ChartFactory.createBarChart(
                "ТОП-10 команд по суммарной стоимости",
                "Команда",
                "Стоимость",
                dataset,
                PlotOrientation.VERTICAL,
                false, true, false
        );

        JFrame frame = new JFrame("График");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.add(new ChartPanel(barChart));
        frame.pack();
        frame.setVisible(true);
    }
}
