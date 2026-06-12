

class java{
    
    void getData(){
    System.out.println("this is java");
    }
}

class python extends java{
    void getData1(){

    System.out.println("this is pyhton");

    }
}
class inherit  {
    public static void main(String[] args) {
        python o=new python();

        o.getData();
        o.getData1();
    }
}