package com.recruitpro.service.impl;

import com.recruitpro.dto.CandidateCreateDTO;
import com.recruitpro.dto.CandidateUpdateDTO;
import com.recruitpro.entity.Candidate;
import com.recruitpro.repository.CandidateRepository;
import com.recruitpro.service.CandidateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CandidateServiceImpl implements CandidateService {

    @Autowired
    private CandidateRepository candidateRepository;

    @Override
    public Candidate createCandidate(CandidateCreateDTO dto) {
        if (candidateRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email đã được đăng ký!");
        }

        Candidate candidate = new Candidate();
        candidate.setFullName(dto.getFullName());
        candidate.setEmail(dto.getEmail());
        candidate.setAge(dto.getAge());
        candidate.setYearsOfExperience(dto.getYearsOfExperience());

        return candidateRepository.save(candidate);
    }

    // ========== THÊM METHOD CẬP NHẬT ==========
    @Override
    public Candidate updateCandidate(Integer id, CandidateUpdateDTO dto) {
        // Tìm ứng viên theo id, nếu không có thì ném exception
        Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy ứng viên với id: " + id));

        // Cập nhật thông tin
        candidate.setAddress(dto.getAddress());
        candidate.setBio(dto.getBio());

        // Lưu lại
        return candidateRepository.save(candidate);
    }
    // ===========================================
}