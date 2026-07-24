package org.example.game.Model.Machines;

public abstract class Machine {
    private int ID;
    private static int IDcounter = 1;
    private String deviceName;
    private MachineState state;
    private int processingTime;
    private int processingCapacity;
    private String picture;

    public Machine(String deviceName, int processingTime, int processingCapacity, String picture) {
        this.ID = IDcounter++;
        this.deviceName = deviceName;
        this.processingTime = processingTime;
        this.processingCapacity = processingCapacity;
        this.picture = picture;
        this.state = MachineState.IDLE;
    }

    public void start() {
        changeState(MachineState.WORKING);
        process();
    }

    public void stop() {
        changeState(MachineState.IDLE);
    }

    public void changeState(MachineState newState) {
        this.state = newState;
    }

    public abstract void process();


    public String getPicture() {
        return picture;
    }
    public int getProcessingCapacity() {
        return processingCapacity;
    }
    public int getProcessingTime() {
        return processingTime;
    }
    public MachineState getState() {
        return state;
    }
    public String getDeviceName() {
        return deviceName;
    }
    public static int getIDcounter() {
        return IDcounter;
    }
    public int getID() {
        return ID;
    }
}
