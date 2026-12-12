package patterns.facade;

public class Client {
    public void runWebApplication(ISystemFacade webSystemFacade) {
        webSystemFacade.run();
    }
}
