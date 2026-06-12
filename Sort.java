
import java.util.Arrays;

class sort{
    public static void main(String[] args) {
        int[] n={2,8,6,45,75,0,56,3,4,5,6,7};
        bubbleSort(n);
        System.out.println(Arrays.toString(n));
        
    }
        static void bubbleSort(int[] n){

        int len=n.length;

        for (int i=0;i<len-1;i++)
            for(int j=0;j<len-i-1;j++)
                if(n[j] > n[j + 1]){
                    int temp=n[j];
                    n[j] = n[j + 1];
                    n[j + 1] = temp;
                    
                    


                }
    }
}
        
  