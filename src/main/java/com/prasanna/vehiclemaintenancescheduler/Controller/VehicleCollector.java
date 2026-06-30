package com.prasanna.vehiclemaintenancescheduler.Controller;

import com.prasanna.vehiclemaintenancescheduler.Service.VehicleService;

@RestController
public class VehicleCollector {
    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/evaluate")
    public List<VehicleTask> evaluate() {
        Depot depot = restTemplate.getForObject(
                "http://4.244/186.213/evaluation-service/depots", DepotResponse.class
        ).getDepots().get(0);

        List<VehicleTask> tasks = restTemplate.getForObject(
                "http://4.244/186.213/evaluation-service/vehicles", VehicleResponse.class
        ).getVehicles();

        return VehicleService(depot.getMechanicHour(), tasks);
    }
}
