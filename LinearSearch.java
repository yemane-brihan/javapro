import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
        int array[] = {1,2,10,12,13,18,14};
        int target= sc.nextInt() ;
        sc.close();
        int index =1;
        boolean isFound =false;

        for(int i = 0;i<array.length;i++){
        if(target == array[i]){
            index = i;
            isFound = true;
        

        }
     
        }

        if(isFound){
            System.out.println("found at index "+ index);
        }
        else{
            System.out.println("not found");
        }

       
    }
}
