package module3.builder;

public class ComputerBuilder {
    // Обязательные комплектующие(не все, для примера хватит трех)
    private String cpu;
    private int ram;
    private int storage;

    // Опциональные комплектующие
    private boolean hasSSD = false;
    private boolean graphicsCard = false;

    public ComputerBuilder(String cpu, int ram, int storage) {
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
    }

    public ComputerBuilder installSSD() {
        hasSSD = true;
        return this;
    }

    public ComputerBuilder installGraphicsCard() {
        graphicsCard = true;
        return this;
    }

    public String getCpu() {
        return cpu;
    }

    public int getRam() {
        return ram;
    }

    public int getStorage() {
        return storage;
    }

    public boolean isHasSSD() {
        return hasSSD;
    }

    public boolean isHasGraphicsCard() {
        return graphicsCard;
    }

    public DesktopComputer build() {
        return new DesktopComputer(this);
    }
}