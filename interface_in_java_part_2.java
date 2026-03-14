interface first{

    void sound();

    default void info(){
        System.out.println("this is the default method.. my brother");
    };
}


class secondclass implements first{
    public void sound(){
        System.out.println("this methods makes sound");
    }
}


public class interface_in_java_part_2 {
    public static void main(String[] args) {
        secondclass s = new secondclass();
        s.info();
        s.sound();
    }    
}
