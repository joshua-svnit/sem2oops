package FigPackage;

public class Demo {
    public static void main(String[] args) {
        Cone cone = new Cone(9, 18, 12);
        Sphere sphere = new Sphere(16);
        Cyclinder cylinder = new Cyclinder(20, 10);
        Shape[] myShapes = {cone, sphere, cylinder};

        for (Shape s : myShapes) {
            s.calcArea();
            s.calcVolume();
            s.dispArea();
            s.dispVolume();
            
        }
    }
}