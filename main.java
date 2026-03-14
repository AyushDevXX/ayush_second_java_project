class student{

    private String name;
    public int age;

    void change_name(String data1){
        this.name = data1;
    }

    void display(){
        System.out.println("the name is "+ this.name+ " and th age is "+ this.age);
    }
}

public class main {
    public static void main(String[] args) {
     student s1 = new student();
     s1.age = 90;
     System.out.println(s1.age);

     s1.change_name("ayush");
     s1.display();

    }
}
