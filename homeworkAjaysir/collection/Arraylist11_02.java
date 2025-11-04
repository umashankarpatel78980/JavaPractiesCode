package homeworkAjaysir.collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;

public class Arraylist11_02 {
    public static void main(String[] args) {
        List<Integer> l = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of ArrayList:");
        int size = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < size; i++) {
            System.out.println("Enter num "+i+":");
            int num = sc.nextInt();
            l.add(num);
        }

        System.out.println("Enter any element for cheacking:");
        int a = sc.nextInt();

        System.out.println("Enter any element for cheacking:");
        int b = sc.nextInt();

        // Number 10 exists in the ArrayList
        if (l.contains(a)) {
            System.out.println("Number " + a + " exists in the ArrayList");
        } else {
            System.out.println("Number " + a + " does not exist in the ArrayList");
        }
        // ArrayList after removing 20
        if (l.contains(b)) {
            l.remove(Integer.valueOf(b)); // Removes the first occurrence
            System.out.println("ArrayList after removing " + b);
        } else {
            System.out.println("Number " + b + " not found in the ArrayList");
        }
        // ArrayList elements using normal for loop
        for(int i=0;i<l.size();i++){
            System.out.print(l.get(i)+" ");
        }
        System.out.println("for loop");
        //ArrayList elements using Iterator interface
        Iterator lit=l.iterator();
        while(lit.hasNext()){
            int s=(int)lit.next();
            System.out.print(s+" ");
        }
        System.out.println("iterator");
        // ArrayList elements using for-each loop
        for(Integer i:l){
            System.out.print(i+" ");
        }
        System.out.println("for each");
        // ArrayList elements in descending order
        ListIterator <Integer> lit1=l.listIterator(l.size());
        while(lit1.hasPrevious()){
            int s=(int)lit1.previous();
            System.out.print(s+" ");
        }
        System.out.println("listIterator");
        // Number of elements in the ArrayList:
        System.out.println(l.size());
    }
}
