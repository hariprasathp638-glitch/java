interface A {
    void show();
}

interface B {
    void display();
}

class Test implements A, B {
 public void show(){
    System.out.println("showing");

 }
 public void display(){
    System.out.println("displaying");
 }
}
class Interface{
    public static void main(String[] args) {
        Test o=new Test();
        o.display();
        o.show();
        
    }
}


