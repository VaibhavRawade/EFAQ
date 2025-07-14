package com.eFaq.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.eFaq.entity.AccessRights;

public interface AccessRightsRepository extends JpaRepository<AccessRights, Integer> {

	@Query("SELECT a FROM AccessRights a WHERE a.moduleId = :moduleId AND a.userId = :userId")
	Page<AccessRights> findByModuleIdAndUserId(@Param("moduleId") Integer moduleId, @Param("userId") Integer userId, Pageable pageable);


	@Query("SELECT a FROM AccessRights a " + "WHERE (:moduleId IS NULL OR a.moduleId = :moduleId)")
	Page<AccessRights> findByModuleId(Integer moduleId, Pageable pageable);

	@Query("SELECT a FROM AccessRights a WHERE (:userId IS NULL OR a.userId = :userId)")
	Page<AccessRights> findByUserId(@Param("userId") Integer userId, Pageable pageable);

}
