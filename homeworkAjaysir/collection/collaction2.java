package homeworkAjaysir.collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class collaction2 {
    public static void main(String[] args) {
        List <Integer> l=new ArrayList<Integer>();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter how many take element:");
        int n=sc.nextInt();
        System.out.println("Enter integer data:");
        for(int i=0;i<n;i++){
            int a=sc.nextInt();
            l.add(a);
        }
        System.out.println("Enter element which you want to chack:");
        int element=sc.nextInt();
        System.out.println("Enter index which you want to remove:");
        int index=sc.nextInt();
        
        System.out.println("----------------------------------");
        if(l.contains(element)){
            System.out.println("Number "+element+" exists in the ArrayList");
        }else{
            System.out.println("Number "+element+" not exists in the ArrayList");
        }
        System.out.println("------------------------------");
        System.out.println(l);
        System.out.println(l.remove(index));
        System.out.println(l);
        System.out.println("------------------------------");
        for(int i=0;i<l.size();i++){
           System.out.print(l.get(i)+" ");
        }
        System.out.println();
        System.out.println("------------------------------");
        Iterator i=l.iterator();
        while(i.hasNext()){
            System.out.print(i.next()+" ");
        }
        System.out.println();
        System.out.println("------------------------------");
        for(Integer i1:l){
            System.out.print(i1+" ");
        }
        System.out.println();
        System.out.println("------------------------------");
        for(int i1=(l.size()-1);i1>=0;i1--){
            System.out.print(l.get(i1)+" ");
        }
        System.out.println();
        System.out.println("-----------------------------");
        System.out.println(l.size());

    }
}
