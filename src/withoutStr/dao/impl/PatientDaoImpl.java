package withoutStr.dao.impl;

import withoutStr.dao.GenericDao;
import withoutStr.dao.PatientDao;
import withoutStr.db.Database;
import withoutStr.models.Hospital;
import withoutStr.models.Patient;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PatientDaoImpl implements PatientDao, GenericDao<Patient> {
    @Override
    public String addPatientsToHospital(Long hospitalId, List<Patient> patients) {
        try {
            for (Hospital hospital : Database.hospitals) {
                if (hospital.getId().equals(hospitalId)) {
                    for (Patient patient : patients) {
                        hospital.getPatients().add(patient);
                    }
                    return patients.size() + " patient(s) successfully added to hospital '" + hospital.getHospitalName() + "'";
                }
            }
            return "Hospital with id " + hospitalId + " not found!";
        } catch (Exception e) {
            return "Error adding patients: " + e.getMessage();
        }
    }

    @Override
    public List<Patient> getAllPatientsFromHospital(Long hospitalId) {
        for (Hospital hospital : Database.hospitals) {
            if (hospital.getId().equals(hospitalId)) {
                return hospital.getPatients();
            }
        }
        return new ArrayList<>();
    }

    @Override
    public Patient getPatientById(Long patientId) {
        for (Hospital hospital : Database.hospitals) {
            for (Patient patient : hospital.getPatients()) {
                if (patient.getId().equals(patientId)) {
                    return patient;
                }
            }
        }
        return null;
    }

    @Override
    public Map<Integer, List<Patient>> getPatientByAge() {
        Map<Integer, List<Patient>> patientMap = new HashMap<>();
        try {
            for (Hospital hospital : Database.hospitals) {
                for (Patient patient : hospital.getPatients()) {
                    int age = patient.getAge();
                    if (!patientMap.containsKey(age)) {
                        List<Patient> list = new ArrayList<>();
                        list.add(patient);
                        patientMap.put(age, list);
                    } else {
                        patientMap.get(age).add(patient);
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error grouping patients by age: " + e.getMessage());
        }
        return patientMap;
    }

    @Override
    public List<Patient> sortPatientsByAge(String ascOrDesc) {
        List<Patient> patients = new ArrayList<>();

        for (Hospital hospital : Database.hospitals) {
            patients.addAll(hospital.getPatients());
        }

        patients.sort((p1, p2) -> {
            if ("asc".equalsIgnoreCase(ascOrDesc)) {
                return p1.getAge() - p2.getAge();
            } else if ("desc".equalsIgnoreCase(ascOrDesc)) {
                return p2.getAge() - p1.getAge();
            } else {
                return 0;
            }
        });

        if (!"asc".equalsIgnoreCase(ascOrDesc) && !"desc".equalsIgnoreCase(ascOrDesc)) {
            System.out.println("Incorrect value! Use 'asc' or 'desc'");
        }

        return patients;
    }

    @Override
    public String add(Long hospitalId, Patient patient) {
        for (Hospital hospital : Database.hospitals) {
            if (hospital.getId().equals(hospitalId)) {
                hospital.getPatients().add(patient);
                return "Patient successfully added to hospital '" + hospital.getHospitalName() + "'";
            }
        }
        return "Hospital with id " + hospitalId + " not found!";
    }

    @Override
    public void removeById(Long patientId) {
        boolean deleted = false;
        for (Hospital hospital : Database.hospitals) {
            List<Patient> patients = hospital.getPatients();
            for (int i = 0; i < patients.size(); i++) {
                if (patients.get(i).getId().equals(patientId)) {
                    patients.remove(i);
                    deleted = true;
                    break;
                }
            }
        }
        if (deleted) System.out.println("Patient with id " + patientId + " successfully deleted!");
        else System.out.println("Patient with id " + patientId + " not found!");
    }

    @Override
    public String updateById(Long patientId, Patient newPatient) {
        for (Hospital hospital : Database.hospitals) {
            for (Patient patient : hospital.getPatients()) {
                if (patient.getId().equals(patientId)) {
                    patient.setFirstName(newPatient.getFirstName());
                    patient.setLastName(newPatient.getLastName());
                    patient.setAge(newPatient.getAge());
                    patient.setGender(newPatient.getGender());
                    return "Patient information successfully updated!";
                }
            }
        }
        return "Patient with id " + patientId + " not found!";
    }
}
