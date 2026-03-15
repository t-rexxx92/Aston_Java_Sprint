package module3.chainOfResponsibility.techSup;

public class AdvancedSupport extends TechSupport {

    public AdvancedSupport() {
        this.level = 2;
    }

    @Override
    protected boolean canHandle(int complexity) {
        return complexity == 2;
    }

    @Override
    protected void process(String issue) {
        System.out.printf("""
                Продвинутая поддержка. Проблема: %s
                Проверьте, установлены ли драйвера.""", issue);
    }
}
