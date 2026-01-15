package agents;

import jade.core.Agent;
import jade.lang.acl.ACLMessage;
import jade.core.behaviours.CyclicBehaviour;

public class AdminAgent extends Agent {

    @Override
    protected void setup() {
        System.out.println(getLocalName() + ": Admin monitoring started.");

        addBehaviour(new CyclicBehaviour() {
            @Override
            public void action() {
                ACLMessage msg = receive();
                if (msg != null) {
                    System.out.println("[ADMIN LOG] " + msg.getContent());
                } else {
                    block();
                }
            }
        });
    }
}
