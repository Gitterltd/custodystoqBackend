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
@Table(name = "USER_ROLES", catalog = "stocQ", schema = "")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "UserRoles.findAll", query = "SELECT u FROM UserRoles u")
    , @NamedQuery(name = "UserRoles.findByUsroleCode", query = "SELECT u FROM UserRoles u WHERE u.usroleCode = :usroleCode")
    , @NamedQuery(name = "UserRoles.findByUsroleStatus", query = "SELECT u FROM UserRoles u WHERE u.usroleStatus = :usroleStatus")
    , @NamedQuery(name = "UserRoles.findByUsroleCdate", query = "SELECT u FROM UserRoles u WHERE u.usroleCdate = :usroleCdate")
    , @NamedQuery(name = "UserRoles.findByUsroleMdate", query = "SELECT u FROM UserRoles u WHERE u.usroleMdate = :usroleMdate")
    , @NamedQuery(name = "UserRoles.findByUsroleDate", query = "SELECT u FROM UserRoles u WHERE u.usroleDate = :usroleDate")})
public class UserRoles implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "USROLE_CODE")
    private Integer usroleCode;
    @Basic(optional = false)
    @Column(name = "USROLE_STATUS")
    private String usroleStatus;
    @Column(name = "USROLE_CDATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date usroleCdate;
    @Column(name = "USROLE_MDATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date usroleMdate;
    @Basic(optional = false)
    @Column(name = "USROLE_DATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date usroleDate;
    
//    @JoinColumn(name = "USROLE_INPUTTER", referencedColumnName = "USR_CODE")
//    @ManyToOne
	@JoinColumn(name = "USROLE_INPUTTER", referencedColumnName = "USR_CODE")
	@ManyToOne
	@JsonBackReference(value = "users5")    
    private Users usroleInputter;
    
//    @JoinColumn(name = "USROLE_AUTHORISER", referencedColumnName = "USR_CODE")
//    @ManyToOne
	@JoinColumn(name = "USROLE_AUTHORISER", referencedColumnName = "USR_CODE")
	@ManyToOne
	@JsonBackReference(value = "users6") 
    private Users usroleAuthoriser;
//    @JoinColumn(name = "USROLE_USR_CODE", referencedColumnName = "USR_CODE")
//    @ManyToOne
	@JoinColumn(name = "USROLE_USR_CODE", referencedColumnName = "USR_CODE")
	@ManyToOne
	@JsonBackReference(value = "users7") 
    private Users usroleUsrCode;
  
	@JoinColumn(name = "USROLE_ROLE_CODE", referencedColumnName = "ROLE_CODE")
    @ManyToOne
    @JsonBackReference(value = "roles1") 
    private Roles usroleRoleCode;
	
	/*@JsonBackReference(value = "branch2") 
    @JoinColumn(name = "USROLE_BR_CODE", referencedColumnName = "BR_CODE")
    @ManyToOne(optional = false)
    private Branch usroleBrCode;*/

    public UserRoles() {
    }

    public UserRoles(Integer usroleCode) {
        this.usroleCode = usroleCode;
    }

    public UserRoles(Integer usroleCode, String usroleStatus, Date usroleDate) {
        this.usroleCode = usroleCode;
        this.usroleStatus = usroleStatus;
        this.usroleDate = usroleDate;
    }

    public Integer getUsroleCode() {
        return usroleCode;
    }

    public void setUsroleCode(Integer usroleCode) {
        this.usroleCode = usroleCode;
    }

    public String getUsroleStatus() {
        return usroleStatus;
    }

    public void setUsroleStatus(String usroleStatus) {
        this.usroleStatus = usroleStatus;
    }

    public Date getUsroleCdate() {
        return usroleCdate;
    }

    public void setUsroleCdate(Date usroleCdate) {
        this.usroleCdate = usroleCdate;
    }

    public Date getUsroleMdate() {
        return usroleMdate;
    }

    public void setUsroleMdate(Date usroleMdate) {
        this.usroleMdate = usroleMdate;
    }

    public Date getUsroleDate() {
        return usroleDate;
    }

    public void setUsroleDate(Date usroleDate) {
        this.usroleDate = usroleDate;
    }

    public Users getUsroleInputter() {
        return usroleInputter;
    }

    public void setUsroleInputter(Users usroleInputter) {
        this.usroleInputter = usroleInputter;
    }

    public Users getUsroleAuthoriser() {
        return usroleAuthoriser;
    }

    public void setUsroleAuthoriser(Users usroleAuthoriser) {
        this.usroleAuthoriser = usroleAuthoriser;
    }

    public Users getUsroleUsrCode() {
        return usroleUsrCode;
    }

    public void setUsroleUsrCode(Users usroleUsrCode) {
        this.usroleUsrCode = usroleUsrCode;
    }

    public Roles getUsroleRoleCode() {
        return usroleRoleCode;
    }

    public void setUsroleRoleCode(Roles usroleRoleCode) {
        this.usroleRoleCode = usroleRoleCode;
    }


    @Override
    public int hashCode() {
        int hash = 0;
        hash += (usroleCode != null ? usroleCode.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof UserRoles)) {
            return false;
        }
        UserRoles other = (UserRoles) object;
        if ((this.usroleCode == null && other.usroleCode != null) || (this.usroleCode != null && !this.usroleCode.equals(other.usroleCode))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.erp.entities.UserRoles[ usroleCode=" + usroleCode + " ]";
    }
    
}
