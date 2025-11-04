package homeworkAjaysir;

abstract public class Appliance {
    private String brand;
    private boolean isOn=false;
    Appliance(String brand,boolean isOn){
        this.brand=brand;
        this.isOn=isOn;
    }
    abstract void operate();
    public void turnOn(){
         System.out.println("The appliance is now ON.");
    }
    public void turnOff(){
        System.out.println("The appliance is now OFF.");
   }
    public static void main(String[] args) {
        WashingMachine w=new WashingMachine(null, null);
        System.out.println("Washing Machine:");
        w.turnOn();
        w.operate();
        w.turnOff();
        Refrigerator r=new Refrigerator(null, null);
        System.out.println("Refrigerator:");
        r.turnOn();
        r.operate();
        r.turnOff();

    }
}
class WashingMachine extends Appliance {
       public WashingMachine(String brand,String isOn){
            super(brand, false);
       }
       public void operate(){
        System.out.println("The washing machine is washing clothes.");
       } 
}
class Refrigerator extends Appliance{
    public Refrigerator(String brand,String isOn){
        super(brand, false);
   }
   public void operate(){
    System.out.println("The refrigerator is cooling items.");
   } 
}
