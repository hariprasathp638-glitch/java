import java.util.Scanner;
class While{
    public static void main(String[] arg){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter you digits: ");
        int n=sc.nextInt();

        while(n>=10){
        int sum=0;
        }
        while (n >0){
            sum+=n%10;
            n=n/10;
        }
        System.out.println("the sum of digits: ");
            
        }
}