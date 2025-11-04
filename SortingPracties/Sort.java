public class Sort {
    public static void main(String args[]) {
        // bobble sort 
        int arr[]={10, 7, 8, 9, 1, 5};
        for(int i=0;i<arr.length-1;i++){
            for(int j=0;j<arr.length-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp =arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        
        // selection sort
        int arr1[]={10, 7, 8, 9, 1, 5};
        for(int i=0;i<arr1.length-1;i++){
            int min=i;
            for(int j=i+1;j<arr1.length;j++){
                if(arr1[j]>arr1[min]){
                    min=j;
                }
            }
            int temp=arr1[i];
            arr1[i]=arr1[min];
            arr1[min]=temp;
        }
        for(int i=0;i<arr1.length;i++){
            System.out.print(arr1[i]+" ");
        }
        System.out.println();

        // insertion sort
        int arr2[]={10, 7, 8, 9, 1, 5};
        for(int i=1;i<arr2.length;i++){
            int curr=arr2[i];
            int prev =i-1;
            while(prev>=0&& arr2[prev]>curr){
                arr2[prev+1]=arr2[prev];
                prev--;
            }
            arr2[prev+1]=curr;
        }
         for(int i=0;i<arr2.length;i++){
            System.out.print(arr2[i]+" ");
        }

    }
}
