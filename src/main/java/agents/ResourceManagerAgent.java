package agents;

import jade.core.Agent;
import jade.lang.acl.ACLMessage;
import jade.core.behaviours.CyclicBehaviour;
import jade.core.AID;

import java.util.HashMap;
import java.util.Map;

public class ResourceManagerAgent extends Agent {

    private Map<String, String> roomSchedule = new HashMap<>();

    @Override
    protected void setup() {
        System.out.println(getLocalName() + ": Managing campus resources.");

        addBehaviour(new CyclicBehaviour() {
            @Override
            public void action() {
                ACLMessage msg = receive();
                if (msg != null) {
                    String content = msg.getContent();
                    System.out.println(getLocalName() + ": Received -> " + content);

                    String time = content.split(";")[1];

                    ACLMessage reply = msg.createReply();

                    if (!roomSchedule.containsKey(time)) {
                        roomSchedule.put(time, "Room101");

                        reply.setPerformative(ACLMessage.INFORM);
                        reply.setContent("CONFIRMED;Room101;" + time);
                        send(reply);

                        notifySystem("Room101 booked at " + time);

                    } else {
                        reply.setPerformative(ACLMessage.REFUSE);
                        reply.setContent("REFUSED;No rooms available at " + time);
                        send(reply);

                        notifySystem("Booking refused at " + time);
                    }
                } else {
                    block();
                }
            }
        });
    }

    private void notifySystem(String message) {
        ACLMessage notify = new ACLMessage(ACLMessage.INFORM);
        notify.addReceiver(new AID("Notification", AID.ISLOCALNAME));
        notify.addReceiver(new AID("Admin", AID.ISLOCALNAME));
        notify.setContent(message);
        send(notify);
        System.out.println(getLocalName() + ": Notified system -> " + message);
    }
}
