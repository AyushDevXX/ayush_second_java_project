public class foreachLoopInJava {
    public static void main(String[] args){

        // this is the example of foreach loop in java.
        int[] arr = {1,2,3,4,5};
        int sum = 0;
        for(int i:arr){
            System.out.println(i);
            sum = sum+i;
        }
        System.out.println("the sum of array elements is "+ sum);
    }
}
