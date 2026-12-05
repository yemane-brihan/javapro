public class Bubble {
    public static void main(String[] args) {
        int [] sample = {2,1,4,5,6,8,7,9,0,78,-100};
        for(int i =1;i <11;i++)
            for(int j = 10;j>=i;j--){
        if(sample[j-1] >sample[j]){
            int temp =sample[j-1];
            sample[j-1] = sample[j];
            sample[j ] = temp;
        }
       
            }
             for(int i =0;i<11;i++){
            
            System.out.println(sample[i]);
        }


    }
}
