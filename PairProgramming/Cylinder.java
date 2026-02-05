package PairProgramming;

public class Cylinder {

    //instance variables
    private Circle area;
    private double height;

    //constructor
    public Cylinder(Circle area, double height){
        this.area = area;
        this.height = height;
    }

    public double CylinderVolume(){
        return area.CircleArea() * height;
    }

    public String CylinderString(){
        return "The volume of a cylinder with a height of " + height + " and a base of " + area.CircleArea() + " is " + CylinderVolume();
    }

    static void main() {
        Circle cir = new Circle(5);
        Cylinder cyl = new Cylinder(cir, 5);
        System.out.println(cyl.CylinderString());
    }

}
