package models;

import java.util.ArrayList;



public class Shape {
    // container of Points (e.g. ArrayList<Point>)
    private ArrayList<Point> points = new ArrayList<>();

    // addPoint(Point) - adds to the container
    public void addPoint(Point point) {
        points.add(point);
    }

    // calculatePerimeter()
    public double calculatePerimeter() {
        double perimeter = 0;
        for (int i = 0; i < points.size(); i++) {
            Point current = points.get(i);
            // the last point connects back to the first one
            Point next = points.get((i + 1) % points.size());
            perimeter += current.distance(next);
        }
        return perimeter;
    }

    // getAverageSide()
    public double getAverageSide() {
        if (points.isEmpty()) {
            return 0;
        }
        return calculatePerimeter() / points.size();
    }

    // getLongestSide()
    public double getLongest() {
        double longest = 0;
        for (int i = 0; i < points.size(); i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % points.size());
            double side = current.distance(next);
            if (side > longest) {
                longest = side;
            }
        }
        return longest;
    }
}
