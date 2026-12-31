package week7;

interface Payment {
    void pay();
}

class UPI implements Payment {

    @Override
    public void pay() {
        System.out.println("UPI Payment");
    }
}

class CASH implements Payment {

    @Override
    public void pay() {
        System.out.println("CASH Payment");
    }
}


public class interfaceExample2 {
    public static void main(String[] args) {

        Payment obj1 = new UPI();
        Payment obj2 = new CASH();
        obj1.pay();
        obj2.pay();

    }
}
