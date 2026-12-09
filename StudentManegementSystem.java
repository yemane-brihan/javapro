public class StudentManegementSystem {

    private int id;
    private double grade;
    private int year;
    private String name;
    private double fees;

    StudentManegementSystem(int id,String name,double grade,int year) {
      
  this.id = id;
  this.name = name;
  this.grade = grade;
  this.year =year;

    }
    //you can't alter id and name but you can alte grade

    public void setGrade(double grade){
        this.grade = grade;

    }

    public void updateFees(double fees){
 this.fees = fees;
    }

    public  double getFees(){
        return  fees;
    }

    public String getName(){
        return  name;

    }

    public double getGrade(){
        return  grade;
    }

    public int getYear(){
        return  year;
    }

    public int getId(){
        return id;
    }

    public static void main(String[] args) {

    }
}
