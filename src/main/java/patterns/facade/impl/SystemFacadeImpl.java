package patterns.facade.impl;

import patterns.facade.ISystemFacade;
import patterns.facade.subsystem.Database;
import patterns.facade.subsystem.Server;
import patterns.facade.subsystem.WebPage;

public class SystemFacadeImpl implements ISystemFacade {
    Server server;
    Database database;
    WebPage webPage;

    public SystemFacadeImpl() {
        server = new Server();
        database = new Database();
        webPage = new WebPage();
    }

    @Override
    public void run() {
        System.out.println("===== Starting System ====");
        server.startServer();
        database.connectDatabase();
        webPage.openWebPage();
    }
}
