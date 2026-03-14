interface area{

    void setDimension(int x , int y);
}

interface shape{

    void calcArea();
}

class rectangle implements area,shape{
    
    int l;
    int b;

    public void setDimension(int x , int y){
        l = x;
        b = y;
    }

    public void calcArea(){
        System.out.println("the area is "+ l*b);
    }
}

public class multiple_inheritance_using_interfaces {
    public static void main(String[] args) {
        rectangle r = new rectangle();
        r.setDimension(4,5);
        r.calcArea();
    }
}

