package module3.decorator;

import module3.decorator.decorators.MultimediaDecorator;
import module3.decorator.decorators.VideoDecorator;

public class Runner {
    public static void main(String[] args) {
        BasicComputer basicComputer = new BasicComputer("Бабушкин ПК");
        System.out.println("Базовый функционал");
        System.out.println(basicComputer.getDescription());
        basicComputer.printDocument("Диплом");
        basicComputer.readDocument("Газета");

        //ПК с мультимедиа(аудио)
//        BasicComputer basicComputerAudio = new BasicComputer("Компьютер Егора Крида");
        MultimediaDecorator computerAudio = new MultimediaDecorator(new BasicComputer("Компьютер Егора Крида"));
        System.out.println("\nКомпьютер с расширенным функционалом(аудио)");
        System.out.println(computerAudio.getDescription());
        computerAudio.playMusic();

        //ПК с видеоплеером
        VideoDecorator computerVideo = new VideoDecorator(new BasicComputer("Компьютер Сарика Андреасяна"));
        System.out.println("\nКомпьютер с расширенным функционалом(видео)");
        System.out.println(computerVideo.getDescription());
        computerVideo.playVideo();
    }
}
