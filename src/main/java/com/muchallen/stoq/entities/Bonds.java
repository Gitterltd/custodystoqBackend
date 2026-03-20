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

import com.fasterxml.jackson.annotation.JsonManagedReference;

/**
 *
 * @author administrator
 */
@Entity
@Table(name = "BONDS", catalog = "stocQ", schema = "")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Bonds.findAll", query = "SELECT b FROM Bonds b ")
    , @NamedQuery(name = "Bonds.findByBonId", query = "SELECT b FROM Bonds b WHERE b.bonId = :bonId")
    , @NamedQuery(name = "Bonds.findByBonIssueNo", query = "SELECT b FROM Bonds b WHERE b.bonIssueNo = :bonIssueNo")
    , @NamedQuery(name = "Bonds.findByBonIsinCode", query = "SELECT b FROM Bonds b WHERE b.bonIsinCode = :bonIsinCode")
    , @NamedQuery(name = "Bonds.findByBonIssueDate", query = "SELECT b FROM Bonds b WHERE b.bonIssueDate = :bonIssueDate")
    , @NamedQuery(name = "Bonds.findByBonLastCouponPaymentDate", query = "SELECT b FROM Bonds b WHERE b.bonLastCouponPaymentDate = :bonLastCouponPaymentDate")
    , @NamedQuery(name = "Bonds.findByBonNextCouponPaymentDate", query = "SELECT b FROM Bonds b WHERE b.bonNextCouponPaymentDate = :bonNextCouponPaymentDate")
    , @NamedQuery(name = "Bonds.findByBonMaturityDate", query = "SELECT b FROM Bonds b WHERE b.bonMaturityDate = :bonMaturityDate")
    , @NamedQuery(name = "Bonds.findByBonTenorToMaturity", query = "SELECT b FROM Bonds b WHERE b.bonTenorToMaturity = :bonTenorToMaturity")
    , @NamedQuery(name = "Bonds.findByBonOustandingAmount", query = "SELECT b FROM Bonds b WHERE b.bonOustandingAmount = :bonOustandingAmount")
    , @NamedQuery(name = "Bonds.findByBonFixedCouponRate", query = "SELECT b FROM Bonds b WHERE b.bonFixedCouponRate = :bonFixedCouponRate")
    , @NamedQuery(name = "Bonds.findByBonImpliedYield", query = "SELECT b FROM Bonds b WHERE b.bonImpliedYield = :bonImpliedYield")
    , @NamedQuery(name = "Bonds.findByBonPricePer100", query = "SELECT b FROM Bonds b WHERE b.bonPricePer100 = :bonPricePer100")
    , @NamedQuery(name = "Bonds.findByBonAccruedIntPer100", query = "SELECT b FROM Bonds b WHERE b.bonAccruedIntPer100 = :bonAccruedIntPer100")
    , @NamedQuery(name = "Bonds.findByBonDirtyPricePer100", query = "SELECT b FROM Bonds b WHERE b.bonDirtyPricePer100 = :bonDirtyPricePer100")})
public class Bonds implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "BON_ID")
    private Integer bonId;
    @Basic(optional = true)
    @Column(name = "BON_ISSUE_NO")
    private String bonIssueNo;
    @Basic(optional = true)
    @Column(name = "BON_ISIN_CODE")
    private String bonIsinCode;
    @Basic(optional = true)
    @Column(name = "BON_ISSUE_DATE")
    @Temporal(TemporalType.DATE)
    private Date bonIssueDate;
    @Basic(optional = true)
    @Column(name = "BON_LAST_COUPON_PAYMENT_DATE")
    @Temporal(TemporalType.DATE)
    private Date bonLastCouponPaymentDate;
    @Basic(optional = true)
    @Column(name = "BON_NEXT_COUPON_PAYMENT_DATE")
    @Temporal(TemporalType.DATE)
    private Date bonNextCouponPaymentDate;
    @Basic(optional = true)
    @Column(name = "BON_MATURITY_DATE")
    @Temporal(TemporalType.DATE)
    private Date bonMaturityDate;
    @Basic(optional = true)
    @Column(name = "BON_TENOR_TO_MATURITY")
    private int bonTenorToMaturity;
    @Basic(optional = true)
    @Column(name = "BON_OUSTANDING_AMOUNT")
    private String bonOustandingAmount;
    @Basic(optional = true)
    @Column(name = "BON_FIXED_COUPON_RATE")
    private float bonFixedCouponRate;
    @Basic(optional = true)
    @Column(name = "BON_IMPLIED_YIELD")
    private float bonImpliedYield;
    @Basic(optional = true)
    @Column(name = "BON_PRICE_PER_100")
    private float bonPricePer100;
    @Basic(optional = true)
    @Column(name = "BON_ACCRUED_INT_PER_100")
    private float bonAccruedIntPer100;
    @Basic(optional = true)
    @Column(name = "BON_DIRTY_PRICE_PER_100")
    private String bonDirtyPricePer100;
    @Basic(optional = true)
    @Column(name = "BON_STATUS")
    private int bonStatus;
    
//    @JsonManagedReference(value = "bondsId")
//    @OneToMany(mappedBy = "coBonId")
//    private List<CustomerOrders> customerOrdersCollection;
    
    @JoinColumn(name = "BON_BT_TYPE", referencedColumnName = "BT_ID")
    @ManyToOne(optional = true)
    private BondType bonBtType;

    public Bonds() {
    }

    public Bonds(Integer bonId) {
        this.bonId = bonId;
    }

    public Bonds(Integer bonId, String bonIssueNo, String bonIsinCode, Date bonIssueDate, Date bonLastCouponPaymentDate, Date bonNextCouponPaymentDate, Date bonMaturityDate, int bonTenorToMaturity, String bonOustandingAmount, float bonFixedCouponRate, float bonImpliedYield, float bonPricePer100, float bonAccruedIntPer100, String bonDirtyPricePer100) {
        this.bonId = bonId;
        this.bonIssueNo = bonIssueNo;
        this.bonIsinCode = bonIsinCode;
        this.bonIssueDate = bonIssueDate;
        this.bonLastCouponPaymentDate = bonLastCouponPaymentDate;
        this.bonNextCouponPaymentDate = bonNextCouponPaymentDate;
        this.bonMaturityDate = bonMaturityDate;
        this.bonTenorToMaturity = bonTenorToMaturity;
        this.bonOustandingAmount = bonOustandingAmount;
        this.bonFixedCouponRate = bonFixedCouponRate;
        this.bonImpliedYield = bonImpliedYield;
        this.bonPricePer100 = bonPricePer100;
        this.bonAccruedIntPer100 = bonAccruedIntPer100;
        this.bonDirtyPricePer100 = bonDirtyPricePer100;
    }

    public Integer getBonId() {
        return bonId;
    }

    public void setBonId(Integer bonId) {
        this.bonId = bonId;
    }

    public String getBonIssueNo() {
        return bonIssueNo;
    }

    public void setBonIssueNo(String bonIssueNo) {
        this.bonIssueNo = bonIssueNo;
    }

    public String getBonIsinCode() {
        return bonIsinCode;
    }

    public void setBonIsinCode(String bonIsinCode) {
        this.bonIsinCode = bonIsinCode;
    }

    public Date getBonIssueDate() {
        return bonIssueDate;
    }

    public void setBonIssueDate(Date bonIssueDate) {
        this.bonIssueDate = bonIssueDate;
    }

    public Date getBonLastCouponPaymentDate() {
        return bonLastCouponPaymentDate;
    }

    public void setBonLastCouponPaymentDate(Date bonLastCouponPaymentDate) {
        this.bonLastCouponPaymentDate = bonLastCouponPaymentDate;
    }

    public Date getBonNextCouponPaymentDate() {
        return bonNextCouponPaymentDate;
    }

    public void setBonNextCouponPaymentDate(Date bonNextCouponPaymentDate) {
        this.bonNextCouponPaymentDate = bonNextCouponPaymentDate;
    }

    public Date getBonMaturityDate() {
        return bonMaturityDate;
    }

    public void setBonMaturityDate(Date bonMaturityDate) {
        this.bonMaturityDate = bonMaturityDate;
    }

    public int getBonTenorToMaturity() {
        return bonTenorToMaturity;
    }

    public void setBonTenorToMaturity(int bonTenorToMaturity) {
        this.bonTenorToMaturity = bonTenorToMaturity;
    }

    public String getBonOustandingAmount() {
        return bonOustandingAmount;
    }

    public void setBonOustandingAmount(String bonOustandingAmount) {
        this.bonOustandingAmount = bonOustandingAmount;
    }

    public float getBonFixedCouponRate() {
        return bonFixedCouponRate;
    }

    public void setBonFixedCouponRate(float bonFixedCouponRate) {
        this.bonFixedCouponRate = bonFixedCouponRate;
    }

    public float getBonImpliedYield() {
        return bonImpliedYield;
    }

    public void setBonImpliedYield(float bonImpliedYield) {
        this.bonImpliedYield = bonImpliedYield;
    }

    public float getBonPricePer100() {
        return bonPricePer100;
    }

    public void setBonPricePer100(float bonPricePer100) {
        this.bonPricePer100 = bonPricePer100;
    }

    public float getBonAccruedIntPer100() {
        return bonAccruedIntPer100;
    }

    public void setBonAccruedIntPer100(float bonAccruedIntPer100) {
        this.bonAccruedIntPer100 = bonAccruedIntPer100;
    }

    public String getBonDirtyPricePer100() {
        return bonDirtyPricePer100;
    }

    public void setBonDirtyPricePer100(String bonDirtyPricePer100) {
        this.bonDirtyPricePer100 = bonDirtyPricePer100;
    }
    public int getBonStatus() {
        return bonStatus;
    }

    public void setBonStatus(int bonStatus) {
        this.bonStatus = bonStatus;
    }
//    @XmlTransient
//    public List<CustomerOrders> getCustomerOrdersCollection() {
//        return customerOrdersCollection;
//    }
//
//    public void setCustomerOrdersCollection(List<CustomerOrders> customerOrdersCollection) {
//        this.customerOrdersCollection = customerOrdersCollection;
//    }

    public BondType getBonBtType() {
        return bonBtType;
    }

    public void setBonBtType(BondType bonBtType) {
        this.bonBtType = bonBtType;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (bonId != null ? bonId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Bonds)) {
            return false;
        }
        Bonds other = (Bonds) object;
        if ((this.bonId == null && other.bonId != null) || (this.bonId != null && !this.bonId.equals(other.bonId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.muchallen.stoq.entities.Bonds[ bonId=" + bonId + " ]";
    }
    
}
