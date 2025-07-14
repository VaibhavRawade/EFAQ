package com.eFaq.entity;


import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbl_menu")
public class Menu {

    @Id
    @Column(name = "key", nullable = false, length = 255)
    private String key;

    @Column(name = "version", nullable = false)
    private Integer version;

    @Column(name = "menu", length = 255)
    private String menu;

    @Column(name = "leaf_node", length = 255)
    private String leafNode;

    @Column(name = "page", length = 255)
    private String page;

    @Column(name = "createduserkey")
    private Long createdUserKey;

    @Column(name = "create_dt_tm")
    private LocalDateTime createDtTm;

    @Column(name = "updateduserkey")
    private Long updatedUserKey;

    @Column(name = "updt_dt_tm")
    private LocalDateTime updtDtTm;

    @Column(name = "menu_mar")
    private String menuMar;

    // Getters and Setters

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public Integer getVersion() {
        return version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }

    public String getMenu() {
        return menu;
    }

    public void setMenu(String menu) {
        this.menu = menu;
    }

    public String getLeafNode() {
        return leafNode;
    }

    public void setLeafNode(String leafNode) {
        this.leafNode = leafNode;
    }

    public String getPage() {
        return page;
    }

    public void setPage(String page) {
        this.page = page;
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

    public String getMenuMar() {
        return menuMar;
    }

    public void setMenuMar(String menuMar) {
        this.menuMar = menuMar;
    }
}
