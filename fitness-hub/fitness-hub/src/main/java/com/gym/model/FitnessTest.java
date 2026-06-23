package com.gym.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class FitnessTest {
    private Integer id;
    private Integer memberId;
    private Integer coachId;
    private LocalDate testDate;
    private Integer pushUps;
    private Integer sitUps;
    private String mileTime;
    private BigDecimal flexibilityCm;
    private String notes;
    private LocalDateTime createdAt;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getMemberId() { return memberId; }
    public void setMemberId(Integer memberId) { this.memberId = memberId; }

    public Integer getCoachId() { return coachId; }
    public void setCoachId(Integer coachId) { this.coachId = coachId; }

    public LocalDate getTestDate() { return testDate; }
    public void setTestDate(LocalDate testDate) { this.testDate = testDate; }

    public Integer getPushUps() { return pushUps; }
    public void setPushUps(Integer pushUps) { this.pushUps = pushUps; }

    public Integer getSitUps() { return sitUps; }
    public void setSitUps(Integer sitUps) { this.sitUps = sitUps; }

    public String getMileTime() { return mileTime; }
    public void setMileTime(String mileTime) { this.mileTime = mileTime; }

    public BigDecimal getFlexibilityCm() { return flexibilityCm; }
    public void setFlexibilityCm(BigDecimal flexibilityCm) { this.flexibilityCm = flexibilityCm; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return "FitnessTest{" +
                "id=" + id +
                ", memberId=" + memberId +
                ", coachId=" + coachId +
                ", testDate=" + testDate +
                '}';
    }
}