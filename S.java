public class S {
 
    public static void main(String[] args) {
        String a = "Java";
        String b  = "Java";
        System.out.println(a==b);
        System.out.println(a.equals(b));

        String c= new String("Java");
        String d = new String("Java");

        System.out.println(c==d);
        System.out.println(c.equals(d));
        System.out.println(a==c);
        System.out.println(a.equals(c));

        String name = "yemane";
       name = name.toUpperCase();
        System.out.println(name);
    }
}
