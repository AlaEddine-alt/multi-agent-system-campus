package agents;

import jade.core.Agent;
import jade.core.AID;
import jade.lang.acl.ACLMessage;
import jade.core.behaviours.OneShotBehaviour;

public class StudentAgent extends Agent {

    @Override
    protected void setup() {
        System.out.println(getLocalName() + ": Ready to send a request.");

        addBehaviour(new OneShotBehaviour() {
            @Override
            public void action() {
                ACLMessage request = new ACLMessage(ACLMessage.REQUEST);
                request.addReceiver(new AID("ResourceManager", AID.ISLOCALNAME));
                request.setContent("BOOK_ROOM;3PM");

                send(request);
                System.out.println(getLocalName() + ": Request sent -> Book study room at 3 PM");
            }
        });
    }

    @Override
    protected void takeDown() {
        System.out.println(getLocalName() + ": Shutting down.");
    }
}
