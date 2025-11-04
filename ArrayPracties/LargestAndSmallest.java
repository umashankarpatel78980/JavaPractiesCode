public class LargestAndSmallest {

    public static void  getLarSmall(int arr[]){
        int lar = arr[0];
        int small = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(lar < arr[i]){
                lar = arr[i];
            }
            if (small>arr[i]) {
                small = arr[i];
            }
        }
        System.out.println("Largest Value : "+lar);
        System.out.println("smallest Value : "+small);
         
    }
    public static void main(String[] args) {
        int array[] = {3,2,5,65,23,9,34,6};
        getLarSmall(array);
    }
}
