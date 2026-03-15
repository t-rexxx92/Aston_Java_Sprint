package module3.builder;

public class Runner {
    public static void main(String[] args) {
        System.out.println("Собираем офисный ПК");
        DesktopComputer officeComputer = new ComputerBuilder("i3-10100", 8, 500).build();
        System.out.println(officeComputer);

        System.out.println("\nСобираем игровой ПК");
        DesktopComputer gamingComputer = new ComputerBuilder("i7-13700", 32, 1000)
                .installGraphicsCard()
                .installSSD()
                .build();
        System.out.println(gamingComputer);
    }
}
