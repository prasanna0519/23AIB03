package com.prasanna.vehiclemaintenancescheduler;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class VehicleMaintenanceSchedulerApplication {

    public static void main(String[] args) {
        SpringApplication.run(VehicleMaintenanceSchedulerApplication.class, args);
    }

}


list of vehicle req maintenance with each impact score and duration an dbugdet  and determine  the subset of  vehicle to service  to maximise  the total operational imapct  score wiht  avail bidget
depot ap1(get)
    http://4.244/186.213/evaluation-service/depots
       eg: {
            "depots":[
        {
            "ID":1,
        "MechanicHour":60
        }]
        }
http://4.244/186.213/evaluation-service/vehicles
eg:
        {
            vehicles:[
        {
            "TaskID":"3nfogo4j94ut92nivn2i4jgr9",
        "Duration":1,(in hours)
        "impact":5
        }]
        }