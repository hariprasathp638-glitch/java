import java.util.Scanner;

class pal{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter a Stirng: ");
        String a=sc.nextLine();

        String r=new StringBuffer(a).reverse().toString();
        if(a.equalsIgnoreCase(r)){
            System.out.println( a+ " :is a Palindrom");
        }else{
            System.out.println(a+ " :is not Palindrom");
        }
        
       

    }
}