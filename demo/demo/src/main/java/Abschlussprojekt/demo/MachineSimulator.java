package Abschlussprojekt.demo;
import org.eclipse.paho.client.mqttv3.MqttClient;

import java.util.ArrayList;
import java.util.List;

public class MachineSimulator {
    public static void main(String[] args) throws Exception {
        // mehrere Maschinen erstellen
        List<Machine> machines = new ArrayList<>();

        for (int i = 1; i <= 3; i++) {
            Machine machine = new Machine(i);
            machines.add(machine);
        }

        // neuer MQTT Client mit der Konstruktor von Klassse MqttMachineClient
        // MqttMachineCLient macht die Verbindung mit Broker , da befindet sich die Implementierung
        MqttMachineClient MachineClient = new MqttMachineClient(machines);

        try{
            while(true){
                for (Machine machine : machines) {
                    machine.updateTemperature();
                    // Methode für Publishing von Temperatur aus der Klasse MqttMachineClient
                    MachineClient.PublishMachine(machine);
                }
            Thread.sleep(3000) ;
            }
        }finally {
            MachineClient.disconnect() ;
        }
    }
}
