package com.recruitpro.repository;

import com.recruitpro.entity.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CandidateRepository extends JpaRepository<Candidate, Integer> {
    // Có thể thêm method kiểm tra email đã tồn tại chưa
    boolean existsByEmail(String email);
}