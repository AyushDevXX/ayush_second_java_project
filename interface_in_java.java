interface printable{

    public void func();

    public void fx();

}

class child implements printable{

    public void func(){
        System.out.println("this function prints hello");
    }

    public void fx(){
        System.out.println("this is the function fx");
    }
}

public class interface_in_java {
    public static void main(String[] args) {
        printable p = new child();
        p.func();
        p.fx();
}
}
