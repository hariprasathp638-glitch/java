import java.util.Scanner;
class Age{
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        
        System.out.println("Enter your age: ");
        int age=scanner.nextInt();
        if(age>=18){
            System.out.println("you are major");
        }else{
            System.out.println("you are minor");
        }
        
    }
}