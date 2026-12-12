package patterns.facade;

import patterns.facade.impl.SystemFacadeImpl;

public class FacadePattern {
    public static void main(String[] args) {
        ISystemFacade webSystemFacade = new SystemFacadeImpl();
        Client client = new Client();
        client.runWebApplication(webSystemFacade);
    }
}
