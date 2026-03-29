package me.raiyantakrim;
import java.util.Queue;
public class Processor {
    private Queue<Process> processesQueue;
    // Adding the processes in the ready queue
    public void setProcessesQueue(Queue<Process> processesQueue) {
        this.processesQueue = processesQueue;
    }
    // This is where we calculate all the units
    public void process() {
        if (processesQueue.isEmpty()){
            System.out.println("There is nothing to process");
            return;
        }
        int wt; //Waiting Time
        int tat; // Turn Around Time
        int ct = 0; // Completion Time
        for (Process currentProcess : processesQueue) {
            ct += currentProcess.getBurstTime(); // Calculating Completion time. Formula (Previous CT + Burst Time)
            tat = ct - currentProcess.getArrivalTime(); // Calculating Turnaround Time. Formula (CT - Arrival Time)
            currentProcess.setTurnAroundTime(tat);
            wt = tat - currentProcess.getBurstTime(); // Calculating Waiting Time. Formula (TAT - Burst Time)
            currentProcess.setWaitingTime(wt);
        }
        System.out.println("Processing Finished!");
        processingSummary();
    }
    // Printing the summary of the processes in a table format
    private void processingSummary() {
        System.out.println("Processing Summary: ");
        String format = "| %-7s | %-3d | %-3d | %-3d | %-4d |%n";
        System.out.println("------------------------------------");
        System.out.printf("| Process | AT  | BT  | WT  | TAT  |%n");
        System.out.println("------------------------------------");
        for (Process process : processesQueue) {
            System.out.printf(format,
                    process.getName(),
                    process.getArrivalTime(),
                    process.getBurstTime(),
                    process.getWaitingTime(),
                    process.getTurnAroundTime()
            );
        }
        System.out.println("------------------------------------");
        System.out.println("Note: Assumed all the processes arrive at the same time.");
    }
}
