package Abschlussprojekt.demo;

import java.util.HashMap;
import java.util.ArrayList;
import org.springframework.stereotype.Component ;

@Component
public class MachineHistory {
    private HashMap<Integer,ArrayList<Machine>> history =
            new HashMap<>() ;

    public synchronized void save(Machine machine) {
        int id = machine.getMachineid();
        if (!history.containsKey(id)) {
            history.put(id, new ArrayList<>());
        }
        history.get(id).add(machine);
    }
        public synchronized ArrayList<Machine>getHistory(int id){
            if (!history.containsKey(id)){
                return new ArrayList<>() ;
            }
            return new ArrayList<>(history.get(id)) ;
        }
    }

