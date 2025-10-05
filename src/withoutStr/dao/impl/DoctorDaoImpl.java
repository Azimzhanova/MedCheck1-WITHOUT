package withoutStr.dao.impl;

import withoutStr.dao.DoctorDao;
import withoutStr.dao.GenericDao;
import withoutStr.db.Database;
import withoutStr.models.Department;
import withoutStr.models.Doctor;
import withoutStr.models.Hospital;

import java.util.ArrayList;
import java.util.List;

public class DoctorDaoImpl implements DoctorDao, GenericDao<Doctor> {
    @Override
    public Doctor findDoctorById(Long doctorId) {
        try {
            for (Hospital hospital : Database.hospitals) {
                for (Doctor doctor : hospital.getDoctors()) {
                    if (doctor.getId().equals(doctorId)) {
                        return doctor;
                    }
                }
                for (Department department : hospital.getDepartments()) {
                    for (Doctor doctor : department.getDoctors()) {
                        if (doctor.getId().equals(doctorId)) {
                            return doctor;
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error finding doctor: " + e.getMessage());
        }
        return null;
    }

    @Override
    public String assignDoctorToDepartment(Long departmentId, List<Long> doctorsId) {
        try {
            int addedCount = 0;
            for (Hospital hospital : Database.hospitals) {
                Department targetDepartment = null;
                for (Department department : hospital.getDepartments()) {
                    if (department.getId().equals(departmentId)) {
                        targetDepartment = department;
                        break;
                    }
                }
                if (targetDepartment != null) {
                    for (Long docId : doctorsId) {
                        Doctor doctor = findDoctorById(docId);
                        if (doctor != null && !targetDepartment.getDoctors().contains(doctor)) {
                            targetDepartment.getDoctors().add(doctor);
                            addedCount++;
                        }
                    }
                    return addedCount + " doctor(s) successfully assigned to department!";
                }
            }
            return "Department with id " + departmentId + " not found!";
        } catch (Exception e) {
            return "Error assigning doctors: " + e.getMessage();
        }
    }

    @Override
    public List<Doctor> getAllDoctorsByHospitalId(Long hospitalId) {
        try {
            for (Hospital hospital : Database.hospitals) {
                if (hospital.getId().equals(hospitalId)) {
                    return hospital.getDoctors();
                }
            }
        } catch (Exception e) {
            System.err.println("Error getting doctors by hospital: " + e.getMessage());
        }
        return new ArrayList<>();
    }

    @Override
    public List<Doctor> getAllDoctorsByDepartmentId(Long departmentId) {
        try {
            for (Hospital hospital : Database.hospitals) {
                for (Department department : hospital.getDepartments()) {
                    if (department.getId().equals(departmentId)) {
                        return department.getDoctors();
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error getting doctors by department: " + e.getMessage());
        }
        return new ArrayList<>();
    }

    @Override
    public String add(Long hospitalId, Doctor doctor) {
        try {
            for (Hospital hospital : Database.hospitals) {
                if (hospital.getId().equals(hospitalId)) {
                    hospital.getDoctors().add(doctor);
                    return "Doctor successfully added to hospital '" + hospital.getHospitalName() + "'";
                }
            }
            return "Hospital with id " + hospitalId + " not found!";
        } catch (Exception e) {
            return "Error adding doctor: " + e.getMessage();
        }
    }

    @Override
    public void removeById(Long doctorId) {
        try {
            boolean deleted = false;
            for (Hospital hospital : Database.hospitals) {

                List<Doctor> doctors = hospital.getDoctors();
                for (int i = 0; i < doctors.size(); i++) {
                    if (doctors.get(i).getId().equals(doctorId)) {
                        doctors.remove(i);
                        deleted = true;
                        break;
                    }
                }

                for (Department department : hospital.getDepartments()) {
                    List<Doctor> deptDoctors = department.getDoctors();
                    for (int i = 0; i < deptDoctors.size(); i++) {
                        if (deptDoctors.get(i).getId().equals(doctorId)) {
                            deptDoctors.remove(i);
                            deleted = true;
                            break;
                        }
                    }
                }
            }
            if (deleted) System.out.println("Doctor with id " + doctorId + " successfully removed!");
            else System.out.println("Doctor with id " + doctorId + " not found!");
        } catch (Exception e) {
            System.err.println("Error removing doctor: " + e.getMessage());
        }
    }

    @Override
    public String updateById(Long doctorId, Doctor newDoctor) {
        try {
            boolean updated = false;
            for (Hospital hospital : Database.hospitals) {
                for (Doctor doctor : hospital.getDoctors()) {
                    if (doctor.getId().equals(doctorId)) {
                        doctor.setFirstName(newDoctor.getFirstName());
                        doctor.setLastName(newDoctor.getLastName());
                        doctor.setGender(newDoctor.getGender());
                        doctor.setExperienceYear(newDoctor.getExperienceYear());
                        updated = true;
                    }
                }
                for (Department department : hospital.getDepartments()) {
                    for (Doctor doctor : department.getDoctors()) {
                        if (doctor.getId().equals(doctorId)) {
                            doctor.setFirstName(newDoctor.getFirstName());
                            doctor.setLastName(newDoctor.getLastName());
                            doctor.setGender(newDoctor.getGender());
                            doctor.setExperienceYear(newDoctor.getExperienceYear());
                            updated = true;
                        }
                    }
                }
            }
            if (updated) return "Doctor successfully updated!";
            return "Doctor with id " + doctorId + " not found!";
        } catch (Exception e) {
            return "Error updating doctor: " + e.getMessage();
        }
    }
}
