package Lab2;

import java.util.Scanner;

public class OverloadMethod {
    public static double area(double radius){
     return  3.14*radius*radius;
    }

    public static double area(double length,double width){
        return length*width;
    }

    public static double area(int side){
        return (double) side*side;
    }

    public static void main(String[] args) {

        Scanner S=new Scanner(System.in);

        System.out.println("Enter Radius ");
        double radius=S.nextDouble();
        double circle=area(radius);
        System.out.println("Area Of Circle :"+circle);

        System.out.println("Enter Length");
        double length=S.nextDouble();
        System.out.println("Enter Width");
        double width= S.nextDouble();
        double rectangle=area(length,width);
        System.out.println("Area of Rectangle :"+rectangle);

        System.out.println("Enter Side");
        double side= S.nextDouble();;
        double square=area(side);
        System.out.println("Area Of Square :"+square);
    }
}
