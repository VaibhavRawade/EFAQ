package com.eFaq.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbl_role_menu")
public class RoleMenu {

	@Id
	  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "role_menu_seq")
    @SequenceGenerator(name = "role_menu_seq", sequenceName = "role_menu_seq", allocationSize = 1)
	@Column(name = "key", nullable = false)
	private Long key;

	@Column(name = "version", nullable = false)
	private Integer version;

	@Column(name = "role_key")
	private Long roleKey;

	

	@Column(name = "menu_key", length = 255)
	private String menuKey;

	@Column(name = "createduserkey")
	private Long createdUserKey;

	@Column(name = "create_dt_tm")
	private LocalDateTime createDtTm;

	@Column(name = "updateduserkey")
	private Long updatedUserKey;

	@Column(name = "updt_dt_tm")
	private LocalDateTime updtDtTm;

	// Getters and Setters

	public Long getKey() {
		return key;
	}

	public void setKey(Long key) {
		this.key = key;
	}

	public Integer getVersion() {
		return version;
	}

	public void setVersion(Integer version) {
		this.version = version;
	}

	public Long getRoleKey() {
		return roleKey;
	}

	public void setRoleKey(Long roleKey) {
		this.roleKey = roleKey;
	}


	public String getMenuKey() {
		return menuKey;
	}

	public void setMenuKey(String menuKey) {
		this.menuKey = menuKey;
	}

	public Long getCreatedUserKey() {
		return createdUserKey;
	}

	public void setCreatedUserKey(Long createdUserKey) {
		this.createdUserKey = createdUserKey;
	}

	public LocalDateTime getCreateDtTm() {
		return createDtTm;
	}

	public void setCreateDtTm(LocalDateTime createDtTm) {
		this.createDtTm = createDtTm;
	}

	public Long getUpdatedUserKey() {
		return updatedUserKey;
	}

	public void setUpdatedUserKey(Long updatedUserKey) {
		this.updatedUserKey = updatedUserKey;
	}

	public LocalDateTime getUpdtDtTm() {
		return updtDtTm;
	}

	public void setUpdtDtTm(LocalDateTime updtDtTm) {
		this.updtDtTm = updtDtTm;
	}
}
