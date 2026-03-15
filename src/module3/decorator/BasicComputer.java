package module3.decorator;

public class BasicComputer implements Computer {

    private String model;

    public BasicComputer(String model) {
        this.model = model;
    }

    @Override
    public String getDescription() {
        return "Базовый " + model + ": чтение и печать";
    }

    public void readDocument(String document) {
        System.out.println("\nЧтение документа. Содержимое: " + document);
    }

    public void printDocument(String document) {
        System.out.printf("Документ %s отправлен в печать", document);
    }
}
