package module3.chainOfResponsibility.techSup;

public class BasicSupport extends TechSupport {

    public BasicSupport() {
        this.level = 1;
    }

    @Override
    protected boolean canHandle(int complexity) {
        return complexity == 1;
    }

    @Override
    protected void process(String issue) {
        System.out.printf("""
                Базовая поддержка. Проблема: %s
                Проверьте подключение к сети питания.""", issue);
    }
}
