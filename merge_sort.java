public class merge_sort {

    public static void conquer(int arr[], int low, int mid, int high) {
        int merged[] = new int[high - low + 1]; // Corrected size
        int x = 0;
        int idx1 = low;
        int idx2 = mid + 1;

        while (idx1 <= mid && idx2 <= high) {
            if (arr[idx1] <= arr[idx2]) {
                merged[x] = arr[idx1];
                x = x + 1;
                idx1 = idx1 + 1;
            } else {
                merged[x] = arr[idx2];
                x = x + 1;
                idx2 = idx2 + 1;
            }
        }

        while (idx1 <= mid) {
            merged[x] = arr[idx1];
            x = x + 1;
            idx1 = idx1 + 1;
        }

        while (idx2 <= high) {
            merged[x] = arr[idx2];
            idx2 = idx2 + 1;
            x = x + 1;
        }

        for (int i = 0; i < merged.length; i++) {
            arr[low + i] = merged[i]; // Update original array
        }

    }

    public static void divide(int arr[], int low, int high) {
        if (low < high) {
            int mid = (low + high) / 2;
            divide(arr, low, mid);
            divide(arr, mid + 1, high);
            conquer(arr, low, mid, high);
        }
    }

    public static void main(String[] args) {
        int arr[] = {5, 4, 3, 8, 9, 1};
        int low = 0;
        int high = arr.length - 1;
        divide(arr, low, high);

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}


// public class merge_sort {

//     public static void conquer(int arr[],int low, int mid, int high){
//         int merged[] = new int [arr.length];
//         int x = 0;
//         int idx1 = low;
//         int idx2 = mid + 1;

//         // idx1 tracks the left half array index.
//         // idx2 tracks the right half array index

//         while(idx1 <= mid && idx2 <= high){
//             if(idx1 <= idx2){
//                 merged[x] = arr[idx1];
//                 x = x+ 1;
//                 idx1 = idx1 + 1;
//             }
//             else{
//                 merged[x] = arr[idx2];
//                 x = x + 1;
//                 idx2 = idx2 + 1;
//             }
//         }

//         // to insert the remaining elements in the left half
//         while(idx1 <= mid){
//             merged[x] = arr[idx1];
//             x = x + 1;
//             idx1 = idx1 + 1;
//         }
        
//         // to insert the remaining elements in the right half
//         while(idx2 <= high){
//             merged[x] = arr[idx2];
//             idx2 = idx2 + 1;
//             x = x + 1;
//         }

//         for(int i = 0; i < merged.length; i++){
//             arr[i] = merged[i];
//         }

//     }

//     public static void divide(int arr[],int low,int high){
//         if (low < high){
//             int mid = (low + high)/2;
//             divide(arr,low, mid);
//             divide(arr,mid+1,high);
//             conquer(arr,low,mid,high);
//         }
//     }
//     public static void main(String[] args) {
//         int arr[] = {5,4,3,8,9,1};
//         int low = 0;
//         int high = arr.length-1;
//         divide (arr,low,high);

//         for(int i = 0; i < arr.length; i++){
//             System.out.print(arr[i]+ " ");
//         }
//         System.out.println();
//     }
// }


