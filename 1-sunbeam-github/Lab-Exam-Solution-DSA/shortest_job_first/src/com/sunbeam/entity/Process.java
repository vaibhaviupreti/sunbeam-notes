package com.sunbeam.entity;

public class Process {
    private int pid;
    private String name;
    private int arrivalTime;
    private int cpuBurst;
    private int waitingTime;
    private int responseTime;

    public Process(int pid, String name, int arrivalTime, int cpuBurst) {
        this.pid = pid;
        this.name = name;
        this.arrivalTime = arrivalTime;
        this.cpuBurst = cpuBurst;
        this.waitingTime = 0;
        this.responseTime = 0;
    }

    public int getPid() { return pid; }
    public String getName() { return name; }
    public int getArrivalTime() { return arrivalTime; }
    public int getCpuBurst() { return cpuBurst; }

    public int getWaitingTime() { return waitingTime; }
    public int getResponseTime() { return responseTime; }

    public void setWaitingTime(int waitingTime) { this.waitingTime = waitingTime; }
    public void setResponseTime(int responseTime) { this.responseTime = responseTime; }

    @Override
    public String toString() {
        return "PID: " + pid + ", Name: " + name + 
               ", Arrival: " + arrivalTime +
               ", Burst: " + cpuBurst +
               ", Waiting: " + waitingTime +
               ", Response: " + responseTime;
    }
}
