import java.util.Scanner;
class concatt{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String first=new String("012");
        String sec=new String("12");

        String name=first.concat(sec);

        System.out.println("Name: "+name);
    }
}