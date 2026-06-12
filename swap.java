import java.util.Scanner;
class swap{
    public static void main(String[] arg){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a: ");
        int a=sc.nextInt();
        System.out.print("Enter b: ");
        int b=sc.nextInt();
        System.out.println("----Before sawpping----");
        System.out.println("a = " + a + " : " + " b = " + b);

        int temp=a;
        a=b;
        b=temp;
        System.out.println("---After swapp---");
        System.out.println("a = " + a + " : " + " b = " + b);

    }
}