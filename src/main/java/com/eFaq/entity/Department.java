package com.eFaq.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name = "tbldepartment")
public class Department {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "tbl_department_seq")
	@SequenceGenerator(name = "tbl_department_seq", sequenceName = "tbl_department_seq", allocationSize = 1)
	@Column(name = "departmentid", nullable = false)
	private Integer id;

	@Column(name = "departmentnameenglish")
	private String departmentNameEnglish;

	@Column(name = "departmentnamemarathi")
	private String departmentNameMarathi;

	@Column(name = "logo")
	private String logo;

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

	@Column(name = "icon", nullable = false)
	private String icon = "fa-home";

	@Column(name = "colorcode", nullable = false)
	private String colorCode = "#009688";

	@Transient  
	private Long count;
	
	public Long getCount() {
		return count;
	}

	public void setCount(Long count) {
		this.count = count;
	}

	// Getter and Setter for id
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	// Getter and Setter for departmentNameEnglish
	public String getDepartmentNameEnglish() {
		return departmentNameEnglish;
	}

	public void setDepartmentNameEnglish(String departmentNameEnglish) {
		this.departmentNameEnglish = departmentNameEnglish;
	}

	// Getter and Setter for departmentNameMarathi
	public String getDepartmentNameMarathi() {
		return departmentNameMarathi;
	}

	public void setDepartmentNameMarathi(String departmentNameMarathi) {
		this.departmentNameMarathi = departmentNameMarathi;
	}

	// Getter and Setter for logo
	public String getLogo() {
		return logo;
	}

	public void setLogo(String logo) {
		this.logo = logo;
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

	// Getter and Setter for icon
	public String getIcon() {
		return icon;
	}

	public void setIcon(String icon) {
		this.icon = icon;
	}

	// Getter and Setter for colorCode
	public String getColorCode() {
		return colorCode;
	}

	public void setColorCode(String colorCode) {
		this.colorCode = colorCode;
	}
}
