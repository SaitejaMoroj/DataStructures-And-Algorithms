package SortingAlgo.Bubblesorting;

public class BubbleSorrt {
    public static void print(int [] arr){
       for(int x:arr){
            System.out.print(x+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int [] arr={5,-2,6,7,0,7,2};
        int n=arr.length;
        print(arr);
        for(int j=0;j<n-1;j++) {
            for (int i = 0; i < n - 1-i; i++) {//passes in each pass the one element is sorted i=0 i=1 last 2nd number etc...
                if (arr[i] > arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                }
            }
        }
        print(arr);
    }

}
