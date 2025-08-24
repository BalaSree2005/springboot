package com.example.counseling.service;

import com.example.counseling.model.*;
import com.example.counseling.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepo;

    public Appointment bookAppointment(Student student, Counselor counselor, LocalDateTime time) {
        Appointment a = new Appointment(null, time, false, "", student, counselor);
        return appointmentRepo.save(a);
    }


    public List<Appointment> getAppointmentsForStudent(Long studentId) {
        return appointmentRepo.findByStudentId(studentId);
    }

    public List<Appointment> getAppointmentsForCounselor(Long counselorId) {
        return appointmentRepo.findByCounselorId(counselorId);
    }

    public void cancelAppointment(Long id) {
        appointmentRepo.deleteById(id);
    }

    public void confirmAppointment(Long id) {
        appointmentRepo.findById(id).ifPresent(a -> {
            a.setConfirmed(true);
            appointmentRepo.save(a);
        });
    }

    public void updateNotes(Long id, String notes) {
        appointmentRepo.findById(id).ifPresent(a -> {
            a.setNotes(notes);
            appointmentRepo.save(a);
        });
    }
}
