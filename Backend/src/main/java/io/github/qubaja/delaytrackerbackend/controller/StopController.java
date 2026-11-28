package io.github.qubaja.delaytrackerbackend.controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import io.github.qubaja.delaytrackerbackend.model.Stop;
import io.github.qubaja.delaytrackerbackend.service.StopService;

@RestController
@RequestMapping("/api/stops")
public class StopController {
    private final StopService stopService;

    public StopController(StopService stopService) {
        this.stopService = stopService;
    }

    @GetMapping("")
    public List<Stop> getStops() {
        return stopService.getAllStops();
    }

    @GetMapping("/{gtfsStopId}")
    public Stop findByGtfsid(@PathVariable String gtfsStopId) {
        return stopService.getStopByGtfsId(gtfsStopId);

    }

    @GetMapping("/search")
    public List<Stop> findByName(@RequestParam String name) {
        return stopService.searchStopsByName(name);
    }
}
