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
@Table(name = "tblcategory")
public class Category {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "Category_Mst_seq")
	@SequenceGenerator(name = "Category_Mst_seq", sequenceName = "Category_Mst_seq", allocationSize = 1)
	@Column(name = "categoryid", nullable = false)
	private Long id;

	@Column(name = "categorynameenglish", nullable = false, length = 100)
	private String nameEnglish;

	@Column(name = "categorynamemarathi", length = 100)
	private String nameMarathi;

	@Column(name = "departmentid")
	private Integer departmentId;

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

	// Getter and Setter for id
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	// Getter and Setter for nameEnglish
	public String getNameEnglish() {
		return nameEnglish;
	}

	public void setNameEnglish(String nameEnglish) {
		this.nameEnglish = nameEnglish;
	}

	// Getter and Setter for nameMarathi
	public String getNameMarathi() {
		return nameMarathi;
	}

	public void setNameMarathi(String nameMarathi) {
		this.nameMarathi = nameMarathi;
	}

	// Getter and Setter for departmentId
	public Integer getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(Integer departmentId) {
		this.departmentId = departmentId;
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
