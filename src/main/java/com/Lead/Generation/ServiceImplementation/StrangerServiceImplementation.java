package com.Lead.Generation.ServiceImplementation;

import java.util.List;
import org.springframework.stereotype.Service;

import com.Lead.Generation.Exceptions.DuplicateStrangerException;
import com.Lead.Generation.Exceptions.StrangerNotFoundException;
import com.Lead.Generation.Model.Stranger;
import com.Lead.Generation.Repository.StrangerRepository;
import com.Lead.Generation.Service.StrangerService;

import jakarta.transaction.Transactional;

@Service
public class StrangerServiceImplementation implements StrangerService {
    private StrangerRepository strangerRepo;

    public StrangerServiceImplementation(StrangerRepository strangerRepo) {
        this.strangerRepo = strangerRepo;
    }

    @Transactional
    public Stranger createLead(Stranger stranger) {
        boolean exists = strangerRepo.existsByEmail(stranger.getEmail());
        if (stranger.getId() != null) {
            throw new IllegalArgumentException("ID is not required for a new to be added Lead.");
        } else if (exists) {
            throw new DuplicateStrangerException(stranger.getEmail());
        } else {
            return strangerRepo.save(stranger);
        }
    }

    public Stranger fetchLeadById(Long id) {
        return strangerRepo.findById(id).orElseThrow(() -> new StrangerNotFoundException(id));
    }

    public List<Stranger> fetchAllLead() {
        return strangerRepo.findAll();
    }

    @Transactional
    public Stranger partialUpdateLead(Stranger stranger, Long id) {
        return strangerRepo.findById(id).map(obtained -> {
            strangerRepo.existsByEmail(stranger.getEmail());
            if (stranger.getEmail() != null && !obtained.getEmail().equals(stranger.getEmail())) {
                if (strangerRepo.existsByEmail(stranger.getEmail())) {
                    throw new DuplicateStrangerException(stranger.getEmail());
                }
            }

            if (stranger.getName() != null)
                obtained.setName(stranger.getName());
            if (obtained.getEmail() != null)
                obtained.setEmail(stranger.getEmail());
            if (stranger.getPhone() != null)
                obtained.setPhone(stranger.getPhone());

            return strangerRepo.save(obtained);
        }).orElseThrow(() -> new StrangerNotFoundException(id));
    }

    @Transactional
    public Stranger fullUpdateLead(Stranger stranger, Long id) {
        return strangerRepo.findById(id).map(obtained -> {
            if (stranger.getEmail() != null && !obtained.getEmail().equals(stranger.getEmail())) {
                if (strangerRepo.existsByEmail(stranger.getEmail())) {
                    throw new DuplicateStrangerException(stranger.getEmail());
                }
            }

            obtained.setName(stranger.getName());
            obtained.setEmail(stranger.getEmail());
            obtained.setPhone(stranger.getPhone());

            return strangerRepo.save(obtained);
        }).orElseThrow(() -> new StrangerNotFoundException(id));
    }

    @Transactional
    public void deleteLead(Long id) {
        if (!strangerRepo.existsById(id)) {
            throw new StrangerNotFoundException(id);
        }
        strangerRepo.deleteById(id);
    }
}
