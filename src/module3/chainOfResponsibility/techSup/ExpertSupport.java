package module3.chainOfResponsibility.techSup;

public class ExpertSupport extends TechSupport {

    public ExpertSupport() {
        this.level = 3;
    }

    @Override
    protected boolean canHandle(int complexity) {
        return complexity == 3;
    }

    @Override
    protected void process(String issue) {
        System.out.printf("""
                Экспертная поддержка. Проблема: %s
                Возьмите отвертку и паяльник и заново соберите изделие""", issue);
    }
}
