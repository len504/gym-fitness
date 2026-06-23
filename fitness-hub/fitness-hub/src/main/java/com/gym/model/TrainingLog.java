package com.gym.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class TrainingLog {
    private Integer id;
    private Integer memberId;
    private LocalDate logDate;
    private String exerciseName;
    private Integer setsCompleted;
    private Integer repsCompleted;
    private BigDecimal weightUsed;
    private Integer durationMinutes;
    private BigDecimal caloriesBurned;
    private String feelings;
    private LocalDateTime createdAt;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getMemberId() { return memberId; }
    public void setMemberId(Integer memberId) { this.memberId = memberId; }

    public LocalDate getLogDate() { return logDate; }
    public void setLogDate(LocalDate logDate) { this.logDate = logDate; }

    public String getExerciseName() { return exerciseName; }
    public void setExerciseName(String exerciseName) { this.exerciseName = exerciseName; }

    public Integer getSetsCompleted() { return setsCompleted; }
    public void setSetsCompleted(Integer setsCompleted) { this.setsCompleted = setsCompleted; }

    public Integer getRepsCompleted() { return repsCompleted; }
    public void setRepsCompleted(Integer repsCompleted) { this.repsCompleted = repsCompleted; }

    public BigDecimal getWeightUsed() { return weightUsed; }
    public void setWeightUsed(BigDecimal weightUsed) { this.weightUsed = weightUsed; }

    public Integer getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(Integer durationMinutes) { this.durationMinutes = durationMinutes; }

    public BigDecimal getCaloriesBurned() { return caloriesBurned; }
    public void setCaloriesBurned(BigDecimal caloriesBurned) { this.caloriesBurned = caloriesBurned; }

    public String getFeelings() { return feelings; }
    public void setFeelings(String feelings) { this.feelings = feelings; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return "TrainingLog{" +
                "id=" + id +
                ", memberId=" + memberId +
                ", logDate=" + logDate +
                ", exerciseName='" + exerciseName + '\'' +
                '}';
    }
}