package com.pid.pid_server;

public class MotorData {

    private double speed;
    private double target;
    private double error;
    private double u;
    private boolean online;
    private long timestamp;

    public MotorData(
            double speed,
            double target,
            double error,
            double u,
            boolean online,
            long timestamp) {

        this.speed = speed;
        this.target = target;
        this.error = error;
        this.u = u;
        this.online = online;
        this.timestamp = timestamp;
    }

    public double getSpeed() {
        return speed;
    }

    public double getTarget() {
        return target;
    }

    public double getError() {
        return error;
    }

    public double getU() {
        return u;
    }

    public boolean isOnline() {
        return online;
    }

    public long getTimestamp() {
        return timestamp;
    }
}
