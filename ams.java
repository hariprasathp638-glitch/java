import java.util.Scanner;
class ams{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        
        System.out.print("Enter number: ");
        int n=sc.nextInt();
        int og=n;
        int sum=0;
        while(n>0){
            int r=n%10;
            sum=sum+(r*r*r);
            n=n/10;


        }

        if (sum==og){
            System.out.println(og + " is Armstrong");
        }else{
            System.out.println(og + " is not Armstrong");
        }
    }
}

