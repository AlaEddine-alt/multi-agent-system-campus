import jade.core.Profile;
import jade.core.ProfileImpl;
import jade.core.Runtime;
import jade.wrapper.AgentContainer;
import jade.wrapper.AgentController;

public class MainLauncher {

    public static void main(String[] args) {
        try {
            Runtime runtime = Runtime.instance();
            Profile profile = new ProfileImpl();

            // Avoid GUI & port issues
            profile.setParameter(Profile.GUI, "false");
            profile.setParameter(Profile.MAIN_PORT, "1200");

            AgentContainer container = runtime.createMainContainer(profile);

            container.createNewAgent("Admin", "agents.AdminAgent", null).start();
            container.createNewAgent("Notification", "agents.NotificationAgent", null).start();
            container.createNewAgent("ResourceManager", "agents.ResourceManagerAgent", null).start();
            container.createNewAgent("Student", "agents.StudentAgent", null).start();

            System.out.println("MainLauncher: JADE container and agents started.");

        } catch (Exception e) {
            System.out.println("MainLauncher error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
