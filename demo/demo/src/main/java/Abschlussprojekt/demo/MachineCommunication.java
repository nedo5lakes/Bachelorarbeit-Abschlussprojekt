package Abschlussprojekt.demo;
import java.util.Map;

public interface MachineCommunication {
    void startMachine(int id) ;
    void stopMachine(int id) ;
    void receiveData(MachineService service) ;
}
