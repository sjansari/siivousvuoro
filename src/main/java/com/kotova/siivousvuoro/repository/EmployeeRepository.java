
package com.kotova.siivousvuoro.repository;

import com.kotova.siivousvuoro.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository
        extends JpaRepository<Employee, Long> {

}