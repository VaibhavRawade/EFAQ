package com.eFaq.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.eFaq.entity.Faq;

@Repository
public interface FaqRepository extends JpaRepository<Faq, Long> {

    // Find FAQs by departmentId and categoryId with pagination
    Page<Faq> findByDepartmentIdAndCategoryId(Integer departmentId, Integer categoryId, Pageable pageable);

    // Find FAQs by departmentId with pagination
    Page<Faq> findByDepartmentId(Integer departmentId, Pageable pageable);

    // Find FAQs by categoryId with pagination
    Page<Faq> findByCategoryId(Integer categoryId, Pageable pageable);

    @Query(value = "SELECT COUNT(departmentid) FROM tblfaq WHERE departmentid = :departmentId", nativeQuery = true)
    Long countFaqsByDepartmentId(@Param("departmentId") Integer departmentId);

//    @Query("SELECT f.questionEnglish, f.questionMarathi FROM Faq f WHERE f.departmentId = :departmentId")
//    List<Object[]> findQuestionEnglishMarathiByDepartmentId(@Param("departmentId") Integer departmentId);

    
    	@Query("SELECT f.questionEnglish,f.answerEnglish,f.questionMarathi,f.answerMarathi FROM Faq f WHERE f.departmentId = :departmentId")
    	List<Object[]> findDepartmentWithQuestions(@Param("departmentId") Integer departmentId);

}
