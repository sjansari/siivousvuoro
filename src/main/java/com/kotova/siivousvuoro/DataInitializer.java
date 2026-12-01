
package com.kotova.siivousvuoro;

import com.kotova.siivousvuoro.model.*;
import com.kotova.siivousvuoro.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.time.LocalTime;

@Component
public class DataInitializer implements CommandLineRunner {

    private final EmployeeRepository employeeRepository;
    private final ShiftRepository shiftRepository;

    public DataInitializer(EmployeeRepository employeeRepository,
                           ShiftRepository shiftRepository) {
        this.employeeRepository = employeeRepository;
        this.shiftRepository = shiftRepository;
    }

    @Override
    public void run(String... args) {

        if (employeeRepository.count() == 0) {
    Employee anna = new Employee("Anna Korhonen", "Cleaner");
    Employee sofia = new Employee("Sofia Virtanen", "Cleaner");
    Employee mikko = new Employee("Mikko Laine", "Team Leader");

    employeeRepository.save(anna);
    employeeRepository.save(sofia);
    employeeRepository.save(mikko);
}

        if (shiftRepository.count() == 0) {
            var employees = employeeRepository.findAll();

            Shift shift1 = new Shift();
            shift1.setDate(LocalDate.now().plusDays(1));
            shift1.setStartTime(LocalTime.of(8, 0));
            shift1.setEndTime(LocalTime.of(12, 0));
            shift1.setLocation("Office Building A");
            shift1.setEmployee(employees.get(0));
            shift1.setStatus(ShiftStatus.ASSIGNED);
            shiftRepository.save(shift1);

            Shift shift2 = new Shift();
            shift2.setDate(LocalDate.now().plusDays(1));
            shift2.setStartTime(LocalTime.of(13, 0));
            shift2.setEndTime(LocalTime.of(17, 0));
            shift2.setLocation("Shopping Center");
            shift2.setEmployee(employees.get(1));
            shift2.setStatus(ShiftStatus.ASSIGNED);
            shiftRepository.save(shift2);

            Shift shift3 = new Shift();
            shift3.setDate(LocalDate.now().plusDays(2));
            shift3.setStartTime(LocalTime.of(9, 0));
            shift3.setEndTime(LocalTime.of(13, 0));
            shift3.setLocation("Apartment Building");
            shift3.setStatus(ShiftStatus.UNASSIGNED);
            shiftRepository.save(shift3);
        }
    }
}
