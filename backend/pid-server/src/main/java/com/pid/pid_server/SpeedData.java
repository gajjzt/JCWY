package com.pid.pid_server;
public class SpeedData {
     public static volatile double currentSpeed = 0;

     public static volatile double pidOutput = 0;

     public static volatile double targetSpeed = 1500;

     public static volatile long lastUpdateTime = 
     System.currentTimeMillis();
}


