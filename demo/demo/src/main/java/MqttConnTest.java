import org.eclipse.paho.client.mqttv3.MqttClient;

public class MqttConnTest {
    public static void main(String[] args) throws Exception {
        MqttClient client = new MqttClient(
                "tcp://localhost:1883",
                "testMqttConnPub"
                // publish test
        );
        client.connect() ;
        System.out.println("Client connected to mqtt Broker");
        client.isConnected() ;

        // Sending a message via publish
        client.publish(
                "testTemp" ,
                "65.4".getBytes() ,
                1 , // Qos level
                false
        );
        System.out.println("Client published to mqtt Broker");

        client.disconnect();
        System.out.println("Client disconnected from mqtt Broker");
        client.close() ;

    }
}
