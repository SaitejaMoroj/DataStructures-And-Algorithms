package SortingAlgo.Bubblesorting;

public class BubbleSortReverse {
    public static void print(int [] arr){
        for(int x: arr){
            System.out.print(x+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int [] arr={1,2,3,4,5};
        int n=arr.length;
        print(arr);
        for(int j=0;j<n-1;j++) {
            for (int i = 0; i < n - 1; i++) {
                if (arr[i] < arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                }
            }
        }
        print(arr);
    }
}
