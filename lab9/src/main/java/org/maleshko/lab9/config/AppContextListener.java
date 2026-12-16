package org.maleshko.lab9.config;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class AppContextListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        Config.buildSessionFactory();
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        Config.closeSessionFactory();
    }
}
