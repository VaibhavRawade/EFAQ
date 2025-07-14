package com.eFaq.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.eFaq.entity.RoleMenu;

@Repository
public interface RoleMenuRepository extends JpaRepository<RoleMenu, Long> {

	List<RoleMenu> findByRoleKey(Long roleKey);

	@Query("SELECT rm FROM RoleMenu rm WHERE " + "(:key IS NULL OR rm.key = :key) AND "
			+ "(:roleKey IS NULL OR rm.roleKey = :roleKey) AND "
			+ "(:menuKey IS NULL OR rm.menuKey LIKE %:menuKey%)")
	Page<RoleMenu> searchRoleMenu(@Param("key") Long key, @Param("roleKey") Long roleKey,
			 @Param("menuKey") String menuKey, PageRequest pageable);

}
