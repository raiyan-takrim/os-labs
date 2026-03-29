package me.raiyantakrim;
public class Process {
    final private String name;
    final private int burstTime;
    final private int arrivalTime = 0;  // As we assumed that all the processes arrived at the same time
    private int turnAroundTime;
    private int waitingTime;
    public Process(String name, int burstTime) {
        this.name = name;
        this.burstTime = burstTime;
    }
    public int getWaitingTime() {
        return waitingTime;
    }
    public void setWaitingTime(int waitingTime) {
        this.waitingTime = waitingTime;
    }
    public String getName() {
        return name;
    }
    public int getBurstTime() {
        return burstTime;
    }
    public int getTurnAroundTime() {
        return turnAroundTime;
    }
    public void setTurnAroundTime(int turnAroundTime) {
        this.turnAroundTime = turnAroundTime;
    }
    public int getArrivalTime() {
        return arrivalTime;
    }
    @Override
    public String toString() {
        return "{" +
                "name='" + name + '\'' +
                ", arrivalTime=" + arrivalTime +
                ", burstTime=" + burstTime +
                ", turnAroundTime=" + turnAroundTime +
                ", waitingTime=" + waitingTime +
                '}';
    }
}
