interface shape_areas{

    void rect_area();

    void circle_area();

    void square_area();
}

interface values_set{

    void set_rect_values(int x, int y);

    void set_circle_values(int x);

    void set_square_values(int x);
}

class calculate implements shape_areas,values_set{

    int a,b,radius;

    public void set_rect_values(int x ,int y){
        a = x;
        b = y;
    }

    public void set_square_values(int x){
        a = x;
    }

    public void set_circle_values(int x){
        radius = x;
    }

    public void circle_area(){
        System.out.println("the area of the rectangle is "+ Math.PI*radius*radius);
    }

    public void rect_area(){
        System.out.println("the area of the rectangle is "+a*b);
    }

    public void square_area(){
        System.out.println("the area of the square is "+ a*a);
    }

}



public class multiple_inheritance_part_2 {
    public static void main(String[] args) {
        calculate c = new calculate();
        c.set_rect_values(78, 90);
        c.rect_area();
        c.set_circle_values(2);
        c.circle_area();
        c.set_square_values(2);
        c.square_area();
    }
}
