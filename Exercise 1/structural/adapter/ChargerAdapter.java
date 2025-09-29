package structural.adapter;

public class ChargerAdapter implements TypeCCharger {
    private MicroUSBCharger microUSBCharger;

    public ChargerAdapter(MicroUSBCharger microUSBCharger) {
        this.microUSBCharger = microUSBCharger;
    }

    @Override
    public void chargeWithTypeC() {
        System.out.println("Adapter converts Type-C to MicroUSB...");
        microUSBCharger.chargeWithMicroUSB();
    }
}
