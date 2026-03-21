package com.muchallen.stoq.services;

import com.muchallen.stoq.elements.RestRequestObject;
import com.muchallen.stoq.elements.RestResponseObject;
import com.muchallen.stoq.entities.Customers;
import com.muchallen.stoq.entities.CustomerOrders;
import com.muchallen.stoq.entities.Bonds;
import com.muchallen.stoq.entities.Companies;
import com.muchallen.stoq.entities.Users;
import com.muchallen.stoq.repositories.BondsRepository;
import com.muchallen.stoq.repositories.CompaniesRepository;
import com.muchallen.stoq.repositories.CustomerOrderRepository;
import com.muchallen.stoq.repositories.CustomerRepository;

import java.util.Calendar;
import java.util.Date;  
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CustomerOrderService {
	
	@Autowired
	private CustomerOrderRepository customerOrderRepository;
	
	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private CompaniesRepository companiesRepository;
	
	@Autowired
	private BondsRepository  bondsRepository;
	
	public RestResponseObject listall(CustomerOrders broker, Pageable pageable) {
		RestResponseObject resp = new RestResponseObject();

		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		try {
			resp.setPayload(this.customerOrderRepository.findAll(pageable));
			resp.setRequestStatus(true);
			resp.setMessage("Success listall Customer Orders");
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}
	
	public RestResponseObject ordersByCustomer(CustomerOrders broker,Pageable pageable) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		try {
			String cusName = broker.getCoComments();
			Customers customer = customerRepository.findCustByName(cusName);
			resp.setPayload(this.customerOrderRepository.findByCustomer(customer,pageable) );
			resp.setRequestStatus(true);
			resp.setMessage("Success Customer Orders listed");
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	} 
	
	public RestResponseObject ordersByCompanies(CustomerOrders broker,Pageable pageable) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		try {
			
			Companies companies = broker.getCoCompId();
			Companies comp = companiesRepository.findByCompanyId(companies);
			resp.setPayload(this.customerOrderRepository.findByCompanies(comp,pageable) );
			resp.setRequestStatus(true);
			resp.setMessage("Success Company Orders listed");
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	} 
	
	public RestResponseObject search(CustomerOrders order, Pageable pageable) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		Page<CustomerOrders> brk = this.customerOrderRepository.findByOrder(order, pageable);
		try {
			if (brk == null) {
				resp.setMessage("CustomerOrders not found");
				resp.setRequestStatus(true);
			} else if (!brk.hasContent()) {
				resp.setPayload(brk);
				resp.setRequestStatus(true);
				resp.setMessage("CustomerOrders not found");
			} else {
				resp.setPayload(brk);
				resp.setRequestStatus(true);
				resp.setMessage("Success CustomerOrders");
			}
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}
	
	public RestResponseObject create(CustomerOrders req,Users user) {
		CustomerOrders brk = new CustomerOrders();
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Error creating customer order "+req.getCoCusCode());
		resp.setPayload(null);
		resp.setRequestStatus(false);
		System.out.println("Printed Customer Order Create " + req);
		try {
			
			Companies comp = companiesRepository.findByCompanyName(req.getCoCompId().getCompName());
			Customers cust = customerRepository.findCustByName(req.getCoCusCode().getCusSurname());	
			
			brk.setCoCusCode(cust);
			brk.setCoCompId(comp);
			brk.setCoBuyPrice(req.getCoBuyPrice());  
			brk.setCoSellPrice(req.getCoSellPrice()); 
			brk.setCoAmount(req.getCoAmount()); 
			brk.setCoBonId(req.getCoBonId());
			brk.setCoStatus(2);
			brk.setCoDate(Calendar.getInstance().getTime());
			brk.setCoComments(req.getCoComments());
			brk.setCoInputter(user);
			Date date = new Date();
			brk.setCoLastupdated(date);
			CustomerOrders createdorder = (CustomerOrders) this.customerOrderRepository.save(brk);
			resp.setMessage("Success Customer order creation");
			resp.setPayload(createdorder);
			resp.setRequestStatus(true);
		} catch (Exception er) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(er.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}
	
	public RestResponseObject edit(CustomerOrders req,Users user) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Error editing CustomerOrders "+req.getCoCusCode().getCusOtherNames());
		resp.setPayload(null);
		resp.setRequestStatus(false);
		CustomerOrders brk = this.customerOrderRepository.findByCoId(req.getCoId());
		
		try {
			if (brk == null) {
				resp.setMessage("Customer order not found");
				resp.setRequestStatus(true);
			} else if ((((brk.getCoStatus()==1) ? 1 : 0)
					| ((brk.getCoStatus()==2) ? 1 : 0)) != 0) {
				
				Companies comp = companiesRepository.findByCompanyName(req.getCoCompId().getCompName());
				Customers cust = customerRepository.findByCustInt(req.getCoCusCode().getCusCode());
				Bonds bon = bondsRepository.findByIssue(req.getCoBonId().getBonIssueNo());
				
				brk.setCoCusCode(cust);
				brk.setCoCompId(comp);
				brk.setCoBonId(bon);
				brk.setCoBuyPrice(req.getCoBuyPrice());  
				brk.setCoSellPrice(req.getCoSellPrice()); 
				brk.setCoAmount(req.getCoAmount()); 
				brk.setCoStatus(2);
				brk.setCoComments(req.getCoComments());
				brk.setCoInputter(user);
				Date date = new Date();
				brk.setCoLastupdated(date);
				resp.setMessage("Customer order Edit Successfull ");
				CustomerOrders createdbroker = (CustomerOrders) this.customerOrderRepository.save(brk);
				resp.setPayload(createdbroker);
				resp.setRequestStatus(true);
			} else {
				resp.setMessage("Customer order is Inactive");
			}
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}

	public RestResponseObject approve(RestRequestObject<CustomerOrders[]> req,Users user) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		for (CustomerOrders r : (CustomerOrders[]) req.getObject()) {
			System.out.println("Length of Object" + ((CustomerOrders[]) req.getObject()).length);
			CustomerOrders brk = this.customerOrderRepository.findByCoId(r.getCoId());
			if (brk == null) {
				resp.setMessage("customer order not found");
				resp.setRequestStatus(true);
			} else if (brk.getCoStatus()==2) {
				try {
					brk.setCoStatus(3);
					brk.setCoAuthoriser(user);
					resp.setMessage("customer order Approval Successfull");
					resp.setRequestStatus(true);
					this.customerOrderRepository.save(brk);
				} catch (Exception e) {
					resp.setMessage("Server Error. Please try again later.");
					System.err.println(e.toString());
					resp.setRequestStatus(true);
				}
			} else {
				resp.setMessage("customer order has not been marked for approval");
			}
		}
		return resp;
	}

	public RestResponseObject reportByDateRange(Date startDate, Date endDate, Pageable pageable) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		try {
			resp.setPayload(this.customerOrderRepository.findByDateRange(startDate, endDate, pageable));
			resp.setRequestStatus(true);
			resp.setMessage("Success");
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(false);
		}
		return resp;
	}

	public RestResponseObject reportByCompany(String compName, Pageable pageable) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		try {
			resp.setPayload(this.customerOrderRepository.findByCompanyReport(compName, pageable));
			resp.setRequestStatus(true);
			resp.setMessage("Success");
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(false);
		}
		return resp;
	}

	public RestResponseObject reportByBondType(String btDescription, Pageable pageable) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		try {
			resp.setPayload(this.customerOrderRepository.findByBondType(btDescription, pageable));
			resp.setRequestStatus(true);
			resp.setMessage("Success");
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(false);
		}
		return resp;
	}

	public RestResponseObject reject(RestRequestObject<CustomerOrders[]> req,Users user) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		for (CustomerOrders r : (CustomerOrders[]) req.getObject()) {
			CustomerOrders brk = this.customerOrderRepository.findByCoId(r.getCoId());
			if (brk == null) {
				resp.setMessage("CustomerOrders not found");
				resp.setRequestStatus(true);
			} else if (brk.getCoStatus()!=3) {
				try {
					brk.setCoStatus(3);
					brk.setCoAuthoriser(user);
					resp.setMessage("Customer Order Rejection Successfull");
					resp.setRequestStatus(true);
					this.customerOrderRepository.save(brk);
				} catch (Exception e) {
					resp.setMessage("Server Error. Please try again later.");
					System.err.println(e.toString());
					resp.setRequestStatus(true);
				}
			} else {
				resp.setMessage("Customer Order has not been marked for approval");
			}
		}
		return resp;
	}

}
