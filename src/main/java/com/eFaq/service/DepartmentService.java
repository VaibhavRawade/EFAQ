package com.eFaq.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.eFaq.entity.Department;
import com.eFaq.entity.Faq;
import com.eFaq.entity.QuetionsDTO;
import com.eFaq.repository.DepartmentRepository;
import com.eFaq.repository.FaqRepository;

@Service
public class DepartmentService {

	@Autowired
	private DepartmentRepository departmentRepository;
	
	@Autowired
	private FaqRepository faqRepository;

	public Page<Department> getAllDepartments(Pageable pageable)
	{
	    pageable = PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), Sort.by(Sort.Order.asc("id")));

	    Page<Department> departmentAllList = departmentRepository.findAll(pageable);
	    List<Department> departmentList = new ArrayList<>();

	    for (Department department : departmentAllList.getContent()) 
	    {
	        Long count = faqRepository.countFaqsByDepartmentId(department.getId());
	        department.setCount(count);
	        departmentList.add(department);
	    }
	    return new PageImpl<>(departmentList, pageable, departmentAllList.getTotalElements());
	}
	
	
	public Page<Department> searchDepartments(String name, Pageable pageable) 
	{
		return departmentRepository.findByDepartmentNameEnglishContainingIgnoreCase(name, pageable);
	}

	// Create a new department
	public Department saveDepartment(Department department) {
		return departmentRepository.save(department);
	}

	// Update an existing department
	public Optional<Department> updateDepartment(Integer id, Department department) {
		if (departmentRepository.existsById(id)) {
			department.setId(id);
			return Optional.of(departmentRepository.save(department));
		} else {
			return Optional.empty();
		}
	}

	// Delete a department by ID
	public boolean deleteDepartment(Integer id) {
		if (departmentRepository.existsById(id)) {
			departmentRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}
	
	
	// Get department by ID
	public Optional<Department> getDepartmentById(Integer id) 
	{
		return departmentRepository.findById(id);
	}
	
	
//	public List<QuetionsDTO> getDepartmentWithQuetions(Integer id) 
//	{
//	    List<Object[]> listOfQuestions = faqRepository.findQuestionEnglishMarathiByDepartmentId(id);
//	    List<QuetionsDTO> questionsListDTO = new ArrayList<>();
//	    for (Object[] obj : listOfQuestions) 
//	    {
//	        QuetionsDTO questionsDTO = new QuetionsDTO();
//	        questionsDTO.setEnglishQuetion(obj[0] != null ? obj[0].toString() : null);
//	        questionsDTO.setMarathiQuetion(obj[1] != null ? obj[1].toString() : null);
//	        questionsListDTO.add(questionsDTO);
//	    }
//	    return questionsListDTO;
//	}
	
	
	public Map<String, Object> getDepartmentWithQuestions(Integer id)
	{
	    List<Object[]> results = faqRepository.findDepartmentWithQuestions(id);
	    
	    Map<String, Object> response = new LinkedHashMap<>();
	    List<QuetionsDTO> questionsList = new ArrayList<>();
	    
	    Optional<Department> department=departmentRepository.findById(id);
	    if(department.isPresent())
	    {
	    	Department departmentObj=department.get();
		    if (!results.isEmpty())
		    {
		    	response.put("departmentNameMarathi", departmentObj.getDepartmentNameMarathi()); 
		        response.put("departmentNameEnglish", departmentObj.getDepartmentNameEnglish()); 
		        for (Object[] obj : results) 
		        {
		            QuetionsDTO questionsDTO = new QuetionsDTO();
		            questionsDTO.setEnglishQuetion(obj[0] != null ? obj[0].toString() : null);
		            questionsDTO.setEnglishAnswer(obj[1] != null ? obj[1].toString() : null);
		            
		            questionsDTO.setMarathiQuetion(obj[2] != null ? obj[2].toString() : null);
		            questionsDTO.setMarathiAnswer(obj[3] != null ? obj[3].toString() : null);
		            questionsList.add(questionsDTO);
		        }
		        response.put("questions", questionsList);
		        return response;
		    } 
	    }
	    response.put("message", "Department not found or no questions available");
	    response.put("questions", Collections.emptyList());
	    return response;
	}



}
