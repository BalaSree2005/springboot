package com.example.counseling.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime time;

    private boolean confirmed;

    private String notes; // Used for counselor/student notes

    @ManyToOne
    private Student student;

    @ManyToOne
    private Counselor counselor;

    // === Constructors ===
    public Appointment() {
    }

    public Appointment(Long id, LocalDateTime time, boolean confirmed, String notes, Student student, Counselor counselor) {
        this.id = id;
        this.time = time;
        this.confirmed = confirmed;
        this.notes = notes;
        this.student = student;
        this.counselor = counselor;
    }

    // === Getters and Setters ===
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    public void setConfirmed(boolean confirmed) {
        this.confirmed = confirmed;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Counselor getCounselor() {
        return counselor;
    }

    public void setCounselor(Counselor counselor) {
        this.counselor = counselor;
    }
}
