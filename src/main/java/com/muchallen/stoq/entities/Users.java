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
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.CascadeType;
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
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonBackReference;

/**
 *
 * @author administrator
 */
@Entity
@Table(name = "USERS", catalog = "stocQ", schema = "")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Users.findAll", query = "SELECT u FROM Users u")
    , @NamedQuery(name = "Users.findByUsrCode", query = "SELECT u FROM Users u WHERE u.usrCode = :usrCode")
    , @NamedQuery(name = "Users.findByUsrName", query = "SELECT u FROM Users u WHERE u.usrName = :usrName")
    , @NamedQuery(name = "Users.findByUsrEmail", query = "SELECT u FROM Users u WHERE u.usrEmail = :usrEmail")
    , @NamedQuery(name = "Users.findByUsrPass", query = "SELECT u FROM Users u WHERE u.usrPass = :usrPass")
    , @NamedQuery(name = "Users.findByUsrLastLogin", query = "SELECT u FROM Users u WHERE u.usrLastLogin = :usrLastLogin")
    , @NamedQuery(name = "Users.findByUsrLastPassChange", query = "SELECT u FROM Users u WHERE u.usrLastPassChange = :usrLastPassChange")
    , @NamedQuery(name = "Users.findByUsrStatus", query = "SELECT u FROM Users u WHERE u.usrStatus = :usrStatus")
    , @NamedQuery(name = "Users.findByUsrSuper", query = "SELECT u FROM Users u WHERE u.usrSuper = :usrSuper")
    , @NamedQuery(name = "Users.findByUsrCdate", query = "SELECT u FROM Users u WHERE u.usrCdate = :usrCdate")
    , @NamedQuery(name = "Users.findByUsrMdate", query = "SELECT u FROM Users u WHERE u.usrMdate = :usrMdate")
    , @NamedQuery(name = "Users.findByUsrInputter", query = "SELECT u FROM Users u WHERE u.usrInputter = :usrInputter")
    , @NamedQuery(name = "Users.findByUsrAuthoriser", query = "SELECT u FROM Users u WHERE u.usrAuthoriser = :usrAuthoriser")
    , @NamedQuery(name = "Users.findByUsrDate", query = "SELECT u FROM Users u WHERE u.usrDate = :usrDate")
    , @NamedQuery(name = "Users.findByUsrAuthSalt", query = "SELECT u FROM Users u WHERE u.usrAuthSalt = :usrAuthSalt")
    , @NamedQuery(name = "Users.findBySessionExpiry", query = "SELECT u FROM Users u WHERE u.sessionExpiry = :sessionExpiry")})
public class Users implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "USR_CODE")
    private Integer usrCode;
    @Basic(optional = false)
    @Column(name = "USR_NAME")
    private String usrName;
    @Basic(optional = false)
    @Column(name = "USR_EMAIL")
    private String usrEmail;
    @Column(name = "USR_PASS", length = 255)
    private String usrPass;
    @Column(name = "USR_LAST_LOGIN")
    @Temporal(TemporalType.TIMESTAMP)
    private Date usrLastLogin;
    @Column(name = "USR_LAST_PASS_CHANGE")
    @Temporal(TemporalType.DATE)
    private Date usrLastPassChange;
    @Basic(optional = false)
    @Column(name = "USR_STATUS")
    private int usrStatus;
    @Basic(optional = true)
    @Column(name = "USR_SUPER")
    private int usrSuper;
    @Basic(optional = false)
    @Column(name = "USR_CDATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date usrCdate;
    @Basic(optional = false)
    @Column(name = "USR_MDATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date usrMdate;
    @Column(name = "USR_INPUTTER")
    private String usrInputter;
    @Column(name = "USR_AUTHORISER")
    private String usrAuthoriser;
    @Basic(optional = false)
    @Column(name = "USR_DATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date usrDate;
    @Column(name = "USR_AUTH_SALT")
    private String usrAuthSalt;
    @Column(name = "SESSION_EXPIRY")
    @Temporal(TemporalType.TIMESTAMP)
    private Date sessionExpiry;
    
    /*@JsonManagedReference(value = "users1")
    @OneToMany(mappedBy = "brInputter")
    private List<Branch> branchCollection;
    
    @JsonManagedReference(value = "users2")
    @OneToMany(mappedBy = "brAuthoriser")
    private List<Branch> branchCollection1;
    
    @JoinColumn(name = "USR_BR_CODE", referencedColumnName = "BR_CODE")
    @ManyToOne(optional = false)
    private Branch usrBrCode;*/
    
    
    @JsonManagedReference(value = "users3")
    @OneToMany(mappedBy = "roleInputter")
    private List<Roles> rolesCollection;
    
//    @OneToMany(mappedBy = "roleAuthoriser")
//    private Collection<Roles> rolesCollection1;
    
    @JsonManagedReference(value = "users4")
    @OneToMany(mappedBy = "roleAuthoriser")
    private List<Roles> rolesCollection1;
   

   // @Basic(optional = false)
   // @Column(name = "USR_BR_CODE2")
   // private String usrBrCode2;
    
//    @OneToMany(mappedBy = "usroleInputter")
//    private List<UserRoles> userRolesCollection;
    

	@JsonManagedReference(value = "users5")
    @OneToMany(mappedBy = "usroleInputter")
    private List<UserRoles> userRolesCollection;
    
//    @OneToMany(mappedBy = "usroleAuthoriser")
//    private Collection<UserRoles> userRolesCollection1;
    
    @JsonManagedReference(value = "users6")
    @OneToMany(mappedBy = "usroleAuthoriser")
    private List<UserRoles> userRolesCollection1;
    
//    @OneToMany(mappedBy = "usroleUsrCode")
//    private Collection<UserRoles> userRolesCollection2;
    
    @JsonManagedReference(value = "users7")
    @OneToMany(mappedBy = "usroleUsrCode")
    private List<UserRoles> userRolesCollection2;
    
    @JsonManagedReference(value = "users8")
    @OneToMany(mappedBy = "permInputter")
    private List<Permissions> permissionsCollection;
    
    @JsonManagedReference(value = "users9")
    @OneToMany(mappedBy = "permAuthoriser")
    private List<Permissions> permissionsCollection1;
    
    /*@OneToMany(mappedBy = "prodInputter")
    @JsonManagedReference(value = "users10")
    private List<Products> productsCollection;
    
    @OneToMany(mappedBy = "prodAuthoriser")
    @JsonManagedReference(value = "users11")
    private List<Products> productsCollection1;
    
    @JsonManagedReference(value = "users12")
    @OneToMany(mappedBy = "taxInputter")
    private List<Taxes> taxesCollection;
    
    @JsonManagedReference(value = "users13")
    @OneToMany(mappedBy = "taxAuthoriser")
    private List<Taxes> taxesCollection1;
    
    @JsonManagedReference(value = "users14")
    @OneToMany(mappedBy = "itemInputter")
    private List<Items> itemsCollection;
    
    @JsonManagedReference(value = "users15")
    @OneToMany(mappedBy = "itemAuthoriser")
    private List<Items> itemsCollection1;
    
    @JsonManagedReference(value = "users16")
    @OneToMany(mappedBy = "catInputter")
    private List<Categories> categoriesCollection;
    
    @JsonManagedReference(value = "users17")
    @OneToMany(mappedBy = "catAuthoriser")
    private List<Categories> categoriesCollection1;
    
    @JsonManagedReference(value = "users18")
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "supInputter")
    private List<Suppliers> suppliersCollection;
    
    @JsonManagedReference(value = "users19")
    @OneToMany(mappedBy = "supAuthoriser")
    private List<Suppliers> suppliersCollection1;
    
    @JsonManagedReference(value = "users20")
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "invInputter")
    private List<Invoices> invoicesCollection;
    
    @JsonManagedReference(value = "users21")
    @OneToMany(mappedBy = "invAuthoriser")
    private List<Invoices> invoicesCollection1;
    
    @JsonManagedReference(value = "users22")
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbInputter")
    private List<TrialbAccounts> trialbAccountsCollection;
    
    @JsonManagedReference(value = "users23")
    @OneToMany(mappedBy = "tbAuthoriser")
    private List<TrialbAccounts> trialbAccountsCollection1;*/
    
    @JsonManagedReference(value = "users24")
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "cusInputter")
    private List<Customers> customersCollection;
    
    @JsonManagedReference(value = "users25")
    @OneToMany(mappedBy = "cusAuthoriser")
    private List<Customers> customersCollection1;
    
    @JsonManagedReference(value = "users26")
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "coInputter")
    private List<CustomerOrders> CustomerOrdersCollection;
    
    @JsonManagedReference(value = "users27")
    @OneToMany(mappedBy = "coAuthoriser")
    private List<CustomerOrders> CustomerOrdersCollection1;

    public Users() {
    }

    public Users(Integer usrCode) {
        this.usrCode = usrCode;
    }

    public Users(Integer usrCode, String usrName, String usrEmail, int usrStatus, int usrSuper,Date usrCdate, Date usrMdate, Date usrDate) {
        this.usrCode = usrCode;
        this.usrName = usrName;
        this.usrEmail = usrEmail;
        this.usrStatus = usrStatus;
        this.usrSuper = usrSuper;
        this.usrCdate = usrCdate;
        this.usrMdate = usrMdate;
        this.usrDate = usrDate;
    }

    public Integer getUsrCode() {
        return usrCode;
    }

    public void setUsrCode(Integer usrCode) {
        this.usrCode = usrCode;
    }

    public String getUsrName() {
        return usrName;
    }

    public void setUsrName(String usrName) {
        this.usrName = usrName;
    }

    public String getUsrEmail() {
        return usrEmail;
    }

    public void setUsrEmail(String usrEmail) {
        this.usrEmail = usrEmail;
    }

    public String getUsrPass() {
        return usrPass;
    }

    public void setUsrPass(String usrPass) {
        this.usrPass = usrPass;
    }

    public Date getUsrLastLogin() {
        return usrLastLogin;
    }

    public void setUsrLastLogin(Date usrLastLogin) {
        this.usrLastLogin = usrLastLogin;
    }

    public Date getUsrLastPassChange() {
        return usrLastPassChange;
    }

    public void setUsrLastPassChange(Date usrLastPassChange) {
        this.usrLastPassChange = usrLastPassChange;
    }

    public int getUsrStatus() {
        return usrStatus;
    }

    public void setUsrStatus(int usrStatus) {
        this.usrStatus = usrStatus;
    }
    
    public int getUsrSuper() {
        return usrSuper;
    }

    public void setUsrSuper(int usrSuper) {
        this.usrSuper = usrSuper;
    }

    public Date getUsrCdate() {
        return usrCdate;
    }

    public void setUsrCdate(Date usrCdate) {
        this.usrCdate = usrCdate;
    }

    public Date getUsrMdate() {
        return usrMdate;
    }

    public void setUsrMdate(Date usrMdate) {
        this.usrMdate = usrMdate;
    }

    public String getUsrInputter() {
        return usrInputter;
    }

    public void setUsrInputter(String usrInputter) {
        this.usrInputter = usrInputter;
    }

    public String getUsrAuthoriser() {
        return usrAuthoriser;
    }

    public void setUsrAuthoriser(String usrAuthoriser) {
        this.usrAuthoriser = usrAuthoriser;
    }

    public Date getUsrDate() {
        return usrDate;
    }

    public void setUsrDate(Date usrDate) {
        this.usrDate = usrDate;
    }

    public String getUsrAuthSalt() {
        return usrAuthSalt;
    }

    public void setUsrAuthSalt(String usrAuthSalt) {
        this.usrAuthSalt = usrAuthSalt;
    }

    public Date getSessionExpiry() {
        return sessionExpiry;
    }

    public void setSessionExpiry(Date sessionExpiry) {
        this.sessionExpiry = sessionExpiry;
    }

    /*@XmlTransient
    public List<Branch> getBranchCollection() {
        return branchCollection;
    }

    public void setBranchCollection(List<Branch> branchCollection) {
        this.branchCollection = branchCollection;
    }

    @XmlTransient
    public List<Branch> getBranchCollection1() {
        return branchCollection1;
    }

    public void setBranchCollection1(List<Branch> branchCollection1) {
        this.branchCollection1 = branchCollection1;
    }*/

    @XmlTransient
    public List<Roles> getRolesCollection() {
        return rolesCollection;
    }

    public void setRolesCollection(List<Roles> rolesCollection) {
        this.rolesCollection = rolesCollection;
    }

    @XmlTransient
    public List<Roles> getRolesCollection1() {
        return rolesCollection1;
    }

    public void setRolesCollection1(List<Roles> rolesCollection1) {
        this.rolesCollection1 = rolesCollection1;
    }

    @XmlTransient
    public List<UserRoles> getUserRolesCollection() {
        return userRolesCollection;
    }

    public void setUserRolesCollection(List<UserRoles> userRolesCollection) {
        this.userRolesCollection = userRolesCollection;
    }

    @XmlTransient
    public List<UserRoles> getUserRolesCollection1() {
        return userRolesCollection1;
    }

    public void setUserRolesCollection1(List<UserRoles> userRolesCollection1) {
        this.userRolesCollection1 = userRolesCollection1;
    }

    @XmlTransient
    public List<UserRoles> getUserRolesCollection2() {
        return userRolesCollection2;
    }

    public void setUserRolesCollection2(List<UserRoles> userRolesCollection2) {
        this.userRolesCollection2 = userRolesCollection2;
    }
    
    @XmlTransient
    public List<Permissions> getPermissionsCollection() {
        return permissionsCollection;
    }

    public void setPermissionsCollection(List<Permissions> permissionsCollection) {
        this.permissionsCollection = permissionsCollection;
    }
    
    @XmlTransient
    public List<Permissions> getPermissionsCollection1() {
        return permissionsCollection1;
    }

    public void setPermissionsCollection1(List<Permissions> permissionsCollection1) {
        this.permissionsCollection1 = permissionsCollection1;
    }

    @XmlTransient
    public List<CustomerOrders> getCustomerOrdersCollection() {
        return CustomerOrdersCollection;
    }

    public void setCustomerOrdersCollection(List<CustomerOrders> CustomerOrdersCollection) {
        this.CustomerOrdersCollection = CustomerOrdersCollection;
    }
    
    @XmlTransient
    public List<CustomerOrders> getCustomerOrdersCollection1() {
        return CustomerOrdersCollection1;
    }

    public void setCustomerOrdersCollection1(List<CustomerOrders> CustomerOrdersCollection1) {
        this.CustomerOrdersCollection1 = CustomerOrdersCollection1;
    }
    
    /*public Branch getUsrBrCode() {
		return usrBrCode;
	}

	public void setUsrBrCode(Branch usrBrCode) {
		this.usrBrCode = usrBrCode;
	}
    public String getUsrBrCode2() {
		return usrBrCode2;
	}

	public void setUsrBrCode2(String usrBrCode2) {
		this.usrBrCode2 = usrBrCode2;
	}

	 @XmlTransient
	    public Collection<Products> getProductsCollection() {
	        return productsCollection;
	    }

	    public void setProductsCollection(List<Products> productsCollection) {
	        this.productsCollection = productsCollection;
	    }

	    @XmlTransient
	    public List<Products> getProductsCollection1() {
	        return productsCollection1;
	    }

	    public void setProductsCollection1(List<Products> productsCollection1) {
	        this.productsCollection1 = productsCollection1;
	    }

	    @XmlTransient
	    public List<Taxes> getTaxesCollection() {
	        return taxesCollection;
	    }

	    public void setTaxesCollection(List<Taxes> taxesCollection) {
	        this.taxesCollection = taxesCollection;
	    }

	    @XmlTransient
	    public List<Taxes> getTaxesCollection1() {
	        return taxesCollection1;
	    }

	    public void setTaxesCollection1(List<Taxes> taxesCollection1) {
	        this.taxesCollection1 = taxesCollection1;
	    }

	    @XmlTransient
	    public List<Items> getItemsCollection() {
	        return itemsCollection;
	    }

	    public void setItemsCollection(List<Items> itemsCollection) {
	        this.itemsCollection = itemsCollection;
	    }

	    @XmlTransient
	    public List<Items> getItemsCollection1() {
	        return itemsCollection1;
	    }

	    public void setItemsCollection1(List<Items> itemsCollection1) {
	        this.itemsCollection1 = itemsCollection1;
	    }

	    @XmlTransient
	    public List<Categories> getCategoriesCollection() {
	        return categoriesCollection;
	    }

	    public void setCategoriesCollection(List<Categories> categoriesCollection) {
	        this.categoriesCollection = categoriesCollection;
	    }

	    @XmlTransient
	    public List<Categories> getCategoriesCollection1() {
	        return categoriesCollection1;
	    }

	    public void setCategoriesCollection1(List<Categories> categoriesCollection1) {
	        this.categoriesCollection1 = categoriesCollection1;
	    }
	    
	    @XmlTransient
	    public List<Invoices> getInvoicesCollection() {
	        return invoicesCollection;
	    }

	    public void setInvoicesCollection(List<Invoices> invoicesCollection) {
	        this.invoicesCollection = invoicesCollection;
	    }
	    
	    @XmlTransient
	    public List<TrialbAccounts> getTrialbAccountsCollection() {
	        return trialbAccountsCollection;
	    }

	    public void setTrialbAccountsCollection(List<TrialbAccounts> trialbAccountsCollection) {
	        this.trialbAccountsCollection = trialbAccountsCollection;
	    }
	    @XmlTransient
	    public List<Customers> getCustomersCollection() {
	        return customersCollection;
	    }

	    public void setCustomersCollection(List<Customers> customersCollection) {
	        this.customersCollection = customersCollection;
	    }
	    @XmlTransient
	    public List<Accounts> getAccountsCollection() {
	        return accountsCollection;
	    }

	    public void setAccountsCollection(List<Accounts> accountsCollection) {
	        this.accountsCollection = accountsCollection;
	    }*/


    @Override
    public int hashCode() {
        int hash = 0;
        hash += (usrCode != null ? usrCode.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Users)) {
            return false;
        }
        Users other = (Users) object;
        if ((this.usrCode == null && other.usrCode != null) || (this.usrCode != null && !this.usrCode.equals(other.usrCode))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.erp.entities.Users[ usrCode=" + usrCode + " ]";
    }
    
}
