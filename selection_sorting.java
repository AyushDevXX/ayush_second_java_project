public class selection_sorting {

    // NOTE: sabse chote element ki index dhoondho fir use sdwap kar do.
    
    public static void selection_sort(int arr[]){
        for(int i = 0; i < arr.length; i++){
            int elem = arr[i];
            int pos = i;
            for(int j = pos; j < arr.length; j++){
                if(elem>arr[j]){
                    pos = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[pos];
            arr[pos] = temp; 
        }
    }
    public static void main(String [] args){
        int arr[] = {5,4,3,2,1,100,101,102,99,56,44,43,23};
        selection_sort(arr);

        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i]+ " ");
        }
    }
}
