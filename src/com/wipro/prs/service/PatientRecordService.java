package com.wipro.prs.service;

import com.wipro.prs.entity.Patient;
import com.wipro.prs.entity.Prescription;
import com.wipro.prs.entity.VisitRecord;
import com.wipro.prs.util.PatientNotFoundException;
import com.wipro.prs.util.InvalidMedicalRecordException;
import com.wipro.prs.util.VisitNotFoundException;

import java.util.ArrayList;


public class PatientRecordService {


    private ArrayList<Patient> patients;
    private ArrayList<VisitRecord> visits;
    private ArrayList<Prescription> prescriptions;


    public PatientRecordService(ArrayList<Patient> patients, ArrayList<VisitRecord> visits, ArrayList<Prescription> prescriptions) {
        //super();
        this.patients = patients;
        this.visits = visits;
        this.prescriptions = prescriptions;
    }


    //Used
    public void addPatient(Patient p) {
        for (Patient i : patients) {
            if (i.getPatientId().equals(p.getPatientId())) {
                throw new RuntimeException("Patient Already Exist");
            }
        }
        patients.add(p);
    }



    //Used
    public Patient findPatient(String patientId) throws PatientNotFoundException {

        for (Patient i : patients) {
            if (i.getPatientId().equals(patientId)) {
                return i;
            }
        }
        throw new PatientNotFoundException("Patient Id not Found" + patientId);
    }



    //Used
    public void addVisitRecord(VisitRecord vr) throws PatientNotFoundException, InvalidMedicalRecordException {
        findPatient(vr.getPatientId());

        if (vr.getVisitDate() == null || vr.getDiagnosis() == null) {
            throw new InvalidMedicalRecordException("VisitId not found");
        }
        visits.add(vr);
    }


    //Used
    public VisitRecord findVisit(String visitId) throws VisitNotFoundException {
        for (VisitRecord i : visits) {
            if (i.getVisitId().equals(visitId)) {
                return i;
            }
        }

        throw new VisitNotFoundException("VisitId Not Found ");
    }



    //Used
    public void addPrescription(Prescription pr) throws InvalidMedicalRecordException,VisitNotFoundException{
        findVisit(pr.getVisitId());

        if (pr.getMedicineName() == null ||
                pr.getMedicineName().isEmpty() ||
                pr.getDosage() == null ||
                pr.getDosage().isEmpty() ||
                pr.getDurationDays() <= 0) {

            throw new InvalidMedicalRecordException("Invalid Prescription Records");
        }

        prescriptions.add(pr);

    }


    //Used
    public ArrayList<Prescription> getPrescriptionsForVisit(String visitId) throws VisitNotFoundException {
        findVisit(visitId);
        ArrayList<Prescription> m = new ArrayList<>();

        for (Prescription i : prescriptions) {
            if (i.getVisitId().equals(visitId)) {
                m.add(i);
            }
        }
        return m;
    }


    //Used
    public ArrayList<VisitRecord> getVisitHistory(String patientId) throws PatientNotFoundException {
        findPatient(patientId);

        ArrayList<VisitRecord> n = new ArrayList<>();

        for (VisitRecord i : visits) {
            if (i.getPatientId().equals(patientId)) {
                n.add(i);
            }
        }

        return n;
    }


    //Used
    public String generatePatientSummary(String patientId) {

        try {

            Patient p = findPatient(patientId);
            ArrayList<VisitRecord> v = getVisitHistory(patientId);

            int visitcount = v.size();
            String last = v.get(visitcount - 1).getDiagnosis();

            int totalpre = 0;
            for (VisitRecord r : v) {
                totalpre += getPrescriptionsForVisit(r.getVisitId()).size();
            }

            return "Patient Id : " + p.getPatientId() + "\n" +
                    "Name : " + p.getName() + "\n" +
                    "Age : " + p.getAge() + "\n" +
                    "Gender : " + p.getGender() + "\n" +
                    "Visit Count : " + visitcount + "\n" +
                    "Last Diagnosis : " + last + "\n" +
                    "Total Prescriptions : " + totalpre + "\n";

        } catch (Exception e) {
            return "Error Summary";
        }
    }
}

