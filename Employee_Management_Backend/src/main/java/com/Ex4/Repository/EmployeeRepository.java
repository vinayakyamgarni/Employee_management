package com.Ex4.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Ex4.Entity.Employee;


public interface EmployeeRepository extends JpaRepository<Employee,Long>  {

}
