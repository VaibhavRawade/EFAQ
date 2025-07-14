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
@Table(name = "tblfaq")
public class Faq {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "tbl_faq_seq")
	@SequenceGenerator(name = "tbl_faq_seq", sequenceName = "tbl_faq_seq", allocationSize = 1)
	@Column(name = "faqid", nullable = false)
	private Long faqId;

	@Column(name = "departmentid")
	private Integer departmentId;

	@Column(name = "categoryid")
	private Integer categoryId;

	@Column(name = "questionenglish")
	private String questionEnglish;

	@Column(name = "answerenglish")
	private String answerEnglish;

	@Column(name = "questionmarathi")
	private String questionMarathi;

	@Column(name = "answermarathi")
	private String answerMarathi;

	@Column(name = "status", length = 100)
	private String status;

	@Column(name = "createdby")
	private Integer createdBy;

	@Column(name = "createddate")
	private LocalDateTime createdDate;

	@Column(name = "modifiedby")
	private Integer modifiedBy;

	@Column(name = "modifieddate")
	private LocalDateTime modifiedDate;

	@Column(name = "isdeleted")
	private Boolean isDeleted;

	@Column(name = "tags")
	private String tags;

	// Getter and Setter for faqId
	public Long getFaqId() {
		return faqId;
	}

	public void setFaqId(Long faqId) {
		this.faqId = faqId;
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

	// Getter and Setter for answerEnglish
	public String getAnswerEnglish() {
		return answerEnglish;
	}

	public void setAnswerEnglish(String answerEnglish) {
		this.answerEnglish = answerEnglish;
	}

	// Getter and Setter for questionMarathi
	public String getQuestionMarathi() {
		return questionMarathi;
	}

	public void setQuestionMarathi(String questionMarathi) {
		this.questionMarathi = questionMarathi;
	}

	// Getter and Setter for answerMarathi
	public String getAnswerMarathi() {
		return answerMarathi;
	}

	public void setAnswerMarathi(String answerMarathi) {
		this.answerMarathi = answerMarathi;
	}

	// Getter and Setter for status
	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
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

	// Getter and Setter for tags
	public String getTags() {
		return tags;
	}

	public void setTags(String tags) {
		this.tags = tags;
	}
}