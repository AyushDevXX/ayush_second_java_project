class parentclass{
    String name;
    int age;

    parentclass(String x, int y){
        this.name = x;
        this.age = y;
    }
    public void print_info(){
        System.out.println("the name is "+ this.name+ " and the age is " + this.age);
    }

    public void both(){
        System.out.println(this.name);
        System.out.println(this.age);
    }
}
public class lala {
    public static void main(String[] args) {
     parentclass p = new parentclass("ayush",78);
     p.print_info();
     p.name = "nitin";
     p.print_info();   
   }
}
