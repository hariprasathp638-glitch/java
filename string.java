import java.util.Scanner;
class string{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("First name: ");
        String name=sc.nextLine();
        System.out.println("Second name: ");
        String sname=sc.nextLine();

        name.concat(sname);

        

        System.out.println(" "+name+sname);
    }
}