public class outer {

    static class inner{
        String name = "ayush";
        int age = 78;

        void display(){
            System.out.println("the name is "+this.name);
            System.out.println("the age is "+this.age);
        }
    }
    public static void main(String[] args) {
      outer.inner a  = new outer.inner();
      a.display();
    }
}
