package practiesQue;

public class duplicate {
    public static void main(String[] args) {
        int arr[] = {2, 3, 1, 2, 3};
        for(int i=1;i<arr.length;i++){
            for(int j=i;j>0;j--){
                if(arr[i]==arr[j]){
                    System.out.print(arr[i]+",");
                }
            }
        }
    }
}
