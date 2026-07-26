package org.example.game.Model.Machines;

import javafx.application.Platform;
import org.example.game.Controller.Farm;
import org.example.game.Model.Location;
import org.example.game.Model.Products.Egg;
import org.example.game.Model.Products.EggPowder;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EggPowderMachine extends Machine{
    private final ExecutorService executor = Executors.newFixedThreadPool(1);
    private final Queue<Egg> inputQueue = new LinkedList<>();
    private boolean isRunning = false;
    private Farm farm;

    public EggPowderMachine(Farm farm) {
        super("EggPowderMachine",10000,5,"/Images/EggPowderMachine.png");
        this.farm = farm;
    }

    public synchronized boolean addInput(Egg egg) {
        if(inputQueue.size() >= getProcessingCapacity()) return false;

        inputQueue.add(egg);
        if(!isRunning) {
            start();
        }
        return true;
    }

    @Override
    public void process() {
        isRunning = true;
        executor.submit(this::processQueue);
    }
    private void processQueue() {
        while(true) {
            Egg egg;
            synchronized (this) {
                egg = inputQueue.poll();
                if(egg == null) {
                    isRunning = false;
                    changeState(MachineState.IDLE);
                    return;
                }
                changeState(MachineState.WORKING);
            }

            try {
                Thread.sleep(getProcessingTime());
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
                return;
            }

            EggPowder output = new EggPowder();

            Platform.runLater(() -> {
                int row = getLocation().getRow();
                int col = getLocation().getCol() + 1;

                if(farm.placeProduct(output,row,col)) {
                    output.spawn(new Location(row,col),() -> farm.removeProduct(row,col));
                }
            });
        }
    }
    public void shutdown() {
        executor.shutdown();
    }
}
