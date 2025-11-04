package homeworkAjaysir;

public class exception {
    public static void main(String[] args) throws ArithmeticException {
        hello h = new hello();
        System.out.println("start");
        //try{
            h.A();//}catch(ArithmeticException a){a.printStackTrace();}
        System.out.println("hello");
    }

}

class hello {
    public void A() throws ArithmeticException {
        B();
    }

    public void B() throws ArithmeticException {
        C();
    }

    public void C() throws ArithmeticException {
        int a = 0;
        int b = 100;
        int c = b / a;
        System.out.println(c);

    }
}
