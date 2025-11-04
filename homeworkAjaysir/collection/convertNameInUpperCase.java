package homeworkAjaysir.collection;

import java.util.Scanner;
import java.util.List;
import java.util.ListIterator;
import java.util.ArrayList;
import java.util.Iterator;


public class convertNameInUpperCase {
    public static void main(String[] args) {
        List <String> l = new ArrayList<>(); 
        l.add("ram");
        l.add("ankit");
        l.add("aarayan");
        l.add("raj");
        l.add("avi");
        ListIterator lit=l.listIterator();
        while(lit.hasNext()){
            String s=(String)lit.next();
            if(s.toLowerCase().startsWith("a")){
                s=s.toUpperCase();
                System.out.println(s);
            }
        }

        List <Integer> l2 = new ArrayList<>(); 
        l2.add(10);
        l2.add(11);
        l2.add(12);
        l2.add(13);
        l2.add(14);
        ListIterator lit2=l2.listIterator();
        while(lit2.hasNext()){
            int num=(int)lit2.next();
            if(num%2==0){
                System.out.println(num);
            }
        }

        List <Integer> l3 = new ArrayList<>(); 
        l3.add(10);
        l3.add(28);
        l3.add(12);
        l3.add(6);
        l3.add(14);
         ListIterator lit3=l3.listIterator();
        while(lit3.hasNext()){
            int num1=(int)lit3.next();
            int sum=0;
            for (int i = 1; i < num1; i++) {
                if (num1 % i == 0) {
                    sum += i;
                }
            }
            if (sum == num1) {
                System.out.println(num1);
            }
        }

        List <Integer> l4 = new ArrayList<>(); 
        l4.add(10);
        l4.add(28);
        l4.add(12);
        l4.add(6);
        l4.add(14);
        for(Integer i:l4){
            System.out.println(i);
        }
        l4.set(1, 30);
        l4.remove(2);
        for(int i=0;i<l4.size();i++){
            System.out.println(l4.get(i));
        }

        List <String> l5 = new ArrayList<>(); 
        l5.add("ram");
        l5.add("ankit");
        l5.add("aarayan");
        l5.add("raj");
        l5.add("avi");
        String serch="avi";
        ListIterator lit5=l5.listIterator();
        while(lit5.hasNext()){
            String s=(String)lit5.next();
            if(s.contains(serch)){
                System.out.println(s.indexOf(serch));
            }
        }
     }
}
