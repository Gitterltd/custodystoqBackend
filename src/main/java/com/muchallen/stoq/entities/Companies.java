/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.muchallen.stoq.entities;

import java.io.Serializable;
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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author administrator
 */
@Entity
@Table(name = "COMPANIES", catalog = "stocQ", schema = "")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Companies.findAll", query = "SELECT c FROM Companies c")
    , @NamedQuery(name = "Companies.findByCompId", query = "SELECT c FROM Companies c WHERE c.compId = :compId")
    , @NamedQuery(name = "Companies.findByCompName", query = "SELECT c FROM Companies c WHERE c.compName = :compName")
    , @NamedQuery(name = "Companies.findByCompAbbr", query = "SELECT c FROM Companies c WHERE c.compAbbr = :compAbbr")
    , @NamedQuery(name = "Companies.findByCompStatus", query = "SELECT c FROM Companies c WHERE c.compStatus = :compStatus")})
public class Companies implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "comp_id")
    private Integer compId;
    @Basic(optional = false)
    @Column(name = "comp_name")
    private String compName;
    @Column(name = "comp_abbr")
    private String compAbbr;
    @Column(name = "comp_status")
    private Integer compStatus;
    @JoinColumn(name = "comp_sec_id", referencedColumnName = "sec_id")
    @ManyToOne(optional = false)
    private Sectors compSecId;

    public Companies() {
    }

    public Companies(Integer compId) {
        this.compId = compId;
    }

    public Companies(Integer compId, String compName) {
        this.compId = compId;
        this.compName = compName;
    }

    public Integer getCompId() {
        return compId;
    }

    public void setCompId(Integer compId) {
        this.compId = compId;
    }

    public String getCompName() {
        return compName;
    }

    public void setCompName(String compName) {
        this.compName = compName;
    }

    public String getCompAbbr() {
        return compAbbr;
    }

    public void setCompAbbr(String compAbbr) {
        this.compAbbr = compAbbr;
    }

    public Integer getCompStatus() {
        return compStatus;
    }

    public void setCompStatus(Integer compStatus) {
        this.compStatus = compStatus;
    }

    public Sectors getCompSecId() {
        return compSecId;
    }

    public void setCompSecId(Sectors compSecId) {
        this.compSecId = compSecId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (compId != null ? compId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Companies)) {
            return false;
        }
        Companies other = (Companies) object;
        if ((this.compId == null && other.compId != null) || (this.compId != null && !this.compId.equals(other.compId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.muchallen.stoq.entities.Companies[ compId=" + compId + " ]";
    }
    
}
