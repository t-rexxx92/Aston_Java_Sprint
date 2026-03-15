package module1;

final class Box {

    private final Fruit fruit;

    public Box(Fruit fruit) {
        this.fruit = new Fruit(fruit);
    }

    public Fruit getFruit() {return new Fruit(this.fruit);}

}
