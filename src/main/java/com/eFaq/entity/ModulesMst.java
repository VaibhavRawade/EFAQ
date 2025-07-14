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
@Table(name = "tblmodules")
public class ModulesMst {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "Pmc_Modules_Mst_seq")
	@SequenceGenerator(name = "Pmc_Modules_Mst_seq", sequenceName = "Pmc_Modules_Mst_seq", allocationSize = 1)
	@Column(name = "moduleid", nullable = false)
	private Long moduleId;

	@Column(name = "modulename", length = 20, nullable = false)
	private String moduleName;

	@Column(name = "createdby")
	private Integer createdBy;

	@Column(name = "createddate")
	private LocalDateTime createdDate;

	@Column(name = "modifiedby")
	private Integer modifiedBy;

	@Column(name = "modifieddate")
	private LocalDateTime modifiedDate;

	@Column(name = "isdeleted", nullable = false)
	private Boolean isDeleted = false;

	// Getter and Setter for moduleId
	public Long getModuleId() {
		return moduleId;
	}

	public void setModuleId(Long moduleId) {
		this.moduleId = moduleId;
	}

	// Getter and Setter for moduleName
	public String getModuleName() {
		return moduleName;
	}

	public void setModuleName(String moduleName) {
		this.moduleName = moduleName;
	}

	// Getter and Setter for createdBy
	public Integer getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Integer createdBy) {
		this.createdBy = createdBy;
	}

	// Getter and Setter for createdDate
	public LocalDateTime getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}

	// Getter and Setter for modifiedBy
	public Integer getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(Integer modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	// Getter and Setter for modifiedDate
	public LocalDateTime getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(LocalDateTime modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	// Getter and Setter for isDeleted
	public Boolean getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(Boolean isDeleted) {
		this.isDeleted = isDeleted;
	}
}
