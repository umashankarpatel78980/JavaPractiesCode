public class CompileTimePolymorphism {
    public static void main(String[] args) {
        // ------number of argument--------
        Text t = new Text();
        t.show(3);
       // t.show();
        // ------sequence of argument--------
        Test te = new Test();
        te.display(2, "abc");
       // te.display( "abc",2);
       // ------type of argument--------
        Type ty= new Type();
        ty.view(4);
       // ty.view("abc");
    }
}

// ------number of argument--------
class Text {
    void show() {
        System.out.println("Fist show mathod without argument");
    }

    void show(int a) {
        System.out.println("second show method with argument");
    }
}

// ------sequence of argument--------
class Test {
    void display(String s, int a) {
        System.out.println("Fist display mathod with string and int argument");
    }

    void display(int a, String s) {
        System.out.println("second display method with int and string argument");
    }
}
class Type {
    void view( int a) {
        System.out.println("Fist view mathod with  int argument");
    }

    void view( String s) {
        System.out.println("second view method with  string argument");
    }
}