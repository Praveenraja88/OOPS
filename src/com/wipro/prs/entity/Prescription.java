package com.wipro.prs.entity;

public class Prescription {

    private String prescriptionId;
    private String visitId;
    private String medicineName;
    private String dosage;
    private int durationDays;

    public Prescription(String pid,String vid,String medicine,String dosage,int duration){
        this.prescriptionId = pid;
        this.visitId = vid;
        this.medicineName = medicine;
        this.dosage = dosage;
        this.durationDays = duration;
    }



    public String getPrescriptionId() {
        return prescriptionId;
    }

    public void setPrescriptionId(String prescriptionId) {
        this.prescriptionId = prescriptionId;
    }

    public String getVisitId() {
        return visitId;
    }

    public void setVisitId(String visitId) {
        this.visitId = visitId;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public String getDosage() {
        return dosage;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    public int getDurationDays() {
        return durationDays;
    }

    public void setDurationDays(int durationDays) {
        this.durationDays = durationDays;
    }

}
