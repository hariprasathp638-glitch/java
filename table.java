import java.util.Scanner;
class table{
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    

    System.out.print("Enter table number: ");
    int n=sc.nextInt();


    System.out.print("Enter your range:");
    int r=sc.nextInt();
    for(int i=1;i<=r;i++){
        System.out.println(i + " x " + n + " = " + (n * i)+" ");
    }
}
}