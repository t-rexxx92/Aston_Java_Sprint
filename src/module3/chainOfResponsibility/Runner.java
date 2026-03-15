package module3.chainOfResponsibility;

import module3.chainOfResponsibility.techSup.AdvancedSupport;
import module3.chainOfResponsibility.techSup.BasicSupport;
import module3.chainOfResponsibility.techSup.ExpertSupport;

public class Runner {
    public static void main(String[] args) {
        BasicSupport basicSupport = new BasicSupport();
        AdvancedSupport advancedSupport = new AdvancedSupport();
        ExpertSupport expertSupport = new ExpertSupport();

        basicSupport.setNextSupport(advancedSupport);
        advancedSupport.setNextSupport(expertSupport);

        System.out.println("Простая проблема: не горит экран (сложность 1)");
        basicSupport.handleRequest("Не горит экран.", 1);

        System.out.println("\nСложная проблема: артефакты изображения (сложность 2)");
        basicSupport.handleRequest("Артефакты изображения.", 2);

        System.out.println("\nОчень сложная проблема: экран разбил кот (сложность 3)");
        basicSupport.handleRequest("Экран разбил кот.", 3);

        System.out.println("\nНерешаемая проблема: экран украли инопланетяне (сложность 8)");
        basicSupport.handleRequest("Экран украли инопланетяне.", 8);
    }
}
