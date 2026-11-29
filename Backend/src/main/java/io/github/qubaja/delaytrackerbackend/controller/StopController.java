package io.github.qubaja.delaytrackerbackend.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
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
    public Page<Stop> getStops(
            @PageableDefault(size = 25, sort = { "id", "name" }, direction = Sort.Direction.DESC) Pageable pageable) {
        return stopService.getAllStops(pageable);
    }

    @GetMapping("/{gtfsStopId}")
    public Stop findByGtfsid(@PathVariable String gtfsStopId) {
        return stopService.getStopByGtfsId(gtfsStopId);

    }

    @GetMapping("/search")
    public Page<Stop> findByName(@RequestParam String name,
            @PageableDefault(size = 25, sort = { "id", "name" }, direction = Sort.Direction.DESC) Pageable pageable) {
        return stopService.searchStopsByName(name, pageable);
    }
}
