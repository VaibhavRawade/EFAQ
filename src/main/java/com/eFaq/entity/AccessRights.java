package com.eFaq.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "tblaccessrights")
public class AccessRights {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "tbl_accessrights_seq")
	@SequenceGenerator(name = "tbl_accessrights_seq", sequenceName = "tbl_accessrights_seq", allocationSize = 1)
	@Column(name = "accessrightsid", nullable = false)
	private Integer accessRightId;

	@Column(name = "moduleid")
	private Integer moduleId;

	@Column(name = "userid")
	private Integer userId;

	@Column(name = "createdby")
	private Integer createdBy;

	@Column(name = "createddate")
	private LocalDate createdDate;

	@Column(name = "modifiedby")
	private Integer modifiedBy;

	@Column(name = "modifieddate")
	private LocalDate modifiedDate;

	// Getter and Setter for accessRightId
	public Integer getAccessRightId() {
		return accessRightId;
	}

	public void setAccessRightId(Integer accessRightId) {
		this.accessRightId = accessRightId;
	}

	// Getter and Setter for moduleId
	public Integer getModuleId() {
		return moduleId;
	}

	public void setModuleId(Integer moduleId) {
		this.moduleId = moduleId;
	}

	// Getter and Setter for userId
	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	// Getter and Setter for createdBy
	public Integer getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Integer createdBy) {
		this.createdBy = createdBy;
	}

	// Getter and Setter for createdDate
	public LocalDate getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDate createdDate) {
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
	public LocalDate getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(LocalDate modifiedDate) {
		this.modifiedDate = modifiedDate;
	}
}
