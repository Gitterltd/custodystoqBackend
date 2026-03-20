package com.muchallen.stoq.services;

import com.muchallen.stoq.elements.RestRequestObject;
import com.muchallen.stoq.elements.RestResponseObject;
import com.muchallen.stoq.entities.Customers;
import com.muchallen.stoq.entities.Users;
import com.muchallen.stoq.repositories.CustomerRepository;

import java.math.BigInteger;
import java.util.Calendar;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {
	
	@Autowired
	private CustomerRepository customerRepository;

	public RestResponseObject listall(Customers broker, Pageable pageable) {
		RestResponseObject resp = new RestResponseObject();

		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		try {
			resp.setPayload(this.customerRepository.findAll(pageable));
			resp.setRequestStatus(true);
			resp.setMessage("Success listall Customers");
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}

	public RestResponseObject list(Customers broker) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		try {
			resp.setPayload(this.customerRepository.findAll());
			resp.setRequestStatus(true);
			resp.setMessage("Success Customers list");
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}
	
	 public RestResponseObject list(Customers broker,Pageable pageable) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		try {
			resp.setPayload(this.customerRepository.findByCustCode1(broker,pageable) );
			resp.setRequestStatus(true);
			resp.setMessage("Success Customer listed");
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	} 

	public RestResponseObject search(Customers cust, Pageable pageable) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		Page<Customers> brk = this.customerRepository.findByCustName(cust.getCusSurname(), pageable);
		try {
			if (brk == null) {
				resp.setMessage("customer not found");
				resp.setRequestStatus(true);
			} else if (!brk.hasContent()) {
				resp.setPayload(brk);
				resp.setRequestStatus(true);
				resp.setMessage("customer not found");
			} else {
				resp.setPayload(brk);
				resp.setRequestStatus(true);
				resp.setMessage("Success customers");
			}
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}

	public RestResponseObject create(Customers req,Users user) {
		Customers brk = new Customers();
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Error creating customers "+req.getCusOtherNames());
		resp.setPayload(null);
		resp.setRequestStatus(false);
		System.out.println("Printed Customer Create " + req);
		try {
			brk.setCusSurname(req.getCusSurname());
			brk.setCusOtherNames(req.getCusOtherNames());
			brk.setCusAddress(req.getCusAddress());  
			brk.setCusTown(req.getCusTown()); 
			brk.setCusMobilePhone(req.getCusMobilePhone()); 
			brk.setCusIdNo(req.getCusIdNo());
			brk.setCusEmail(req.getCusEmail());
			brk.setCusStatus(2);
			//brk.setCusTaxExmpt(req.getCusTaxExmpt());
			brk.setCusPostalCode(req.getCusPostalCode());
			brk.setCusStreet(req.getCusStreet());
			brk.setCusInputter(user);
			brk.setCusDate(Calendar.getInstance().getTime());
			brk.setCusCdate(Calendar.getInstance().getTime());
			brk.setCusMdate(Calendar.getInstance().getTime());
			Customers createdcustomer = (Customers) this.customerRepository.save(brk);
			resp.setMessage("Success Customer creation");
			resp.setPayload(createdcustomer);
			resp.setRequestStatus(true);
		} catch (Exception er) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(er.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}

	public RestResponseObject edit(Customers req,Users user) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Error creating customers "+req.getCusOtherNames());
		resp.setPayload(null);
		resp.setRequestStatus(false);
		Customers brk = this.customerRepository.findByCustInt(req.getCusCode());
		try {
			if (brk == null) {
				resp.setMessage("customers not found");
				resp.setRequestStatus(true);
			} else if ((((brk.getCusStatus()==1) ? 1 : 0)
					| ((brk.getCusStatus()==2) ? 1 : 0)) != 0) {
				brk.setCusSurname(req.getCusSurname());
				brk.setCusOtherNames(req.getCusOtherNames());
				brk.setCusAddress(req.getCusAddress());  
				brk.setCusTown(req.getCusTown()); 
				brk.setCusMobilePhone(req.getCusMobilePhone()); 
				brk.setCusIdNo(req.getCusIdNo());
				brk.setCusEmail(req.getCusEmail());
				brk.setCusStatus(2);
				//brk.setCusTaxExmpt(req.getCusTaxExmpt());
				brk.setCusPostalCode(req.getCusPostalCode());
				brk.setCusStreet(req.getCusStreet());
				brk.setCusDate(Calendar.getInstance().getTime());
				resp.setMessage("customers Edit Successfull ");
				Customers createdbroker = (Customers) this.customerRepository.save(brk);
				resp.setPayload(createdbroker);
				resp.setRequestStatus(true);
			} else {
				resp.setMessage("customers is Inactive");
			}
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}

	public RestResponseObject approve(RestRequestObject<Customers[]> req,Users user) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		for (Customers r : (Customers[]) req.getObject()) {
			System.out.println("Length of Object" + ((Customers[]) req.getObject()).length);
			Customers brk = this.customerRepository.findByCustInt(r.getCusCode());
			if (brk == null) {
				resp.setMessage("customers not found");
				resp.setRequestStatus(true);
			} else if (brk.getCusStatus()==2) {
				try {
					brk.setCusStatus(1);
					brk.setCusAuthoriser(user);
					brk.setCusMdate(Calendar.getInstance().getTime());
					resp.setMessage("customers Approval Successfull");
					resp.setRequestStatus(true);
					this.customerRepository.save(brk);
				} catch (Exception e) {
					resp.setMessage("Server Error. Please try again later.");
					System.err.println(e.toString());
					resp.setRequestStatus(true);
				}
			} else {
				resp.setMessage("customers has not been marked for approval");
			}
		}
		return resp;
	}

	public RestResponseObject reject(RestRequestObject<Customers[]> req,Users user) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		for (Customers r : (Customers[]) req.getObject()) {
			Customers brk = this.customerRepository.findByCust(r);
			if (brk == null) {
				resp.setMessage("customers not found");
				resp.setRequestStatus(true);
			} else if (brk.getCusStatus()!=3) {
				try {
					brk.setCusStatus(3);
					brk.setCusAuthoriser(user);
					brk.setCusMdate(Calendar.getInstance().getTime());
					resp.setMessage("customers Rejection Successfull");
					resp.setRequestStatus(true);
					this.customerRepository.save(brk);
				} catch (Exception e) {
					resp.setMessage("Server Error. Please try again later.");
					System.err.println(e.toString());
					resp.setRequestStatus(true);
				}
			} else {
				resp.setMessage("customers has not been marked for approval");
			}
		}
		return resp;
	}

}
