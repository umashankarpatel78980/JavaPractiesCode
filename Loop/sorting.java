public class sorting {
    public static void main(String[] args) {
        int arr[] = { 40, 55, 23, 74, 22, 34, 11 };
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length-1-i; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i] + ",");
        }

        String str[] = { "ranjit", "rajesh","raju","rajaram", "ram", "rohit", "rahul" };
        for (int i = 0; i < str.length - 1; i++) {
            for (int j = 0; j < str.length-1-i; j++) {
                if (str[i].compareTo(str[j])<0) {
                    String temp = str[i];
                    str[i] = str[j];
                    str[j] = temp;
                }
            }
        }
        for (int i = 0; i < str.length; i++) {
            System.out.println(str[i] + ",");
        }


        int arr1[] = { 40, 55, 23, 74, 22, 34, 11 };
        for (int i = 0; i < arr1.length-1; i++) {
            int min=i;
            for (int j = i+1; j < arr1.length; j++) {
                if (arr1[j] > arr1[min]) { 
                    min=j;
                }
            }
                    int temp = arr1[i];
                    arr1[i] = arr1[min];
                    arr1[min] = temp;   
        }
        for (int i = 0; i < arr1.length; i++) {
            System.out.println(arr1[i] + ",");
        }

        int ar[] = { 40, 55, 23, 74, 22, 34, 11 };
        for (int i = 1; i < ar.length; i++) {
            int temp=ar[i];
            int j=i;
            while(j>0 && ar[j-1]>temp){
                ar[j]=ar[j-1];
                j--;
            }
            ar[j]=temp;
        }
        for (int i = 0; i < ar.length; i++) {
            System.out.println(ar[i] + ",");
        }
    }
}
