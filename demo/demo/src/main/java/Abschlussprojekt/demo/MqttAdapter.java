package Abschlussprojekt.demo;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.springframework.stereotype.Component;
import java.util.HashMap;
import java.util.Map;


// Spring Boot übernimmt mit Component die Erzeugung des Objekts , es ist nicht nötig in main Klasse ein Objekt zu erzeugen
@Component
public class MqttAdapter implements MachineCommunication {
    private MqttClient client;
    public MqttAdapter()throws Exception {
        client = new MqttClient(
                "tcp://localhost:1883" ,
                "BackendClient"
        ) ;
        client.connect();
        System.out.println("BackendClient Connected to Mqtt Broker ");
    }

    //Hier werden die Daten empfangen , und an Service übergeben
    //Die Liste machines mit den Maschinen wird hier als HashMap übergeben an Service
    @Override
    public void receiveData(MachineService service) {
        try {
            client.subscribe(
                    "machines/+/data",
                    1,
                    (topic, message) -> {
                    String text = new String(message.getPayload());
                    // Die MQTT Nachricht von der Maschine hat folgenden Format : int MachineID | bool running | double Temperatur
                    String[] data = text.split("\\|");

                    // die Nachricht muss alle 3 Werte bestizten
                    if (data.length == 3){
                        try {
                            int id = Integer.parseInt(data[0]);
                            boolean running = Boolean.parseBoolean(data[1]);
                            double temperature = Double.parseDouble(data[2]);

                            // Die Nachricht mit den Daten wurde empfangen , jetzt eine Machine mit diesen Daten erzeugen
                            Machine machine = new Machine(id, running, temperature);
                            // Maschine an Service übergeben
                            service.updateMachine(machine);
                            System.out.println("ID " + id + " Running : " + running + " Temperature : " + temperature);

                        } catch(NumberFormatException e ) {
                            System.out.println("Invalid machine data");

                        }

                    }else {
                        System.out.println("Invalid message format");

                        }
                    });

                    }catch (Exception e ) {
            System.out.println(e.getMessage()) ;

        }

    }
    @Override
    public void startMachine(int id) {
        try{
            String topic = "machines/" + id + "/commands";
            MqttMessage message = new MqttMessage("START".getBytes());
            message.setQos(1) ;
            client.publish(topic,message) ;
        }catch (Exception e) {
            System.out.println(e.getMessage()) ;
        }
    }

    @Override
    public void stopMachine(int id) {
        try {
            String topic = "machines/" + id + "/commands";
            MqttMessage message = new MqttMessage("STOP".getBytes());
            message.setQos(1) ;
            client.publish(topic, message);
        }catch(Exception e) {
            System.out.println(e.getMessage()) ;
        }
    }

}
