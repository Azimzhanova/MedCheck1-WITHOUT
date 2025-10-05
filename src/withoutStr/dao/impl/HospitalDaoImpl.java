package withoutStr.dao.impl;

import withoutStr.dao.HospitalDoa;
import withoutStr.db.Database;
import withoutStr.models.Hospital;
import withoutStr.models.Patient;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HospitalDaoImpl implements HospitalDoa {
    @Override
    public String addHospital(Hospital hospital) {
        Database.hospitals.add(hospital);
        return "Success added!";
    }

    @Override
    public Hospital findHospitalById(Long id) {
        for (Hospital hospital : Database.hospitals) {
            if (hospital.getId().equals(id))
                return hospital;
        }
        return null;
    }

    @Override
    public List<Hospital> getAllHospital() {
        return Database.hospitals;
    }

    @Override
    public List<Patient> getAllPatientFromHospital(Long id) {
        for (Hospital hospital : Database.hospitals) {
            if (hospital.getId().equals(id)){
                return hospital.getPatients();
            }
        }
        return null;
    }

    @Override
    public String deleteHospitalById(Long id) {
        try {
            for (int i = 0; i < Database.hospitals.size(); i++) {
                if (Database.hospitals.get(i).getId().equals(id)) {
                    Database.hospitals.remove(i);
                    return "Hospital success delete!";
                }
            }
            return "Hospital by id " + id + " not found!";
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public Map<String, Hospital> getAllHospitalByAddress(String address) {
        Map<String, Hospital> res = new HashMap<>();
        for (Hospital hospital : Database.hospitals) {
            if (hospital.getAddress().equals(address)){
                res.put(hospital.getHospitalName(), hospital);
            }
        }
        return res;
    }
}
