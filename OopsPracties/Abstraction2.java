public class Abstraction2 {
    public static void main(String[] args) {
        Text t = new Text();
        t.show();
        t.display();
    }
}

// ========= Abstraction using interface ==========

interface I1 {
   void show();
}
//======== for achive multiple inheritance ===========
interface I2 {
    void display();
 }
class Text implements I1 {
    public void show()
    {
        System.out.println("1");
    }
    public void display(){
        System.out.println("2");
    }
}