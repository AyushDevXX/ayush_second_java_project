public class check {
  public static void main(String[] args) {
    int row = 3;
    int column = 3;

    int arr[][] = new int[row][column];

    for(int i = 0; i< row; i++){
        for(int j = 0; j<column; j++){
            System.out.print(arr[i][j]);
        }
        System.out.println();
    }
  }
}
