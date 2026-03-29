package me.raiyantakrim;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Queue<Process>  processesQueue = new LinkedList<>();
        System.out.print("Number of Processes: ");
        int n = sc.nextInt();
        //Getting Burst Time for each process
        for (int i = 0; i < n; i++) {
            String processName = "P" + (i + 1); // Creating Process name. EG: P1
            System.out.print("Enter burst time for " + processName + ": ");
            int burstTime = sc.nextInt();
            if(processesQueue.add(new Process(processName, burstTime)))
                System.out.println("Process created: " + processName);
            else {
                System.out.println("Failed to add process: " + processName);
                i--; // User can't go forward without creating a process successfully
            }
        }
        // Passing the ready queue to the processor to process
        Processor processor = new Processor();
        processor.setProcessesQueue(processesQueue);
        processor.process();
    }
}
