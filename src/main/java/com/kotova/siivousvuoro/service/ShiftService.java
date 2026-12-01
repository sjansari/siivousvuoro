
package com.kotova.siivousvuoro.service;

import com.kotova.siivousvuoro.model.Shift;
import com.kotova.siivousvuoro.model.ShiftStatus;
import com.kotova.siivousvuoro.repository.ShiftRepository;
import org.springframework.stereotype.Service;
import com.kotova.siivousvuoro.model.Employee;
import com.kotova.siivousvuoro.repository.EmployeeRepository;
import com.kotova.siivousvuoro.model.ShiftStatus;
import java.util.List;

@Service
public class ShiftService {

    private final ShiftRepository shiftRepository;
    private final EmployeeRepository employeeRepository;

   public ShiftService(
        ShiftRepository shiftRepository,
        EmployeeRepository employeeRepository) {
    this.shiftRepository = shiftRepository;
    this.employeeRepository = employeeRepository;
}

    public List<Shift> getAllShifts() {
        return shiftRepository.findAll();
    }

    public Shift addShift(Shift shift) {
    if (shift.getEmployee() != null) {
        shift.setStatus(ShiftStatus.ASSIGNED);
    } else {
        shift.setStatus(ShiftStatus.UNASSIGNED);
    }

    return shiftRepository.save(shift);
}

    public void deleteShift(Long id) {
    shiftRepository.deleteById(id);
}

    public Shift updateShift(Long id, Shift updatedShift) {
    Shift existingShift = shiftRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Shift not found"));

    existingShift.setDate(updatedShift.getDate());
    existingShift.setStartTime(updatedShift.getStartTime());
    existingShift.setEndTime(updatedShift.getEndTime());
    existingShift.setLocation(updatedShift.getLocation());

  if (updatedShift.getEmployee() != null) {
        Long employeeId = updatedShift.getEmployee().getId();

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        existingShift.setEmployee(employee);
    }
    if (existingShift.getEmployee() != null) {
    existingShift.setStatus(ShiftStatus.ASSIGNED);
} else {
    existingShift.setStatus(ShiftStatus.UNASSIGNED);
}

    return shiftRepository.save(existingShift);
}

public Shift unassignEmployee(Long shiftId) {
    Shift shift = shiftRepository.findById(shiftId)
            .orElseThrow(() -> new RuntimeException("Shift not found"));

    shift.setEmployee(null);
    shift.setStatus(ShiftStatus.UNASSIGNED);

    return shiftRepository.save(shift);
}
}
