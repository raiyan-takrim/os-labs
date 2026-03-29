package me.raiyantakrim;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Queue<Process>  processesQueue = new LinkedList<>();

        while (true) {
            System.out.println("Choose one: ");
            System.out.println("1. Create Process");
            System.out.println("2. Start Processing");
            System.out.println("4. exit");
            System.out.print("> ");

            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    String processName;
                    System.out.print("Enter process name: ");
                    processName = sc.next();

                    int burstTime;
                    System.out.print("Enter burst time: ");
                    burstTime = sc.nextInt();

                    if(processesQueue.add(new Process(processName, burstTime))){
                        System.out.println("Process created: " + processName);
                    }else
                        System.out.println("Failed to add process: " + processName);
                    break;
                case 2:
                    Processor processor =  new Processor();
                    processor.setProcessesQueue(processesQueue);
                    processor.process();
                    break;
                case 3:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }

        }


    }
}
