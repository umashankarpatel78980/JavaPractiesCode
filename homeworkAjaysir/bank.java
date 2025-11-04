package homeworkAjaysir;

public class bank {
    public int getInerestRate() {
        return 0;
    }

    public static void main(String[] args) {
        bank b = new bank();
        System.out.println("Generic Bank Interest Rate: " + b.getInerestRate() + "%");
        bank b1 = new SBI();
        System.out.println("SBI Bank Interest Rate: " + b1.getInerestRate() + "%");
        bank b2 = new ICICI();
        System.out.println("ICICI Bank Interest Rate: " + b2.getInerestRate() + "%");
        bank b3 = new Axis();
        System.out.println("Axis Bank Interest Rate: " + b3.getInerestRate() + "%");
    }
}

class SBI extends bank {
    public int getInerestRate() {
        return 5;
    }
}

class ICICI extends bank {
    public int getInerestRate() {
        return 6;
    }
}

class Axis extends bank {
    public int getInerestRate() {
        return 7;
    }
}
