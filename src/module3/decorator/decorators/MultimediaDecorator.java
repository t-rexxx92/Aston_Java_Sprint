package module3.decorator.decorators;

import module3.decorator.Computer;

public class MultimediaDecorator extends ComputerDecorator {

    public MultimediaDecorator(Computer computer) {
        super(computer);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + мультимедиа (аудио)";
    }

    public void playMusic() {
        System.out.println("Играет музыка.");
    }
}
