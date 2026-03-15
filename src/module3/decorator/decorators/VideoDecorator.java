package module3.decorator.decorators;

import module3.decorator.Computer;

public class VideoDecorator extends ComputerDecorator{

    public VideoDecorator(Computer computer) {
        super(computer);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + видеоплеер";
    }

    public void playVideo() {
        System.out.println("Воспроизведение видео.");
    }
}
