
package listener;

import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

@WebListener
public class SessaoListener implements HttpSessionListener {

    private static int usuariosOnline = 0;

    @Override
    public synchronized void sessionCreated(HttpSessionEvent event) {

        usuariosOnline++;

        event.getSession().getServletContext()
            .setAttribute("usuariosOnline", usuariosOnline);

        System.out.println("Nova sessão criada.");
        System.out.println("Usuários online: " + usuariosOnline);

    }

    @Override
    public synchronized void sessionDestroyed(HttpSessionEvent event) {

        usuariosOnline--;

        event.getSession().getServletContext()
            .setAttribute("usuariosOnline", usuariosOnline);

        System.out.println("Sessão encerrada.");
        System.out.println("Usuários online: " + usuariosOnline);

    }
}
