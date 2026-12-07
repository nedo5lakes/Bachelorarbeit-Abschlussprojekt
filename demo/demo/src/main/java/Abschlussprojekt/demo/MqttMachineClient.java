package Abschlussprojekt.demo;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import java.util.List;


public class MqttMachineClient {
    private MqttClient client;
    private boolean topicIdFound = false ;

    public MqttMachineClient(List<Machine> machines)throws Exception {

            String broker = System.getenv("MQTT_BROKER");

    if (broker == null) {
        broker = "tcp://localhost:1883";
    }

     client = new MqttClient(
            broker,
            "MachineClient"
                );
        client.connect();
        System.out.println("Client Connected to Mqtt Broker ");

        // Subscribe

        client.subscribe("machines/+/commands", 1 , (topic, message) -> {
            String command  = new String(message.getPayload());


        // mehrere Maschinen starten und verwalten

        for (Machine machine : machines ) {
            String machineTopic = "machines/" + machine.getMachineid() + "/commands";

            if (topic.equals(machineTopic)) {
                if (command.equals("START")) {
                    machine.startMachine();
                    topicIdFound = true;
                }
                if (command.equals("STOP")) {
                    machine.stopMachine();
                }
                // nur die angesprochene Maschine
                System.out.println("Machine : " + machine.getMachineid() + " command : " + command);
            }
            }
        if (!topicIdFound) {
            System.out.println("No machine found with this ID ");
        }
        }) ;

    }

    public void PublishMachine(Machine machine) throws Exception {
        String topic = "machines/" + machine.getMachineid() + "/data";
        String message = "{ machineID : " + machine.getMachineid()
                + "| running :  " + machine.isRunning()
                + "| Temperature : " + machine.getTemperature() + " } " ;

        MqttMessage MachineMqttMessage =  new MqttMessage(message.getBytes());
        MachineMqttMessage.setQos(1);

        client.publish(topic,MachineMqttMessage);

    }

    public void disconnect() throws Exception {
        client.disconnect();
        client.close();
    }
}



