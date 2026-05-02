package service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import model.Hostel;
import repository.HostelRepository;

@Service
public class HostelService {

    @Autowired
    private HostelRepository repo;

    public Hostel addHostel(Hostel h) {
        return repo.save(h);
    }

    public Hostel updateHostel(Hostel h) {
        return repo.save(h);
    }
}