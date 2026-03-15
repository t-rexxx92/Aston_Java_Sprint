package module3.chainOfResponsibility.techSup;

abstract class TechSupport {

    protected TechSupport nextSupport;
    protected int level;

    public void setNextSupport(TechSupport nextSupport) {
        this.nextSupport = nextSupport;
    }

    public void handleRequest(String issue, int complexity) {
        if (canHandle(complexity)) {
            process(issue);
        } else if (nextSupport != null) {
            System.out.println("Передаю запрос дальше...");
            nextSupport.handleRequest(issue, complexity);
        } else {
            System.out.println("Запрос не обработан: " + issue);
        }
    }

    protected abstract boolean canHandle(int complexity);

    protected abstract void process(String issue);

}
