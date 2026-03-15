package module3.adapter;

public class MicroUSBToLightningAdapter implements LightningPort {

    MicroUSBCharger microUSBCharger;

    public MicroUSBToLightningAdapter(MicroUSBCharger microUSBCharger) {
        this.microUSBCharger = microUSBCharger;
    }

    @Override
    public void chargeViaLightning() {
        System.out.println("Зарядка через адаптер-переходник microUSB - Lightning");
        microUSBCharger.chargeViaMicroUSB();
        System.out.println("""
                Преобразует сигнал на Lightning...
                Напряжение: 5V
                Сила тока: 2А""");
    }
}
