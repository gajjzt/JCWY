package com.pid.pid_server;

import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
public class DataController {

    @GetMapping("/api/data")
public MotorData getData() {

    double target = SpeedData.targetSpeed;

    long now =
            System.currentTimeMillis();

    boolean online =
            now - SpeedData.lastUpdateTime <= 3000;

    double speed;

    if(!online)
    {
        speed = 0;
    }
    else
    {
        speed = SpeedData.currentSpeed;
    }

    double error =
            target - speed;

    double u =
            SpeedData.pidOutput;

    return new MotorData(
            speed,
            target,
            error,
            u,
            online,
            now
    );
}

    @PostMapping("/api/target")
    public MotorData setTarget(
            @RequestBody TargetRequest request) {

        SpeedData.targetSpeed =
                Math.max(0, request.getTarget());

        return getData();
    }

    @PostMapping("/uploadSpeed")
    public void uploadSpeed(
            @RequestBody SpeedRequest request) {

        SpeedData.currentSpeed =
                request.getSpeed();

        SpeedData.pidOutput = request.getPid();
        SpeedData.lastUpdateTime = System.currentTimeMillis();

        System.out.println(
                "收到速度: "
                + request.getSpeed()
        );
    }

    public static class TargetRequest {

        private double target;

        public double getTarget() {
            return target;
        }

        public void setTarget(double target) {
            this.target = target;
        }
    }
}
