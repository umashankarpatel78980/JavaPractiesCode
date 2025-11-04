package homeworkAjaysir.collection;

import java.util.Map;
import java.util.Comparator;

public class linkedHasMap {
    public static void main(String[] args) {
        Map<String, Integer> map = new java.util.TreeMap();
        map.put("three", 1);
        map.put("two", 2);
        map.put("one", 3);
        map.put("four", 4);
        System.out.println(map);

        Map<String, Integer> map1 = new java.util.TreeMap<String, Integer>(new mySorting());    
        map1.put("three", 1);
        map1.put("two", 2);
        map1.put("one", 3);
        map1.put("four", 4);    
        System.out.println( map1);  

        Map<Integer, String> map2 = new java.util.TreeMap<Integer, String>();
        map2.put(1, "one");
        map2.put(5, "two");
        map2.put(7, "three");
        map2.put(4, "four");
        System.out.println(map2); 

        Map<Integer, String> map3 = new java.util.TreeMap<Integer, String>(new mySorting1());
        map3.put(1, "one");
        map3.put(5, "two");
        map3.put(7, "three");
        map3.put(4, "four");
        System.out.println(map3);   
    }
}
 class mySorting  implements Comparator<String>{
    public int compare(String s1,String s2){            
        return -s1.compareTo(s2);
    }
}
class mySorting1  implements Comparator<Integer>{
    public int compare(Integer s1,Integer s2){            
        return -s1.compareTo(s2);
    }
}
