class shape{
    int length;
    int breath;

    public void area(){
        System.out.println("the sum of length and breath is "+(this.length+this.breath));
    }
}

class rectangle extends shape{

    // overriding the area() method of shape class according to the rectangle class (this is a run time polymorphism)
    public void area(){
        System.out.println(this.length*this.breath);
    }
}

public class method_overriding {
    public static void main(String[] args) {
        shape s = new shape();
        s.length = 700;
        s.breath = 800;
        s.area();

        rectangle r = new rectangle();
        r.length = 8;
        r.breath = 7;
        r.area();
    }
}
