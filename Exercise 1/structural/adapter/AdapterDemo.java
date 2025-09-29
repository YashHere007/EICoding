package structural.adapter;

public class AdapterDemo {
    public static void main(String[] args) {
        MicroUSBCharger oldCharger = new MicroUSBCharger();
        TypeCCharger adapter = new ChargerAdapter(oldCharger);

        adapter.chargeWithTypeC();
    }
}
