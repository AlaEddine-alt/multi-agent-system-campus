package agents;

import jade.core.Agent;
import jade.lang.acl.ACLMessage;
import jade.core.behaviours.CyclicBehaviour;

public class NotificationAgent extends Agent {

    @Override
    protected void setup() {
        System.out.println(getLocalName() + ": Notification system online.");

        addBehaviour(new CyclicBehaviour() {
            @Override
            public void action() {
                ACLMessage msg = receive();
                if (msg != null) {
                    System.out.println(getLocalName() + ": Notification -> " + msg.getContent());
                } else {
                    block();
                }
            }
        });
    }
}
