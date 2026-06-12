import java.util.Scanner;
class leap{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter year: ");
        int y=sc.nextInt();
        if((y%4==0 && y % 100 != 0) || (y % 400==0)){

            System.out.print( y  +" is leap year");
        }
        else{ 

            System.out.print( y  +" is not leap year");
        }

            
        }
}