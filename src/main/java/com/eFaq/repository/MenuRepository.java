package com.eFaq.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.eFaq.entity.Menu;

@Repository
public interface MenuRepository extends JpaRepository<Menu, String> {
	Menu findByKey(String menuKey);

	@Query("SELECT m FROM Menu m WHERE " + "(:key IS NULL OR m.key = :key) AND "
			+ "(:menu IS NULL OR m.menu = :menu) AND " + "(:menuMar IS NULL OR m.menuMar = :menuMar)")

	Page<Menu> searchMenu(@Param("key") String key, @Param("menu") String menu, @Param("menuMar") String menuMar,PageRequest pageable);

}
