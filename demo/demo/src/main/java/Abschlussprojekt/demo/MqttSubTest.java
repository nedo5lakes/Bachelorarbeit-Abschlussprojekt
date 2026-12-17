package Abschlussprojekt.demo;
import org.eclipse.paho.client.mqttv3.MqttClient;
import org.eclipse.paho.client.mqttv3.MqttMessage;

public class MqttSubTest {
    public static void main(String[] args) throws Exception {
        MqttClient client = new MqttClient(
                "tcp://localhost:1883",
                "testMqttConnSub"
                // subscribe Test
        ) ;
        client.connect() ;
        System.out.println("Client connected to mqtt Broker");
        client.isConnected() ;
        client.subscribe("testTemp" ,(topic , message)-> {
            System.out.println("Topic : " + topic) ;
            System.out.println("Message " + new String(message.getPayload()));
        });
        System.out.println("Message incoming : ") ;
        Thread.sleep(Long.MAX_VALUE);


    }



}
