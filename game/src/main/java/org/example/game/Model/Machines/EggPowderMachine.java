package org.example.game.Model.Machines;

import javafx.application.Platform;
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

    public EggPowderMachine() {
        super("EggPowderMachine",10000,5,"/Images/EggPowderMachine.png");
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
                //اسپان شدنش توی مپ رو اینجا باید بنویسم
            });
        }
    }
    public void shutdown() {
        executor.shutdown();
    }
}
