package module3.adapter;

public class Runner {
    public static void main(String[] args) {
        MicroUSBToLightningAdapter adapter = new MicroUSBToLightningAdapter(new MicroUSBCharger());
        adapter.chargeViaLightning();
    }
}
