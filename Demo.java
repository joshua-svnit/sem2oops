import java.util.Scanner;


abstract class Figure {
    double pi = 3.1420; 
    double a, v; 

    public abstract void calcArea();
    public abstract void calcVol();
    public abstract void dispArea();
    public abstract void dispVol();
}


class Cone extends Figure {
    double r, s; 

    Cone(double r, double s) {
        this.r = r;
        this.s = s;
    }

    public void calcArea() {
        
        a = pi * r * (r + s);
    }

    public void calcVol() {
        
        double h = Math.sqrt(Math.pow(s, 2) - Math.pow(r, 2));
        v = (1.0 / 3.0) * pi * r * r * h;
    }

    public void dispArea() { System.out.println("Cone Surface Area: " + a); }
    public void dispVol() { System.out.println("Cone Volume: " + v); }
}


class Sphere extends Figure {
    double R;

    Sphere(double R) {
        this.R = R;
    }

    public void calcArea() {
        a = 4 * pi * R * R;
    }

    public void calcVol() {
        v = (4.0 / 3.0) * pi * Math.pow(R, 3);
    }

    public void dispArea() { System.out.println("Sphere Surface Area: " + a); }
    public void dispVol() { System.out.println("Sphere Volume: " + v); }
}


class Cylinder extends Figure {
    double r, h;

    Cylinder(double r, double h) {
        this.r = r;
        this.h = h;
    }

    public void calcArea() {
        a = 2 * pi * r * (r + h);
    }

    public void calcVol() {
        v = pi * r * r * h;
    }

    public void dispArea() { System.out.println("Cylinder Surface Area: " + a); }
    public void dispVol() { System.out.println("Cylinder Volume: " + v); }
}


public class Demo {
    public static void main(String[] args) {

        Demo{
            System.out.println("");
        }

        Scanner sc =new Scanner(System.in);

        
        System.out.println("enter the r");
        double r =sc.nextDouble();
        System.out.println("enter the s");
        double s =sc.nextDouble();
        Figure myCone = new Cone(r,s);

        
        System.out.println("enter the r");
        double r2 =sc.nextDouble();
        Figure mySphere = new Sphere(7);

       
        System.out.println("enter the r");
        double r3 =sc.nextDouble();
        System.out.println("enter the h");
        double h =sc.nextDouble();
        Figure myCylinder = new Cylinder(4, 10);

     
        myCone.calcArea();
        myCone.calcVol();
        myCone.dispArea();
        myCone.dispVol();

        System.out.println("---");

        mySphere.calcArea();
        mySphere.calcVol();
        mySphere.dispArea();
        mySphere.dispVol();

        System.out.println("---");

        myCylinder.calcArea();
        myCylinder.calcVol();
        myCylinder.dispArea();
        myCylinder.dispVol();
    }
}