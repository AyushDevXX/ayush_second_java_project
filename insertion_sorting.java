public class insertion_sorting {

    // NOTE : jo bhi key hogi usse pehle ka poora array sorted hoga.

    public static int[] insertion_sort(int arr[]){
        for(int i = 1; i < arr.length; i++){
            int key = arr[i];
            int j = i - 1;
            while(j >= 0 && key < arr[j]){
                arr[j+1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
        return arr;
    }
    public static void main(String[] args) {
        int[] arr = {1,3,6,2,4,5};
        System.out.print("the array before sorting is : ");
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();

        // applying insertion_sort
        insertion_sort(arr);
        
        System.out.print(("the array after sorting is : "));
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }    
}
