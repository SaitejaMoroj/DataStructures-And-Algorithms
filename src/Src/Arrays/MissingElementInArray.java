package Arrays;

public class MissingElementInArray   {
    public static  int missingNum(int arr[]){

    int n=arr.length;
    int sum=n*(n+1)/2;
    int arraysum=0;
    for(int ele:arr){
        arraysum+=ele;
    }
    return sum-arraysum;
    }
    public static void main(String[] args) {

    }
}
