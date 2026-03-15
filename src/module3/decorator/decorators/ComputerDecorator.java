package module3.decorator.decorators;

import module3.decorator.Computer;

public abstract class ComputerDecorator implements Computer {

    protected Computer computer;

    public ComputerDecorator(Computer computer) {
        this.computer = computer;
    }

    @Override
    public String getDescription() {
        return computer.getDescription();
    }
}
