package PairProgramming;

public class Circle {
    // instance variables
    private double radius;

    public Circle(double radius){
        this.radius = radius;

    }


    //find area
    public double CircleArea() {
        return Math.PI*Math.pow(radius,2);
    }

    public String AreaCirlceString(){
        return "The area of a cirlce with a radius of " + radius + " is " + CircleArea();
    }

    static void main() {
        Circle cir = new Circle(5);
        System.out.println(cir);
        System.out.println(cir.AreaCirlceString());
    }




}
