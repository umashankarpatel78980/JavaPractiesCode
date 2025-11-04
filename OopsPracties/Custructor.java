public class Custructor {
    public static void main(String[] args) {
        // -------default constructor--------
        Text t = new Text();
        System.out.println(t.i);
        // -------no argument constructor--------
        Test t1 = new Test();
        // -------parameterzed constructor--------
        Mst m = new Mst("deepak");
    }
}

// -------default constructor--------
class Text {
    int i;
}

// -------no argument constructor--------
class Test {
    Test() {
        System.out.println("no argument constructor");
    }
}

// -------parameterzed constructor--------
class Mst {
    Mst(String name) {
        System.out.println(name);
    }
}
