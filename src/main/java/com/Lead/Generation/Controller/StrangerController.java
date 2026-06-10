package com.Lead.Generation.Controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Lead.Generation.Model.Stranger;
import com.Lead.Generation.ServiceImplementation.StrangerServiceImplementation;

@RestController
@RequestMapping("/api/leads")
public class StrangerController {

    private StrangerServiceImplementation strangerServiceImpl;

    public StrangerController(StrangerServiceImplementation strangerServiceImpl) {
        this.strangerServiceImpl = strangerServiceImpl;
    }

    @PostMapping
    public ResponseEntity<Stranger> addLead(@RequestBody Stranger stranger) {
        Stranger saved = strangerServiceImpl.createLead(stranger);
        URI location = URI.create("/api/leads/" + saved.getId());
        return ResponseEntity.status(HttpStatus.OK).header("Location", location.toString()).body(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Stranger> searchStrangerById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(strangerServiceImpl.fetchLeadById(id));
    }

    @GetMapping
    public ResponseEntity<List<Stranger>> searchAllStrangers() {
        return ResponseEntity.ok(strangerServiceImpl.fetchAllLead());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Stranger> partialUpdate(@RequestBody Stranger stranger, @PathVariable Long id) {
        return ResponseEntity.ok(strangerServiceImpl.partialUpdateLead(stranger, id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Stranger> fullUpdate(@RequestBody Stranger stranger, @PathVariable Long id) {
        return ResponseEntity.ok(strangerServiceImpl.fullUpdateLead(stranger, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStranger(@PathVariable Long id) {
        strangerServiceImpl.deleteLead(id);
        return ResponseEntity.noContent().build();
    }
}
