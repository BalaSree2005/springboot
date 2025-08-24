package com.example.counseling.service;

import com.example.counseling.model.Counselor;
import com.example.counseling.repository.CounselorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CounselorService {

    @Autowired
    private CounselorRepository counselorRepository;

    public Counselor addCounselor(Counselor counselor) {
        return counselorRepository.save(counselor);
    }

    public List<Counselor> getAllCounselors() {
        return counselorRepository.findAll();
    }

    public Optional<Counselor> getCounselorById(Long id) {
        return counselorRepository.findById(id);
    }

    public Counselor updateCounselor(Long id, Counselor updatedCounselor) {
        return counselorRepository.findById(id).map(existing -> {
            existing.setName(updatedCounselor.getName());
            existing.setSpecialization(updatedCounselor.getSpecialization());
            return counselorRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Counselor not found"));
    }

    public void deleteCounselor(Long id) {
        counselorRepository.deleteById(id);
    }
}
