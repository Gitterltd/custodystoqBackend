/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.muchallen.stoq.entities;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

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
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

/**
 *
 * @author administrator
 */
@Entity
@Table(name = "CUSTOMERS", catalog = "stocQ", schema = "")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Customers.findAll", query = "SELECT c FROM Customers c")
    , @NamedQuery(name = "Customers.findByCusCode", query = "SELECT c FROM Customers c WHERE c.cusCode = :cusCode")
    , @NamedQuery(name = "Customers.findByCusSurname", query = "SELECT c FROM Customers c WHERE c.cusSurname = :cusSurname")
    , @NamedQuery(name = "Customers.findByCusOtherNames", query = "SELECT c FROM Customers c WHERE c.cusOtherNames = :cusOtherNames")
    , @NamedQuery(name = "Customers.findByCusAddress", query = "SELECT c FROM Customers c WHERE c.cusAddress = :cusAddress")
    , @NamedQuery(name = "Customers.findByCusMobilePhone", query = "SELECT c FROM Customers c WHERE c.cusMobilePhone = :cusMobilePhone")
    , @NamedQuery(name = "Customers.findByCusIdNo", query = "SELECT c FROM Customers c WHERE c.cusIdNo = :cusIdNo")
    , @NamedQuery(name = "Customers.findByCusEmail", query = "SELECT c FROM Customers c WHERE c.cusEmail = :cusEmail")
    //, @NamedQuery(name = "Customers.findByCusTaxExmpt", query = "SELECT c FROM Customers c WHERE c.cusTaxExmpt = :cusTaxExmpt")
    , @NamedQuery(name = "Customers.findByCusPostalCode", query = "SELECT c FROM Customers c WHERE c.cusPostalCode = :cusPostalCode")
    , @NamedQuery(name = "Customers.findByCusStreet", query = "SELECT c FROM Customers c WHERE c.cusStreet = :cusStreet")
    , @NamedQuery(name = "Customers.findByCusStatus", query = "SELECT c FROM Customers c WHERE c.cusStatus = :cusStatus")
    , @NamedQuery(name = "Customers.findByCusCdate", query = "SELECT c FROM Customers c WHERE c.cusCdate = :cusCdate")
    , @NamedQuery(name = "Customers.findByCusMdate", query = "SELECT c FROM Customers c WHERE c.cusMdate = :cusMdate")
    , @NamedQuery(name = "Customers.findByCusDate", query = "SELECT c FROM Customers c WHERE c.cusDate = :cusDate")})
public class Customers implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "CUS_CODE")
    private Integer cusCode;
    @Basic(optional = true)
    @Column(name = "CUS_SURNAME")
    private String cusSurname;
    @Column(name = "CUS_OTHER_NAMES")
    private String cusOtherNames;
    @Column(name = "CUS_ADDRESS")
    private String cusAddress;
    @Column(name = "CUS_TOWN")
    private String cusTown;
    @Basic(optional = false)
    @Column(name = "CUS_MOBILE_PHONE")
    private String cusMobilePhone;
    @Column(name = "CUS_ID_NO")
    private String cusIdNo;
    @Column(name = "CUS_EMAIL")
    private String cusEmail;
    /*@Basic(optional = false)
    @Column(name = "CUS_TAX_EXMPT")
    private String cusTaxExmpt;*/
    @Basic(optional = false)
    @Column(name = "CUS_POSTAL_CODE")
    private String cusPostalCode;
    @Basic(optional = true)
    @Column(name = "CUS_STREET")
    private String cusStreet;
    @Basic(optional = false)
    @Column(name = "CUS_STATUS")
    private int cusStatus;
    @Basic(optional = false)
    @Column(name = "CUS_CDATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date cusCdate;
    @Basic(optional = false)
    @Column(name = "CUS_MDATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date cusMdate;
    @Basic(optional = false)
    @Column(name = "CUS_DATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date cusDate;
    @JoinColumn(name = "CUS_INPUTTER", referencedColumnName = "USR_CODE")
    @ManyToOne(optional = false)
    @JsonBackReference(value = "users24") 
    private Users cusInputter;
    @JoinColumn(name = "CUS_AUTHORISER", referencedColumnName = "USR_CODE")
    @ManyToOne
    @JsonBackReference(value = "users25") 
    private Users cusAuthoriser;
    
    
    //@JsonManagedReference(value = "customer1")
    //@OneToMany(cascade = CascadeType.ALL, mappedBy = "coCusCode")
    //private List<CustomerOrders> CustCustomerOrdersCollection;

    public Customers() {
    }

    public Customers(Integer cusCode) {
        this.cusCode = cusCode;
    }

    public Customers(Integer cusCode, String cusSurname, String cusMobilePhone, String cusPostalCode, String cusStreet, int cusStatus, Date cusCdate, Date cusMdate, Date cusDate) {
        this.cusCode = cusCode;
        this.cusSurname = cusSurname;
        this.cusMobilePhone = cusMobilePhone;
       // this.cusTaxExmpt = cusTaxExmpt;
        this.cusPostalCode = cusPostalCode;
        this.cusStreet = cusStreet;
        this.cusStatus = cusStatus;
        this.cusCdate = cusCdate;
        this.cusMdate = cusMdate;
        this.cusDate = cusDate;
    }

    public Integer getCusCode() {
        return cusCode;
    }

    public void setCusCode(Integer cusCode) {
        this.cusCode = cusCode;
    }

    public String getCusSurname() {
        return cusSurname;
    }

    public void setCusSurname(String cusSurname) {
        this.cusSurname = cusSurname;
    }

    public String getCusOtherNames() {
        return cusOtherNames;
    }

    public void setCusOtherNames(String cusOtherNames) {
        this.cusOtherNames = cusOtherNames;
    }

    public String getCusAddress() {
        return cusAddress;
    }
    public String getCusTown() {
        return cusTown;
    }

    public void setCusTown(String cusTown) {
        this.cusTown = cusTown;
    }

    public void setCusAddress(String cusAddress) {
        this.cusAddress = cusAddress;
    }

    public String getCusMobilePhone() {
        return cusMobilePhone;
    }

    public void setCusMobilePhone(String cusMobilePhone) {
        this.cusMobilePhone = cusMobilePhone;
    }

    public String getCusIdNo() {
        return cusIdNo;
    }

    public void setCusIdNo(String cusIdNo) {
        this.cusIdNo = cusIdNo;
    }

    public String getCusEmail() {
        return cusEmail;
    }

    public void setCusEmail(String cusEmail) {
        this.cusEmail = cusEmail;
    }

   /* public String getCusTaxExmpt() {
        return cusTaxExmpt;
    }

    public void setCusTaxExmpt(String cusTaxExmpt) {
        this.cusTaxExmpt = cusTaxExmpt;
    }*/

    public String getCusPostalCode() {
        return cusPostalCode;
    }

    public void setCusPostalCode(String cusPostalCode) {
        this.cusPostalCode = cusPostalCode;
    }

    public String getCusStreet() {
        return cusStreet;
    }

    public void setCusStreet(String cusStreet) {
        this.cusStreet = cusStreet;
    }

    public int getCusStatus() {
        return cusStatus;
    }

    public void setCusStatus(int cusStatus) {
        this.cusStatus = cusStatus;
    }

    public Date getCusCdate() {
        return cusCdate;
    }

    public void setCusCdate(Date cusCdate) {
        this.cusCdate = cusCdate;
    }

    public Date getCusMdate() {
        return cusMdate;
    }

    public void setCusMdate(Date cusMdate) {
        this.cusMdate = cusMdate;
    }

    public Date getCusDate() {
        return cusDate;
    }

    public void setCusDate(Date cusDate) {
        this.cusDate = cusDate;
    }

    public Users getCusInputter() {
        return cusInputter;
    }

    public void setCusInputter(Users cusInputter) {
        this.cusInputter = cusInputter;
    }

    public Users getCusAuthoriser() {
        return cusAuthoriser;
    }

    public void setCusAuthoriser(Users cusAuthoriser) {
        this.cusAuthoriser = cusAuthoriser;
    }

    /*@XmlTransient
    public List<CustomerOrders> getCustCustomerOrdersCollection() {
        return CustCustomerOrdersCollection;
    }

    public void setCustCustomerOrdersCollection(List<CustomerOrders> CustCustomerOrdersCollection) {
        this.CustCustomerOrdersCollection = CustCustomerOrdersCollection;
    }*/

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (cusCode != null ? cusCode.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Customers)) {
            return false;
        }
        Customers other = (Customers) object;
        if ((this.cusCode == null && other.cusCode != null) || (this.cusCode != null && !this.cusCode.equals(other.cusCode))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.erp.entities.Customers[ cusCode=" + cusCode + " ]";
    }
    
}
