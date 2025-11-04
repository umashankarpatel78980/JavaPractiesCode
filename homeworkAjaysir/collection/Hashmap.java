import java.security.KeyStore.Entry;
import java.util.*;
public class Hashmap {
    public static void main(String[] args) {
        HashMap <Integer,String> m1=new HashMap();
        m1.put(101,"abc");
        m1.put(102,"pqr");
        m1.put(103,"rst");
        m1.put(101,"xyz");
        System.out.println(m1);

        Set s=m1.keySet();
        System.out.println(s);
        Iterator itr =s.iterator();
        while (itr.hasNext()) {
            //  System.out.println(itr.next());
            Integer i1=(Integer)itr.next();
            System.out.println(i1);
        }

        Collection c=m1.values();
        System.out.println(c);

        // System.out.println(m1.entrySet());
        Set s1=m1.entrySet();
        System.out.println(s1);
        Iterator itr1 =s1.iterator();
        while (itr1.hasNext()) {
            //  System.out.println(itr.next());
            Map.Entry i2=(Map.Entry)itr1.next();
            System.out.println(i2.getKey());
            System.out.println(i2.getValue());
            if(i2.getKey().equals(103)){
                i2.setValue("bahubali");
            }
        }
        System.out.println(s1);

    }
}
