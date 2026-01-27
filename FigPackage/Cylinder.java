package FigPackage;

class Cyclinder extends Shape {
    double h, s,r; 

     Cyclinder(double r, double h, double s) {
        this.r = r;
        this.h = h;
        this.s = s;
    }

    public void calcArea() { a = (2*pi * r * r) + (2*pi * r *h ); }
    public void calcVolume() { v = (pi * r * r* h) ; } 
    
    public void dispArea() { System.out.println("Cyclinder Area: " + a); }
    public void dispVolume() { System.out.println("Cyclinder Volume: " + v); }
}