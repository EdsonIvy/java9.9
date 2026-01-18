public class RegularPolygon {
    private int n;       // number of sides
    private double side; // length of each side
    private double x;    // value of x coordinate
    private double y;    // value of y coordinate

    // No-arg constructor with the default values from the textbook
    public RegularPolygon() {
        n = 3; 
        side = 1;
        x = 0;
        y = 0;
    }

    // Constructor with the required number of sides and side length
    public RegularPolygon(int n, double side) {
        this.n = n;
        this.side = side;
        x = 0;
        y = 0;
    }

    // Constructor with the required number of the sides, side length, and coordinates
    public RegularPolygon(int n, double side, double x, double y) {
        this.n = n;
        this.side = side;
        this.x = x;
        this.y = y;
    }

    // Accessors and methods (all information comes bia the textbook requirements)
    public int getN() { return n; }
    public void setN(int n) { this.n = n; }

    public double getSide() { return side; }
    public void setSide(double side) { this.side = side; }

    public double getX() { return x; }
    public void setX(double x) { this.x = x; }

    public double getY() { return y; }
    public void setY(double y) { this.y = y; }

    // Method to return perimeter
    public double getPerimeter() {
        return n * side;
    }

    // Method to return area
    public double getArea() {
        return (n * side * side) / (4 * Math.tan(Math.PI / n));
    }

    // output of the code
    public static void main(String[] args) {
        // Create the three objects from the RegularPolygon
        RegularPolygon polygon1 = new RegularPolygon();
        RegularPolygon polygon2 = new RegularPolygon(6, 4);
        RegularPolygon polygon3 = new RegularPolygon(10, 4, 5.6, 7.8);

        // Display the perimeter and the area for each polygon using println
        System.out.println("Polygon 1: Perimeter = " + polygon1.getPerimeter() + ", Area = " + polygon1.getArea());
        System.out.println("Polygon 2: Perimeter = " + polygon2.getPerimeter() + ", Area = " + polygon2.getArea());
        System.out.println("Polygon 3: Perimeter = " + polygon3.getPerimeter() + ", Area = " + polygon3.getArea());
    }
}
