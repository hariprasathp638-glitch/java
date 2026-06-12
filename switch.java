import java.util.Scanner;
class Switch{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter month no(1-12): ");
        int n=sc.nextInt();

        switch (n) {
            
                case 1:System.out.println("jan"); break;

                case 2: System.out.println("feb"); break;
                
                case 3:System.out.println("march");break;
                
                case 4:System.out.println("aprl"); break;
                
                case 5:System.out.println("may");break;
                
                case 6:System.out.println("june");break;
                
                case 7:System.out.println("july");break;

                case 8: System.out.println("feb"); break;

                case 9: System.out.println("feb"); break;

                case 10: System.out.println("feb"); break;

                case 11: System.out.println("feb"); break;

                case 12: System.out.println("feb"); break;
           

            default:
                 System.out.println("Invalide num"); break;
        }


    }
}