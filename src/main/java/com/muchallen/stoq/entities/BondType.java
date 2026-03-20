/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.muchallen.stoq.entities;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author administrator
 */
@Entity
@Table(name = "BOND_TYPE", catalog = "stocQ", schema = "")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "BondType.findAll", query = "SELECT b FROM BondType b")
    , @NamedQuery(name = "BondType.findByBtId", query = "SELECT b FROM BondType b WHERE b.btId = :btId")
    , @NamedQuery(name = "BondType.findByBtDescription", query = "SELECT b FROM BondType b WHERE b.btDescription = :btDescription")})
public class BondType implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "BT_ID")
    private Integer btId;
    @Basic(optional = false)
    @Column(name = "BT_DESCRIPTION")
    private String btDescription;
//    @OneToMany(cascade = CascadeType.ALL, mappedBy = "bonBtType")
//    private List<Bonds> bondsCollection;

    public BondType() {
    }

    public BondType(Integer btId) {
        this.btId = btId;
    }

    public BondType(Integer btId, String btDescription) {
        this.btId = btId;
        this.btDescription = btDescription;
    }

    public Integer getBtId() {
        return btId;
    }

    public void setBtId(Integer btId) {
        this.btId = btId;
    }

    public String getBtDescription() {
        return btDescription;
    }

    public void setBtDescription(String btDescription) {
        this.btDescription = btDescription;
    }

//    @XmlTransient
//    public List<Bonds> getBondsCollection() {
//        return bondsCollection;
//    }
//
//    public void setBondsCollection(List<Bonds> bondsCollection) {
//        this.bondsCollection = bondsCollection;
//    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (btId != null ? btId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof BondType)) {
            return false;
        }
        BondType other = (BondType) object;
        if ((this.btId == null && other.btId != null) || (this.btId != null && !this.btId.equals(other.btId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.muchallen.stoq.entities.BondType[ btId=" + btId + " ]";
    }
    
}
