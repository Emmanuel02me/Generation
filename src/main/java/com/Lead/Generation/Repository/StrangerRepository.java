package com.Lead.Generation.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Lead.Generation.Model.Stranger;

public interface StrangerRepository extends JpaRepository<Stranger, Long> {
    boolean existsByEmail(String email);
}
