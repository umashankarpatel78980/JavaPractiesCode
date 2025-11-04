public class RunTimePolymorphism {
    public static void main(String[] args) {
        // ------number of argument--------
       Text t = new Text();
       t.show();
        ABC a = new ABC();
        a.show();
        // ------sequence of argument--------
        // Test te = new Test();
        // te.display("abc", 2);
        // XYZ x = new XYZ();
        // x.display("abc", 2);
        // ------type of argument--------
        // Type ty = new Type();
        // ty.view("abc");
        // PQR p = new PQR();
        // p.view("abc");
    }
}

/*  ||========("Methode Overriding")=========|| */
/*  ||------number of argument--------|| */
class Text {
    void show() {
        System.out.println("Fist show mathod with argument");
    }
}

class ABC extends Text {
    void show() {
        System.out.println("second show method with argument");
    }
}

/*  ||------sequence of argument--------||  */ 
// class Test {
//     void display( String s,int a) {
//         System.out.println("Fist display mathod with  int and string argument");
//     }
// }

// class XYZ extends Test{

//     void display( String s,int a) {
//         System.out.println("second display method with int and string argument");
//     }
//}

/*  ||------type of argument--------||  */
// class Type {
//     void view(String s) {
//         System.out.println("Fist view mathod with  string argument");
//     }
// }

// class PQR extends Type {
//     void view(String s) {
//         System.out.println("second view method with  string argument");
//     }
//  }