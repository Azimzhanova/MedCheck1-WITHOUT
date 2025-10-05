package withoutStr.dao.impl;

import withoutStr.dao.DepartmentDao;
import withoutStr.db.Database;
import withoutStr.models.Department;
import withoutStr.models.Hospital;

import java.util.ArrayList;
import java.util.List;

public class DepartmentDaoImpl implements DepartmentDao {
    @Override
    public List<Department> getAllDepartmentByHospital(Long id) {
        try {
            for (Hospital hospital : Database.hospitals) {
                if (hospital.getId().equals(id)) {
                    return hospital.getDepartments();
                }
            }
            System.out.println("Hospital with id " + id + " not found!");
        } catch (Exception e) {
            System.out.println("Error getting departments: " + e.getMessage());
        }
        return new ArrayList<>();
    }


    @Override
    public Department findDepartmentByName(String name) {
        try {
            for (Hospital hospital : Database.hospitals) {
                for (Department department : hospital.getDepartments()){
                    if (department.getDepartmentName().equals(name)){
                        return department;
                    }
                }
            }
            System.out.println("Department with name " + name + " not fount!");
        }catch (Exception e){
            System.out.println("Error finding department: " + e.getMessage());
        }
        return null;
    }

    @Override
    public String add(Long hospitalId, Department department) {
        try {
            for (Hospital hospital : Database.hospitals) {
                if (hospital.getId().equals(hospitalId)){
                    hospital.getDepartments().add(department);
                    return "Department successfully added to hospital " + hospital.getHospitalName();
                }
            }
            return "Hospital with id " + hospitalId + " not found!";
        }catch (Exception e){
            return "Error adding department: " + e.getMessage();
        }

    }

    @Override
    public void removeById(Long id) {
        try {
            boolean isDeleted = false;
            for (Hospital hospital : Database.hospitals) {
                List<Department> departments = hospital.getDepartments();
                for (int i = 0; i < departments.size(); i++) {
                    if (departments.get(i).getId().equals(id)){
                        departments.remove(i);
                        isDeleted = true;
                        break;
                    }
                }
            }
            if (isDeleted) {
                System.out.println("Department successfully deleted!");
            }else {
                System.out.println("Department with id " + id + " not fount!");
            }
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public String updateById(Long id, Department newDepartment) {
        try {
            boolean updated = false;
            for (Hospital hospital : Database.hospitals) {
                for (Department department1 : hospital.getDepartments()) {
                    if (department1.getId().equals(id)){
                        department1.setDepartmentName(newDepartment.getDepartmentName());
                        updated = true;
                    }
                }
            }
            if (updated) return "Department information successfully updated!";
            return "Department with id " + id + " not found!";
        }catch (Exception e){
            return e.getMessage();
        }
    }
}
