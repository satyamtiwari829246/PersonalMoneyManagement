
package servlet;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class AppShutdownListener implements ServletContextListener {

    @Override
    public void contextDestroyed(ServletContextEvent event) {

        // Stop background threads when the application shuts down
        DashboardServlet.shutdownExecutor();

        System.out.println(
                "Kuber Manager: Background threads stopped successfully."
        );
    }
}
