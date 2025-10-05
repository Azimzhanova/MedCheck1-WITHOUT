package withoutStr;

import withoutStr.db.GenId;
import withoutStr.enums.Gender;
import withoutStr.models.Department;
import withoutStr.models.Doctor;
import withoutStr.models.Hospital;
import withoutStr.models.Patient;
import withoutStr.service.DepartmentService;
import withoutStr.service.DoctorService;
import withoutStr.service.HospitalService;
import withoutStr.service.PatientService;
import withoutStr.service.impl.DepartmentServiceImpl;
import withoutStr.service.impl.DoctorServiceImpl;
import withoutStr.service.impl.HospitalServiceImpl;
import withoutStr.service.impl.PatientServiceImpl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        /// 1)  Оорукана тууралу бир программа жазыныз.
        /// Dao жана Service менен иштешкиле (ар бир класстын dao жана service interface'тери жана ошол interface'ти implements класстары болуш керек).
        /// Database деген класс ачып, ичинде бардык маалыматтарды сактаган маалымат структурасы болсун(List<Hospital> hospitals).

        /// 2) Класстар:
        ///        * Hospital (Long id, String hospitalName, String address, List<Department> departments, List<Doctor> doctors, List<Patient> patients),
        ///        * Department (Long id, String departmentName, List<Doctor> doctors),
        ///        * Doctor (Long id, String firstName, String lastName, Gender gender, int experienceYear),
        ///        * Patient (Long id, String firstName, String lastName, int age, Gender gender);3) Gender enum.
        ///
        /// 3) HospitalService :
        ///              String addHospital(Hospital hospital);
        ///              Hospital findHospitalById(Long id);
        ///              List<Hospital> getAllHospital();
        ///              List<Patient> getAllPatientFromHospital(Long id);
        ///              String deleteHospitalById(Long id);
        ///              Map<String, Hospital> getAllHospitalByAddress(String address);

        ///  4) GenericService : (Departmet, Doctor , Patient)
        ///              String add(Long  hospitalId, T t);
        ///              void removeById(Long id);
        ///              String updateById(Long id, T t);
        ///
        ///   5) DepartmentService:
        ///            List<Department> getAllDepartmentByHospital(Long id);
        ///            Department findDepartmentByName(String name);
        ///
        ///    6) DoctorService:
        ///             Doctor findDoctorById(Long id);
        ///             // Department‘ти id менен табып, анан Doctor‘лорду листтеги айдилери менен табып анан ошол табылган Department'ге табылган Doctor'лорду кошуп коюнунуз
        ///             String assignDoctorToDepartment(Long departmentId, List<Long> doctorsId);
        ///             List<Doctor> getAllDoctorsByHospitalId(Long id);
        ///             List<Doctor> getAllDoctorsByDepartmentId(Long id);
        ///
        ///     7) PatientService:
        ///           String addPatientsToHospital(Long id,List<Patient> patients);
        ///           Patient getPatientById(Long id);
        ///           Map<Integer, Patient> getPatientByAge();
        ///           List<Patient> sortPatientsByAge(String ascOrDesc);

        Scanner sc = new Scanner(System.in);
        boolean isTrue = true;

        HospitalService hospitalService = new HospitalServiceImpl();
        DepartmentService departmentService = new DepartmentServiceImpl();
        DoctorService doctorService = new DoctorServiceImpl();
        PatientService patientService = new PatientServiceImpl();

        while (isTrue) {
            System.out.println("""
                    ================= MAIN MENU =================
                    1 -> Hospital Menu
                    2 -> Department Menu
                    3 -> Doctor Menu
                    4 -> Patient Menu
                    0 -> Exit
                    =============================================
                    """);

            int mainChoice = sc.nextInt();
            sc.nextLine();

            switch (mainChoice) {
                case 1 -> {                    /// Hospital
                    boolean hospitalLoop = true;
                    while (hospitalLoop) {
                        System.out.println("""
                                --------- Hospital Menu ---------
                                1 -> Add hospital
                                2 -> Find hospital by id
                                3 -> Show all hospitals
                                4 -> Show all patients from hospital
                                5 -> Delete hospital
                                6 -> Show all hospitals by address
                                0 -> Back
                                ---------------------------------
                                """);

                        int hChoice = sc.nextInt();
                        sc.nextLine();

                        switch (hChoice) {
                            case 1 -> {
                                System.out.println("Enter hospital name:");
                                String hName = sc.nextLine();
                                System.out.println("Enter hospital address:");
                                String hAddress = sc.nextLine();
                                Hospital hospital = new Hospital(
                                        GenId.genHospitalId(),
                                        hName,
                                        hAddress,
                                        new ArrayList<>(),
                                        new ArrayList<>(),
                                        new ArrayList<>()
                                );
                                System.out.println(hospitalService.addHospital(hospital));
                            }
                            case 2 -> {
                                System.out.println("Enter hospital id:");
                                Long id = sc.nextLong();
                                sc.nextLine();
                                System.out.println(hospitalService.findHospitalById(id));
                            }
                            case 3 -> System.out.println(hospitalService.getAllHospital());
                            case 4 -> {
                                System.out.println("Enter hospital id:");
                                Long id = sc.nextLong();
                                sc.nextLine();
                                System.out.println(hospitalService.getAllPatientFromHospital(id));
                            }
                            case 5 -> {
                                System.out.println("Enter hospital id:");
                                Long id = sc.nextLong();
                                sc.nextLine();
                                System.out.println(hospitalService.deleteHospitalById(id));
                            }
                            case 6 -> {
                                System.out.println("Enter address:");
                                String addr = sc.nextLine();
                                System.out.println(hospitalService.getAllHospitalByAddress(addr));
                            }
                            case 0 -> hospitalLoop = false;
                        }
                    }
                }

                case 2 -> {                        /// Department
                    boolean depLoop = true;
                    while (depLoop) {
                        System.out.println("""
                                --------- Department Menu ---------
                                1 -> Add department
                                2 -> Update department
                                3 -> Delete department
                                4 -> Show all departments from hospital
                                5 -> Find department by name
                                0 -> Back
                                -----------------------------------
                                """);

                        int dChoice = sc.nextInt();
                        sc.nextLine();

                        switch (dChoice) {
                            case 1 -> {
                                System.out.println("Enter hospital id:");
                                Long hId = sc.nextLong();
                                sc.nextLine();
                                System.out.println("Enter department name:");
                                String dName = sc.nextLine();
                                Department dep = new Department(GenId.genDepartmentId(), dName, new ArrayList<>());
                                System.out.println(departmentService.add(hId, dep));
                            }
                            case 2 -> {
                                System.out.println("Enter department id:");
                                Long id = sc.nextLong();
                                sc.nextLine();
                                System.out.println("Enter new department name:");
                                String newName = sc.nextLine();
                                Department dep = new Department(id, newName, new ArrayList<>());
                                System.out.println(departmentService.updateById(id, dep));
                            }
                            case 3 -> {
                                System.out.println("Enter department id:");
                                Long id = sc.nextLong();
                                sc.nextLine();
                                departmentService.removeById(id);
                            }
                            case 4 -> {
                                System.out.println("Enter hospital id:");
                                Long id = sc.nextLong();
                                sc.nextLine();
                                System.out.println(departmentService.getAllDepartmentByHospital(id));
                            }
                            case 5 -> {
                                System.out.println("Enter department name:");
                                String name = sc.nextLine();
                                System.out.println(departmentService.findDepartmentByName(name));
                            }
                            case 0 -> depLoop = false;
                        }
                    }
                }

                case 3 -> {                          /// Doctor
                    boolean docLoop = true;
                    while (docLoop) {
                        System.out.println("""
                                --------- Doctor Menu ---------
                                1 -> Add doctor
                                2 -> Update doctor
                                3 -> Delete doctor
                                4 -> Find doctor by id
                                5 -> Assign doctor to department
                                6 -> Show all doctors by hospital id
                                7 -> Show all doctors by department id
                                0 -> Back
                                --------------------------------
                                """);

                        int docChoice = sc.nextInt();
                        sc.nextLine();

                        switch (docChoice) {
                            case 1 -> {
                                System.out.println("Enter hospital id:");
                                Long hId = sc.nextLong();
                                sc.nextLine();
                                System.out.println("Enter first name:");
                                String fName = sc.nextLine();
                                System.out.println("Enter last name:");
                                String lName = sc.nextLine();
                                System.out.println("Enter gender (MALE/FEMALE):");
                                Gender gender = Gender.valueOf(sc.nextLine().toUpperCase());
                                System.out.println("Enter experience year:");
                                int exp = sc.nextInt();
                                sc.nextLine();
                                Doctor doc = new Doctor(GenId.genDoctorId(), fName, lName, gender, exp);
                                System.out.println(doctorService.add(hId, doc));
                            }
                            case 2 -> {
                                System.out.println("Enter doctor id:");
                                Long id = sc.nextLong();
                                sc.nextLine();
                                System.out.println("Enter new first name:");
                                String f = sc.nextLine();
                                System.out.println("Enter new last name:");
                                String l = sc.nextLine();
                                System.out.println("Enter gender (MALE/FEMALE):");
                                Gender g = Gender.valueOf(sc.nextLine().toUpperCase());
                                System.out.println("Enter new exp year:");
                                int exp = sc.nextInt();
                                sc.nextLine();
                                Doctor upd = new Doctor(id, f, l, g, exp);
                                System.out.println(doctorService.updateById(id, upd));
                            }
                            case 3 -> {
                                System.out.println("Enter doctor id:");
                                Long id = sc.nextLong();
                                sc.nextLine();
                                doctorService.removeById(id);
                            }
                            case 4 -> {
                                System.out.println("Enter doctor id:");
                                Long id = sc.nextLong();
                                sc.nextLine();
                                System.out.println(doctorService.findDoctorById(id));
                            }
                            case 5 -> {
                                System.out.println("Enter department id:");
                                Long depId = sc.nextLong();
                                sc.nextLine();
                                System.out.println("Enter doctors id (comma separated):");
                                String line = sc.nextLine();
                                List<Long> ids = Arrays.stream(line.split(","))
                                        .map(String::trim).map(Long::parseLong).toList();
                                System.out.println(doctorService.assignDoctorToDepartment(depId, ids));
                            }
                            case 6 -> {
                                System.out.println("Enter hospital id:");
                                Long id = sc.nextLong();
                                sc.nextLine();
                                System.out.println(doctorService.getAllDoctorsByHospitalId(id));
                            }
                            case 7 -> {
                                System.out.println("Enter department id:");
                                Long id = sc.nextLong();
                                sc.nextLine();
                                System.out.println(doctorService.getAllDoctorsByDepartmentId(id));
                            }
                            case 0 -> docLoop = false;
                        }
                    }
                }

                case 4 -> {                       /// Patient
                    boolean patLoop = true;
                    while (patLoop) {
                        System.out.println("""
                                --------- Patient Menu ---------
                                1 -> Add patients to hospital
                                2 -> Find patient by id
                                3 -> Find patient by age
                                4 -> Sort patients by age
                                0 -> Back
                                --------------------------------
                                """);

                        int pChoice = sc.nextInt();
                        sc.nextLine();

                        switch (pChoice) {
                            case 1 -> {
                                System.out.println("Enter hospital id:");
                                Long hId = sc.nextLong();
                                sc.nextLine();
                                System.out.println("Enter first name:");
                                String f = sc.nextLine();
                                System.out.println("Enter last name:");
                                String l = sc.nextLine();
                                System.out.println("Enter age:");
                                int age = sc.nextInt();
                                sc.nextLine();
                                System.out.println("Enter gender (MALE/FEMALE):");
                                Gender g = Gender.valueOf(sc.nextLine().toUpperCase());
                                Patient p = new Patient(GenId.genPatientId(), f, l, age, g);
                                List<Patient> list = new ArrayList<>();
                                list.add(p);
                                System.out.println(patientService.addPatientsToHospital(hId, list));
                            }
                            case 2 -> {
                                System.out.println("Enter patient id:");
                                Long id = sc.nextLong();
                                sc.nextLine();
                                System.out.println(patientService.getPatientById(id));
                            }
                            case 3 -> System.out.println(patientService.getPatientByAge());
                            case 4 -> {
                                System.out.println("Enter sort type (asc/desc):");
                                String type = sc.nextLine();
                                System.out.println(patientService.sortPatientsByAge(type));
                            }
                            case 0 -> patLoop = false;
                        }
                    }
                }

                case 0 -> {
                    System.out.println("DAVAY!");
                    isTrue = false;
                }
            }
        }

    }
}