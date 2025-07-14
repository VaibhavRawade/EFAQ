package com.eFaq.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.eFaq.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Integer> 
{

	Page<Department> findByDepartmentNameEnglishContainingIgnoreCase(String name, Pageable pageable);
	
	@Query(value = "SELECT * FROM tbldepartment", nativeQuery = true)
	List<Department> getAllDepartmentsNative();


}
