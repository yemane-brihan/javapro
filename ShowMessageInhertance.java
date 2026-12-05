class InhertanceTwoDimentional {
     double width;
     double height;

    void showDimentions(){
        System.out.println("the height and width" + width + " ," + height);
    }


}

class Triagle extends InhertanceTwoDimentional{
    double area(){
        return width * height/2;
    }
}

public class ShowMessageInhertance{
    public static void main(String[] args) {
        Triagle t1 = new Triagle();
        t1.width =60;
        t1.height = 70;
        t1.showDimentions();
       System.out.println("arrea of the triagle is " + t1.area());
    }
}
