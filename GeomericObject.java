import java.util.Date;

public class GeomericObject {
    private String color;
    private boolean filled;
    private Date dateCreated;

    public GeomericObject() {

    }

    public GeomericObject(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    public String getColoer() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isFiiled() {
        return filled;
    }

    public void setFilled(boolean fiiled) {
        this.filled = fiiled;

    }

    public Date getDateCreated() {
        return dateCreated;
    }

    // public String toString(){

    // }
}

class Circle extends GeomericObject {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public Circle(double radius, String color) {

        this(radius);

    }

    public Circle(double radius, String color, boolean fiiled) {
        this(radius, color);

    }
public void setRadius(double radius){
    this.radius =radius;


}

public double getRadius() {
        return radius;
    }

    public double getPerimetir() {
        double perimetir = 2 * radius * (Math.PI);
        return perimetir;
    }

    public double getArea(){
        double area = radius * radius*Math.PI;
        return area; 
    }
   public void  printInfo(){
    System.out.println("Radius of the Circle is:"+radius);
    System.out.println("Area of the Circle is" + getArea());
    System.out.println("Perimeter of the Circle is:"+ getPerimetir());
    System.out.println("Date created:" + getDateCreated());

  }
  public static void main(String[] args) {
    Circle c =new Circle(3);
    c.printInfo();
  }

}
