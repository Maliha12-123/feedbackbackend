package com.example.feedbackformspark.model;

import javax.persistence.*; // ✅ Spring Boot 2.x uses javax, not jakarta

@Entity
@Table(name = "feedback")
public class Feedback2 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String staffName;

    @Column(nullable = false)
    private String staffId;

    private int hygiene;
    private int expertise;
    private int ambiance;
    private int professionalism;
    private int service;
    private int behavior;
    private int communication;

    @Column(length = 1000)
    private String comments;

    // === Getters & Setters ===
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getStaffName() {
        return staffName;
    }
    public void setStaffName(String staffName) {
        this.staffName = staffName;
    }

    public String getStaffId() {
        return staffId;
    }
    public void setStaffId(String staffId) {
        this.staffId = staffId;
    }

    public int getHygiene() {
        return hygiene;
    }
    public void setHygiene(int hygiene) {
        this.hygiene = hygiene;
    }

    public int getExpertise() {
        return expertise;
    }
    public void setExpertise(int expertise) {
        this.expertise = expertise;
    }

    public int getAmbiance() {
        return ambiance;
    }
    public void setAmbiance(int ambiance) {
        this.ambiance = ambiance;
    }

    public int getProfessionalism() {
        return professionalism;
    }
    public void setProfessionalism(int professionalism) {
        this.professionalism = professionalism;
    }

    public int getService() {
        return service;
    }
    public void setService(int service) {
        this.service = service;
    }

    public int getBehavior() {
        return behavior;
    }
    public void setBehavior(int behavior) {
        this.behavior = behavior;
    }

    public int getCommunication() {
        return communication;
    }
    public void setCommunication(int communication) {
        this.communication = communication;
    }

    public String getComments() {
        return comments;
    }
    public void setComments(String comments) {
        this.comments = comments;
    }
}
