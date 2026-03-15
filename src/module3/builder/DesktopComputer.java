package module3.builder;

public class DesktopComputer {
    // Обязательные комплектующие(не все, для примера хватит трех)
    private String cpu;
    private int ram;
    private int storage;

    // Опциональные комплектующие
    private boolean hasSSD;
    private boolean graphicsCard;

    public DesktopComputer(ComputerBuilder builder) {
        this.cpu = builder.getCpu();
        this.ram = builder.getRam();
        this.storage = builder.getStorage();
        this.hasSSD = builder.isHasSSD();
        this.graphicsCard = builder.isHasGraphicsCard();
    }

    @Override
    public String toString() {
        return """
                Настольный компьютер
                ЦПУ: %s
                ОЗУ: %s Гб
                ПЗУ: %s Гб
                ssd: %s
                Дискретная графика: %s""".formatted(cpu, ram, storage,
                                                    hasSSD ? "установлен" : "отсутствует",
                                                    graphicsCard ? "установлена" : "отсутствует");
    }

}
