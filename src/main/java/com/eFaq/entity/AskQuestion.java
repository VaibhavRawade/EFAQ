package com.eFaq.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "tblaskquestion")
public class AskQuestion {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "tbl_askquestion_seq")
	@SequenceGenerator(name = "tbl_askquestion_seq", sequenceName = "tbl_askquestion_seq", allocationSize = 1)
	@Column(name = "askquestionid", nullable = false)
	private Integer id;

	@Column(name = "deptid")
	private Integer departmentId;

	@Column(name = "categoryid")
	private Integer categoryId;

	@Column(name = "questionenglish")
	private String questionEnglish;

	@Column(name = "questionmarathi")
	private String questionMarathi;

	@Column(name = "createdby")
	private Integer createdBy;

	@Column(name = "createddate")
	private String createdDate;

	@Column(name = "modifiedby")
	private Integer modifiedBy;

	@Column(name = "modifieddate")
	private String modifiedDate;

	@Column(name = "isdeleted", nullable = false)
	private Integer isDeleted = 0;

	@Column(name = "status")
	private String status;

	@Column(name = "assignto")
	private Integer assignTo;

	@Column(name = "isdraft", nullable = false)
	private Integer isDraft = 0;

	// Getter and Setter for id
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	// Getter and Setter for departmentId
	public Integer getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(Integer departmentId) {
		this.departmentId = departmentId;
	}

	// Getter and Setter for categoryId
	public Integer getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Integer categoryId) {
		this.categoryId = categoryId;
	}

	// Getter and Setter for questionEnglish
	public String getQuestionEnglish() {
		return questionEnglish;
	}

	public void setQuestionEnglish(String questionEnglish) {
		this.questionEnglish = questionEnglish;
	}

	// Getter and Setter for questionMarathi
	public String getQuestionMarathi() {
		return questionMarathi;
	}

	public void setQuestionMarathi(String questionMarathi) {
		this.questionMarathi = questionMarathi;
	}

	// Getter and Setter for createdBy
	public Integer getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Integer createdBy) {
		this.createdBy = createdBy;
	}

	// Getter and Setter for createdDate
	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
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
	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	// Getter and Setter for isDeleted
	public Integer getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(Integer isDeleted) {
		this.isDeleted = isDeleted;
	}

	// Getter and Setter for status
	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	// Getter and Setter for assignTo
	public Integer getAssignTo() {
		return assignTo;
	}

	public void setAssignTo(Integer assignTo) {
		this.assignTo = assignTo;
	}

	// Getter and Setter for isDraft
	public Integer getIsDraft() {
		return isDraft;
	}

	public void setIsDraft(Integer isDraft) {
		this.isDraft = isDraft;
	}
}
