class rectangle{

    private int length;
    private int breath;
    // public int length;
    // public int breath;

    // rectangle(int length, int breath){
    //     this.length = length;
    //     this.breath = breath;
    // }

    public void set_value(int data1, int data2){
        this.length = data1;
        this.breath = data2;
    }
    public void get_value(){
        System.out.println(this.length);
        System.out.println(this.breath);
    }
}
public class getters_and_setters {
    public static void main(String[] args) {
        rectangle r1 = new rectangle();
        r1.set_value(4,5);
        r1.get_value();
        // System.out.println(r1.length);
        // System.out.println(r1.breath);
    }
}
