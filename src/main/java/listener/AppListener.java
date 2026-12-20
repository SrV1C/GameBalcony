
package listener;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class AppListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent event) {

        System.out.println("=================================");
        System.out.println("GameStore iniciado com sucesso!");
        System.out.println("Aplicação pronta para utilização.");
        System.out.println("=================================");

    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {

        System.out.println("GameStore encerrado.");

    }
}
