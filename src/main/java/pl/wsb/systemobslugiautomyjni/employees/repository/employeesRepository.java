package pl.wsb.systemobslugiautomyjni.employees.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.systemobslugiautomyjni.employees.entity.employees;

public interface employeesRepository extends JpaRepository<employees, Long> {
}
