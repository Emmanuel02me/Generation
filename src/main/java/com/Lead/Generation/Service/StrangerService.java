package com.Lead.Generation.Service;

import java.util.List;

import com.Lead.Generation.Model.Stranger;

public interface StrangerService {
    Stranger createLead(Stranger stranger);

    Stranger fetchLeadById(Long id);

    List<Stranger> fetchAllLead();

    Stranger partialUpdateLead(Stranger stranger, Long id);

    Stranger fullUpdateLead(Stranger stranger, Long id);

    void deleteLead(Long id);
}
