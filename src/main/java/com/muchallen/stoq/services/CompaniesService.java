package com.muchallen.stoq.services;

import com.muchallen.stoq.elements.RestRequestObject;
import com.muchallen.stoq.elements.RestResponseObject;
import com.muchallen.stoq.entities.Companies;
import com.muchallen.stoq.entities.Sectors;
import com.muchallen.stoq.entities.Users;
import com.muchallen.stoq.repositories.CompaniesRepository;
import com.muchallen.stoq.repositories.SectorsRepository;

import java.util.Calendar;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CompaniesService {

	@Autowired
	private CompaniesRepository companiesRepository;
	
	@Autowired
	private SectorsRepository sectorsRepository;

	public RestResponseObject listall(Companies broker, Pageable pageable) {
		RestResponseObject resp = new RestResponseObject();

		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		try {
			resp.setPayload(this.companiesRepository.findAll(pageable));
			resp.setRequestStatus(true);
			resp.setMessage("Success listall Companies");
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}

	public RestResponseObject listByCompId(Companies broker, Pageable pageable) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		try {
			resp.setPayload(this.companiesRepository.findByCompanyId(broker, pageable));
			resp.setRequestStatus(true);
			resp.setMessage("Success Company listed");
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}

	public RestResponseObject list(Companies broker, Pageable pageable) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		try {
			resp.setPayload(this.companiesRepository.findAll());
			resp.setRequestStatus(true);
			resp.setMessage("Success All Companies");
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}

	public RestResponseObject search(Companies cust, Pageable pageable) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		Page<Companies> brk = this.companiesRepository.findByCompNamePageable(cust.getCompName(), pageable);
		try {
			if (brk == null) {
				resp.setMessage("Companies not found");
				resp.setRequestStatus(true);
			} else if (!brk.hasContent()) {
				resp.setPayload(brk);
				resp.setRequestStatus(true);
				resp.setMessage("Companies not found");
			} else {
				resp.setPayload(brk);
				resp.setRequestStatus(true);
				resp.setMessage("Success Companies");
			}
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}

	public RestResponseObject create(Companies req, Users user) {
		Companies brk = new Companies();
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Error creating Companies " + req.getCompName());
		resp.setPayload(null);
		resp.setRequestStatus(false);
		System.out.println("Printed companiesRepository Create " + req);
		try {
			Sectors sectors = this.sectorsRepository.findBySectorId(brk.getCompSecId());

			brk.setCompSecId(sectors);
			brk.setCompName(req.getCompName());
			brk.setCompAbbr(req.getCompAbbr());
			Companies createdcompany = (Companies) this.companiesRepository.save(brk);
			resp.setMessage("Success Companies creation");
			resp.setPayload(createdcompany);
			resp.setRequestStatus(true);
		} catch (Exception er) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(er.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}

	public RestResponseObject edit(Companies req, Users user) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Error editing Companies " + req.getCompName());
		resp.setPayload(null);
		resp.setRequestStatus(false);

		Companies brk = this.companiesRepository.findByCompId(req.getCompId());
		try {
			if (brk == null) {
				resp.setMessage("Companies not found");
				resp.setRequestStatus(true);
			} else if ((((brk.getCompStatus() == 1) ? 1 : 0) | ((brk.getCompStatus() == 2) ? 1 : 0)) != 0) {
				Sectors sectors = this.sectorsRepository.findBySectorId(brk.getCompSecId());

				brk.setCompSecId(sectors);
				brk.setCompName(req.getCompName());
				brk.setCompAbbr(req.getCompAbbr());
				Companies createdcompany = (Companies) this.companiesRepository.save(brk);
				resp.setMessage("Success Companies creation");
				resp.setPayload(createdcompany);
				resp.setRequestStatus(true);
			} else {
				resp.setMessage("Company is Inactive");
			}
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}

	public RestResponseObject approve(RestRequestObject<Companies[]> req, Users user) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		for (Companies r : (Companies[]) req.getObject()) {
			System.out.println("Length of Object" + ((Companies[]) req.getObject()).length);
			Companies brk = this.companiesRepository.findByCompId(r.getCompId());
			if (brk == null) {
				resp.setMessage("Companies not found");
				resp.setRequestStatus(true);
			} else if (brk.getCompStatus() == 2) {
				try {
					brk.setCompStatus(1);
					resp.setMessage("Companies Approval Successfull");
					resp.setRequestStatus(true);
					this.companiesRepository.save(brk);
				} catch (Exception e) {
					resp.setMessage("Server Error. Please try again later.");
					System.err.println(e.toString());
					resp.setRequestStatus(true);
				}
			} else {
				resp.setMessage("Companies has not been marked for approval");
			}
		}
		return resp;
	}

	public RestResponseObject reject(RestRequestObject<Companies[]> req, Users user) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		for (Companies r : (Companies[]) req.getObject()) {
			Companies brk = this.companiesRepository.findByCompId(r.getCompId());
			if (brk == null) {
				resp.setMessage("Companies not found");
				resp.setRequestStatus(true);
			} else if (brk.getCompStatus() != 3) {
				try {
					brk.setCompStatus(3);
					resp.setMessage("Companies Rejection Successfull");
					resp.setRequestStatus(true);
					this.companiesRepository.save(brk);
				} catch (Exception e) {
					resp.setMessage("Server Error. Please try again later.");
					System.err.println(e.toString());
					resp.setRequestStatus(true);
				}
			} else {
				resp.setMessage("Companies has not been marked for approval");
			}
		}
		return resp;
	}

}
