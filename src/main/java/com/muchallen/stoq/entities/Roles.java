/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.muchallen.stoq.entities;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.List;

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
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

import org.hibernate.annotations.AccessType;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

/**
 *
 * @author administrator
 */
@Entity
@Table(name = "ROLES", catalog = "stocQ", schema = "")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Roles.findAll", query = "SELECT r FROM Roles r")
    , @NamedQuery(name = "Roles.findByRoleCode", query = "SELECT r FROM Roles r WHERE r.roleCode = :roleCode")
    , @NamedQuery(name = "Roles.findByRoleName", query = "SELECT r FROM Roles r WHERE r.roleName = :roleName")
    , @NamedQuery(name = "Roles.findByRoleDesc", query = "SELECT r FROM Roles r WHERE r.roleDesc = :roleDesc")
    , @NamedQuery(name = "Roles.findByRoleStatus", query = "SELECT r FROM Roles r WHERE r.roleStatus = :roleStatus")
    , @NamedQuery(name = "Roles.findByRoleCdate", query = "SELECT r FROM Roles r WHERE r.roleCdate = :roleCdate")
    , @NamedQuery(name = "Roles.findByRoleMdate", query = "SELECT r FROM Roles r WHERE r.roleMdate = :roleMdate")
    , @NamedQuery(name = "Roles.findByRoleDate", query = "SELECT r FROM Roles r WHERE r.roleDate = :roleDate")})
public class Roles implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "ROLE_CODE")
    private Integer roleCode;
    @Basic(optional = false)
    @Column(name = "ROLE_NAME")
    private String roleName;
    @Basic(optional = false)
    @Column(name = "ROLE_DESC")
    private String roleDesc;
    @Basic(optional = false)
    @Column(name = "ROLE_STATUS")
    private String roleStatus;
    @Column(name = "ROLE_CDATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date roleCdate;
    @Column(name = "ROLE_MDATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date roleMdate;
    @Basic(optional = false)
    @Column(name = "ROLE_DATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date roleDate;
    
    @JsonBackReference(value = "users3") 
    @JoinColumn(name = "ROLE_INPUTTER", referencedColumnName = "USR_CODE")
    @ManyToOne
    private Users roleInputter;
    
    @JoinColumn(name = "ROLE_AUTHORISER", referencedColumnName = "USR_CODE")
    @ManyToOne
    @JsonBackReference(value = "users4") 
    private Users roleAuthoriser;
    
    @JsonManagedReference(value = "roles1")
    @OneToMany(mappedBy = "usroleRoleCode")
    private List<UserRoles> userRolesCollection;
    
    @JsonManagedReference(value = "roles2")
    @OneToMany(mappedBy = "permRoleCode")
    private List<Permissions> permissionsCollection;

    public Roles() {
    }

    public Roles(Integer roleCode) {
        this.roleCode = roleCode;
    }

    public Roles(Integer roleCode, String roleName, String roleDesc, String roleStatus, Date roleDate) {
        this.roleCode = roleCode;
        this.roleName = roleName;
        this.roleDesc = roleDesc;
        this.roleStatus = roleStatus;
        this.roleDate = roleDate;
    }

    public Integer getRoleCode() {
        return roleCode;
    }

    public void setRoleCode(Integer roleCode) {
        this.roleCode = roleCode;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public String getRoleDesc() {
        return roleDesc;
    }

    public void setRoleDesc(String roleDesc) {
        this.roleDesc = roleDesc;
    }

    public String getRoleStatus() {
        return roleStatus;
    }

    public void setRoleStatus(String roleStatus) {
        this.roleStatus = roleStatus;
    }

    public Date getRoleCdate() {
        return roleCdate;
    }

    public void setRoleCdate(Date roleCdate) {
        this.roleCdate = roleCdate;
    }

    public Date getRoleMdate() {
        return roleMdate;
    }

    public void setRoleMdate(Date roleMdate) {
        this.roleMdate = roleMdate;
    }

    public Date getRoleDate() {
        return roleDate;
    }

    public void setRoleDate(Date roleDate) {
        this.roleDate = roleDate;
    }

    public Users getRoleInputter() {
        return roleInputter;
    }

    public void setRoleInputter(Users roleInputter) {
        this.roleInputter = roleInputter;
    }

    public Users getRoleAuthoriser() {
        return roleAuthoriser;
    }

    public void setRoleAuthoriser(Users roleAuthoriser) {
        this.roleAuthoriser = roleAuthoriser;
    }

    @XmlTransient
    public List<UserRoles> getUserRolesCollection() {
        return userRolesCollection;
    }

    public void setUserRolesCollection(List<UserRoles> userRolesCollection) {
        this.userRolesCollection = userRolesCollection;
    }
    
    @XmlTransient
    public List<Permissions> getPermissionsCollection() {
        return permissionsCollection;
    }

    public void setPermissionsCollection(List<Permissions> permissionsCollection) {
        this.permissionsCollection = permissionsCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (roleCode != null ? roleCode.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Roles)) {
            return false;
        }
        Roles other = (Roles) object;
        if ((this.roleCode == null && other.roleCode != null) || (this.roleCode != null && !this.roleCode.equals(other.roleCode))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.erp.entities.Roles[ roleCode=" + roleCode + " ]";
    }
    
}
