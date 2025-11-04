package homeworkAjaysir;

public class sorting {
    public static void main(String[] args) {
        int arr[]={4,3,7,9,2,4};
        int brr[]={5,1,4,8,3};
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<brr.length;j++){
                if(arr[i]==brr[j]){
                   System.out.print(brr[i]+",");
                }
            }
        }
    }
}
