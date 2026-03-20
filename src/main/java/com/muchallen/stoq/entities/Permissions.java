/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.muchallen.stoq.entities;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

import org.hibernate.annotations.AccessType;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

/**
 *
 * @author administrator
 */
@Entity
@Table(name = "PERMISSIONS", catalog = "stocQ", schema = "")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Permissions.findAll", query = "SELECT p FROM Permissions p")
    , @NamedQuery(name = "Permissions.findByPermCode", query = "SELECT p FROM Permissions p WHERE p.permCode = :permCode")
    , @NamedQuery(name = "Permissions.findByPermName", query = "SELECT p FROM Permissions p WHERE p.permName = :permName")
    , @NamedQuery(name = "Permissions.findByPermDesc", query = "SELECT p FROM Permissions p WHERE p.permDesc = :permDesc")
    , @NamedQuery(name = "Permissions.findByPermStatus", query = "SELECT p FROM Permissions p WHERE p.permStatus = :permStatus")
    , @NamedQuery(name = "Permissions.findByPermCdate", query = "SELECT p FROM Permissions p WHERE p.permCdate = :permCdate")
    , @NamedQuery(name = "Permissions.findByPermMdate", query = "SELECT p FROM Permissions p WHERE p.permMdate = :permMdate")
    , @NamedQuery(name = "Permissions.findByPermDate", query = "SELECT p FROM Permissions p WHERE p.permDate = :permDate")})
public class Permissions implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "PERM_CODE")
    private Integer permCode;
    @Column(name = "PERM_NAME")
    private String permName;
    @Column(name = "PERM_DESC")
    private String permDesc;
    @Column(name = "PERM_STATUS")
    private String permStatus;
    @Column(name = "PERM_CDATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date permCdate;
    @Column(name = "PERM_MDATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date permMdate;
    @Basic(optional = false)
    @Column(name = "PERM_DATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date permDate;
    
    @JsonBackReference(value = "users8") 
    @JoinColumn(name = "PERM_INPUTTER", referencedColumnName = "USR_CODE")
    @ManyToOne
    private Users permInputter;
    @JsonBackReference(value = "users9") 
    @JoinColumn(name = "PERM_AUTHORISER", referencedColumnName = "USR_CODE")
    @ManyToOne
    private Users permAuthoriser;
    
    @JsonBackReference(value = "roles2")
    @JoinColumn(name = "PERM_ROLE_CODE", referencedColumnName = "ROLE_CODE")
    @ManyToOne
    private Roles permRoleCode;

    public Permissions() {
    }

    public Permissions(Integer permCode) {
        this.permCode = permCode;
    }

    public Permissions(Integer permCode, Date permDate) {
        this.permCode = permCode;
        this.permDate = permDate;
    }

    public Integer getPermCode() {
        return permCode;
    }

    public void setPermCode(Integer permCode) {
        this.permCode = permCode;
    }

    public String getPermName() {
        return permName;
    }

    public void setPermName(String permName) {
        this.permName = permName;
    }

    public String getPermDesc() {
        return permDesc;
    }

    public void setPermDesc(String permDesc) {
        this.permDesc = permDesc;
    }

    public String getPermStatus() {
        return permStatus;
    }

    public void setPermStatus(String permStatus) {
        this.permStatus = permStatus;
    }

    public Date getPermCdate() {
        return permCdate;
    }

    public void setPermCdate(Date permCdate) {
        this.permCdate = permCdate;
    }

    public Date getPermMdate() {
        return permMdate;
    }

    public void setPermMdate(Date permMdate) {
        this.permMdate = permMdate;
    }

    public Date getPermDate() {
        return permDate;
    }

    public void setPermDate(Date permDate) {
        this.permDate = permDate;
    }

    public Users getPermInputter() {
        return permInputter;
    }

    public void setPermInputter(Users permInputter) {
        this.permInputter = permInputter;
    }

    public Users getPermAuthoriser() {
        return permAuthoriser;
    }

    public void setPermAuthoriser(Users permAuthoriser) {
        this.permAuthoriser = permAuthoriser;
    }

    public Roles getPermRoleCode() {
        return permRoleCode;
    }

    public void setPermRoleCode(Roles permRoleCode) {
        this.permRoleCode = permRoleCode;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (permCode != null ? permCode.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Permissions)) {
            return false;
        }
        Permissions other = (Permissions) object;
        if ((this.permCode == null && other.permCode != null) || (this.permCode != null && !this.permCode.equals(other.permCode))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.erp.entities.Permissions[ permCode=" + permCode + " ]";
    }
    
}
