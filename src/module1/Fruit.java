package module1;

public class Fruit {

    private String name;
    private String color;

    Fruit(String name, String color) {
        this.name = name;
        this.color = color;
    }

    public Fruit(Fruit fruit) {
        this.name = fruit.name;
        this.color = fruit.color;
    }

    public void setName(String name) {this.name = name;}

    public void setColor(String color) {this.color = color;}

    public String getName() {return this.name;}

    public String getColor() {return this.color;}
}
