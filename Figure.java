import java.util.Scanner;

 
class Figure {
    double r ;
    double p ;
    double s;

    Figure(double p,double r,double s){
        this.p=p;
        this.r=r;
        this.s=s;
    }

    public void dispArea(double p, double r,double s){
        double a=((p*r*s)+(p*r*s));
        System.out.println("the area is" + a);

    }
    public void dispVolume(double p, double r,double s){
        double v=(p*r*s)/3;

        System.out.println("the volume is " + v);
    }
}

class FigureTest{
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.err.println("enter the p");
        double p =sc.nextDouble();
        System.err.println("enter the r");
        double r =sc.nextDouble();
        System.err.println("enter the s");
        double s =sc.nextDouble();
        Figure F1 = new Figure(p,r,s);
        F1.dispArea(p,r,s);
        F1.dispVolume(p,r,s);


    }
}
