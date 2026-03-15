package module1;

public class Main {

    public static void main(String[] args) {
        Fruit fruit1 = new Fruit("apple", "red");
        Box box = new Box(fruit1);

        fruit1.setName("banana");
        fruit1.setColor("yellow");

        // Получаем фрукт из коробки (это будет копия)
        Fruit fruitFromBox = box.getFruit();
        System.out.println("Фрукт из коробки: " + fruitFromBox.getName() + " " + fruitFromBox.getColor()); // red apple

        // Пытаемся изменить полученный фрукт
        fruitFromBox.setName("pineapple");
        fruitFromBox.setColor("yellow");

        // Проверяем, изменился ли фрукт в коробке
        Fruit fruitAgain = box.getFruit();
        System.out.println("Фрукт в коробке после изменений: " + fruitAgain.getName() + " " + fruitAgain.getColor()); // red apple
    }
}
