package controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import model.Hostel;
import service.HostelService;

@RestController
@RequestMapping("/hostel")
public class HostelController {

    @Autowired
    private HostelService service;

    @PostMapping("/add")
    public Hostel addHostel(@RequestBody Hostel h) {
        return service.addHostel(h);
    }

    @PutMapping("/update")
    public Hostel updateHostel(@RequestBody Hostel h) {
        return service.updateHostel(h);
    }
}