package Abschlussprojekt.demo;

import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service ;

@Service
public class MachineService {
    private MachineCommunication machineCommunication;
    private MachineHistory machineHistory;
    private Map<Integer, Machine> machines = new ConcurrentHashMap<>();;

    public MachineService(MachineCommunication machineCommunication,MachineHistory machineHistory) {
        this.machineCommunication = machineCommunication;
        this.machineHistory = machineHistory;
        machineCommunication.receiveData(this);
    }
    // Speciherung der Daten - aktuell und historisch

    public void updateMachine(Machine machine){
        machines.put(machine.getMachineid(),machine) ;
        machineHistory.save(machine);

        System.out.println("Anzahl Maschinen: " + machines.size());
        System.out.println("Historische Datensätze der Maschine "
                + machine.getMachineid() + ": "
                + machineHistory.getHistory(machine.getMachineid()).size());

        if (machine.getMachineid() == 1) {
            for (Machine m : machineHistory.getHistory(1)) {
                System.out.println(
                        "Temperatur: " + m.getTemperature()
                                + " | Running: " + m.isRunning()
                                + " | Zeit: " + m.getLastUpdated()
                );
            }
        }
    }
    public void startMachine(int id ) {
        machineCommunication.startMachine(id);
    }

    public void stopMachine(int id) {
        machineCommunication.stopMachine(id);
    }

    //aktueller Zustand
    public Machine getMachine(int id) {
        return machines.get(id);
    }

    // historisch
    public ArrayList<Machine> getHistory(int id) {
        return machineHistory.getHistory(id);
    }

}

