/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.muchallen.stoq.entities;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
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

import com.fasterxml.jackson.annotation.JsonBackReference;

/**
 *
 * @author administrator
 */
@Entity
@Table(name = "CUSTOMER_ORDERS", catalog = "stocQ", schema = "")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "CustomerOrders.findAll", query = "SELECT c FROM CustomerOrders c")
    , @NamedQuery(name = "CustomerOrders.findByCoId", query = "SELECT c FROM CustomerOrders c WHERE c.coId = :coId")
    , @NamedQuery(name = "CustomerOrders.findByCoBuyPrice", query = "SELECT c FROM CustomerOrders c WHERE c.coBuyPrice = :coBuyPrice")
    , @NamedQuery(name = "CustomerOrders.findByCoSellPrice", query = "SELECT c FROM CustomerOrders c WHERE c.coSellPrice = :coSellPrice")
    , @NamedQuery(name = "CustomerOrders.findByCoAmount", query = "SELECT c FROM CustomerOrders c WHERE c.coAmount = :coAmount")
    , @NamedQuery(name = "CustomerOrders.findByCoStatus", query = "SELECT c FROM CustomerOrders c WHERE c.coStatus = :coStatus")
    , @NamedQuery(name = "CustomerOrders.findByCoDate", query = "SELECT c FROM CustomerOrders c WHERE c.coDate = :coDate")
    , @NamedQuery(name = "CustomerOrders.findByCoComments", query = "SELECT c FROM CustomerOrders c WHERE c.coComments = :coComments")
    , @NamedQuery(name = "CustomerOrders.findByCoLastupdated", query = "SELECT c FROM CustomerOrders c WHERE c.coLastupdated = :coLastupdated")})
public class CustomerOrders implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "CO_ID")
    private Integer coId;
    @Column(name = "CO_BUY_PRICE")
    private String coBuyPrice;
    @Column(name = "CO_SELL_PRICE")
    private String coSellPrice;
    @Basic(optional = false)
    @Column(name = "CO_AMOUNT")
    private int coAmount;
    @Column(name = "CO_STATUS")
    private Integer coStatus;
    @Column(name = "CO_DATE")
    @Temporal(TemporalType.DATE)
    private Date coDate;
    @Column(name = "CO_COMMENTS")
    private String coComments;
    @Basic(optional = false)
    @Column(name = "CO_LASTUPDATED")
    @Temporal(TemporalType.TIMESTAMP)
    private Date coLastupdated;
    
    @JoinColumn(name = "CO_CUS_CODE", referencedColumnName = "CUS_CODE")
    @ManyToOne(optional = false)
    //@JsonBackReference(value = "customer1") 
    private Customers coCusCode;
    
    @JoinColumn(name = "CO_COMP_ID", referencedColumnName = "comp_id")
    @ManyToOne(optional = true)
    private Companies coCompId;
    
    @JoinColumn(name = "CO_INPUTTER", referencedColumnName = "USR_CODE")
    @ManyToOne(optional = false)
    @JsonBackReference(value = "users26") 
    private Users coInputter;
    
    
    @JoinColumn(name = "CO_AUTHORISER", referencedColumnName = "USR_CODE")
    @ManyToOne
    @JsonBackReference(value = "users27") 
    private Users coAuthoriser;
    
    
    @JoinColumn(name = "CO_BON_ID", referencedColumnName = "BON_ID")
    @ManyToOne(optional = true)
//    @JsonBackReference(value = "bondsId")
    private Bonds coBonId;

    public CustomerOrders() {
    }

    public CustomerOrders(Integer coId) {
        this.coId = coId;
    }

    public CustomerOrders(Integer coId, int coAmount, Date coLastupdated) {
        this.coId = coId;
        this.coAmount = coAmount;
        this.coLastupdated = coLastupdated;
    }

    public Integer getCoId() {
        return coId;
    }

    public void setCoId(Integer coId) {
        this.coId = coId;
    }

    public String getCoBuyPrice() {
        return coBuyPrice;
    }

    public void setCoBuyPrice(String coBuyPrice) {
        this.coBuyPrice = coBuyPrice;
    }

    public String getCoSellPrice() {
        return coSellPrice;
    }

    public void setCoSellPrice(String coSellPrice) {
        this.coSellPrice = coSellPrice;
    }

    public int getCoAmount() {
        return coAmount;
    }

    public void setCoAmount(int coAmount) {
        this.coAmount = coAmount;
    }

    public Integer getCoStatus() {
        return coStatus;
    }

    public void setCoStatus(Integer coStatus) {
        this.coStatus = coStatus;
    }

    public Date getCoDate() {
        return coDate;
    }

    public void setCoDate(Date coDate) {
        this.coDate = coDate;
    }

    public String getCoComments() {
        return coComments;
    }

    public void setCoComments(String coComments) {
        this.coComments = coComments;
    }

    public Date getCoLastupdated() {
        return coLastupdated;
    }

    public void setCoLastupdated(Date coLastupdated) {
        this.coLastupdated = coLastupdated;
    }

    public Customers getCoCusCode() {
        return coCusCode;
    }

    public void setCoCusCode(Customers coCusCode) {
        this.coCusCode = coCusCode;
    }

    public Companies getCoCompId() {
        return coCompId;
    }

    public void setCoCompId(Companies coCompId) {
        this.coCompId = coCompId;
    }

    public Users getCoInputter() {
        return coInputter;
    }

    public void setCoInputter(Users coInputter) {
        this.coInputter = coInputter;
    }

    public Users getCoAuthoriser() {
        return coAuthoriser;
    }

    public void setCoAuthoriser(Users coAuthoriser) {
        this.coAuthoriser = coAuthoriser;
    }

    public Bonds getCoBonId() {
        return coBonId;
    }

    public void setCoBonId(Bonds coBonId) {
        this.coBonId = coBonId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (coId != null ? coId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CustomerOrders)) {
            return false;
        }
        CustomerOrders other = (CustomerOrders) object;
        if ((this.coId == null && other.coId != null) || (this.coId != null && !this.coId.equals(other.coId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.muchallen.stoq.entities.CustomerOrders[ coId=" + coId + " ]";
    }
    
}
