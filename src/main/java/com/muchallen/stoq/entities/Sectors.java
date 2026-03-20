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
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author administrator
 */
@Entity
@Table(name = "SECTORS", catalog = "stocQ", schema = "")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Sectors.findAll", query = "SELECT s FROM Sectors s")
    , @NamedQuery(name = "Sectors.findBySecId", query = "SELECT s FROM Sectors s WHERE s.secId = :secId")
    , @NamedQuery(name = "Sectors.findBySecName", query = "SELECT s FROM Sectors s WHERE s.secName = :secName")})
public class Sectors implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "sec_id")
    private Integer secId;
    @Basic(optional = false)
    @Column(name = "sec_name")
    private String secName;

    public Sectors() {
    }

    public Sectors(Integer secId) {
        this.secId = secId;
    }

    public Sectors(Integer secId, String secName) {
        this.secId = secId;
        this.secName = secName;
    }

    public Integer getSecId() {
        return secId;
    }

    public void setSecId(Integer secId) {
        this.secId = secId;
    }

    public String getSecName() {
        return secName;
    }

    public void setSecName(String secName) {
        this.secName = secName;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (secId != null ? secId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Sectors)) {
            return false;
        }
        Sectors other = (Sectors) object;
        if ((this.secId == null && other.secId != null) || (this.secId != null && !this.secId.equals(other.secId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.muchallen.stoq.entities.Sectors[ secId=" + secId + " ]";
    }
    
}
