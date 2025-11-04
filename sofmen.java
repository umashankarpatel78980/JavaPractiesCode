
import java.util.HashSet;

class sofmen {
    public static void main(String args[]) {
        // reverse string
        String str = "umashankar patel";
        String rev = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            rev += str.charAt(i);
        }
        System.out.println(rev);

        // reverse string only words
        String word = "";
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch != ' ') {
                word = ch + word;
            } else {
                result = word + " ";
                word = "";
            }
        }
        result = result + word;
        System.out.println(result);

        // reverse number
        int num = 1234;
        int rem = 0, res = 0;
        while (num != 0) {
            rem = num % 10;
            res = res * 10 + rem;
            num = num / 10;
        }
        System.out.println(res);

        // binary search
        int arr[] = { 5, 2, 3, 7, 4, 9, 6 };
        int target = 6;
        // sort the arr by using bobble sort
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        int left = 0, right = arr.length - 1;
        boolean flag = false;
        while (left < right) {
            int mid = (left + (right - left)) / 2;
            if (arr[mid] == target) {
                System.out.println("number is found");
                flag = true;
                break;
            } else if (mid < right) {
                right++;
            } else {
                left--;
            }
        }
        if (flag == false) {
            System.out.println("number is not found");
        }

        // remove duplicate
        int arr1[] = { 1, 2, 4, 2, 3, 1, 5 };
        HashSet<Integer> unique = new HashSet<>();
        HashSet<Integer> duplicat = new HashSet<>();
        for (int i=0;i<arr.length;i++) {
            if (!unique.add(arr1[i])) {
                duplicat.add(arr1[i]);
            }
        }
        System.out.println("unique" + unique);
        System.out.println("duplicate" + duplicat);




        String dup="aaabbcccdd";
        HashSet uniq=new HashSet<>();
        for(int i=0;i<dup.length();i++){
             char ch=dup.charAt(i);
            if(!uniq.contains(ch)){
               uniq.add(ch);
            }
        }
        System.out.println(uniq);


    }
}