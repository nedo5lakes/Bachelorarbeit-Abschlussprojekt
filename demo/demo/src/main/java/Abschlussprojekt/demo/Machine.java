package Abschlussprojekt.demo;

public class Machine {
    private final int machineid;
    private boolean running ;
    private double temperature ;
    private long lastUpdated;

    public Machine(int machineid){
        this.machineid = machineid;
        this.running = false;
        this.temperature = 0;

    }
    public Machine(int machineid, boolean running , double temperature){
        this.machineid = machineid ;
        this.running = running;
        this.temperature = temperature ;
        this.lastUpdated = System.currentTimeMillis();
    }

    public void startMachine(){
        if (!running){
            running = true;
            System.out.println("Machine started");

        } else {
            System.out.println("Machine is already stopped");
        }

    }

    public void stopMachine(){
        if (running){
            running = false;
            temperature = 0;
            System.out.println("Machine stopped |" + " Temperature : " + temperature);
        } else{
            System.out.println("Machine is already running");
        }

    }

    // Funktion die Temperatur erzeugt
    // Beginnt mit 0 , dann beim Start auf 10 setzen
    // Temperatur steigt um 2,5 , Grenze 100

    public void updateTemperature(){
        if (running) {
            if(temperature == 0 ) {
                temperature = 10 ;
            }else  {
                temperature = Math.min(temperature * 2.5 , 100) ;
            }
        }
    }

    public int getMachineid() {
        return machineid;
    }

    public boolean isRunning() {
        return running;
    }
    public double getTemperature() {
        return temperature;
    }
    public long getLastUpdated() {
        return lastUpdated;
    }
}
