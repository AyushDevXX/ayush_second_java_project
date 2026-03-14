abstract class animal {
    String name;
    String city;

    abstract void info();
    abstract void func();
}

class species extends animal {
    public void info() {
        System.out.println("the name is " + this.name);
        System.out.println("the city is " + this.city);
    }

    public void func(){
        System.out.println("this is the functionn of the abstract class");
    }
}

public class abstractclassinjava {
    public static void main(String[] args) {
        // species s1 = new species();
        // s1.name = "tommy";
        // s1.city = "lohaghat";
        // s1.info();
        // s1.func();

        // method to create an object of the abstract class.
        animal a = new species();   
        a.info();
        a.func();

    }
}