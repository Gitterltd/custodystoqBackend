package com.muchallen.stoq.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.muchallen.stoq.entities.BondType;

import com.muchallen.stoq.elements.RestResponseObject;
import com.muchallen.stoq.repositories.BondTypeRepository;

@Service
public class BondTypeService {

	@Autowired
	private BondTypeRepository bondTypeRepository;
	
	public RestResponseObject listall(BondType broker, Pageable pageable) {
		RestResponseObject resp = new RestResponseObject();

		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		try {
			resp.setPayload(this.bondTypeRepository.findAll(pageable));
			resp.setRequestStatus(true);
			resp.setMessage("Success listall BondType");
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}
	
	public RestResponseObject list(BondType broker, Pageable pageable) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		try {
			resp.setPayload(this.bondTypeRepository.findAll());
			resp.setRequestStatus(true);
			resp.setMessage("Success All BondType");
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}
	
	public RestResponseObject search(BondType bt, Pageable pageable) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		Page<BondType> brk = this.bondTypeRepository.findBondTypeByDesc(bt.getBtDescription(), pageable);
		try {
			if (brk == null) {
				resp.setMessage("BondType not found");
				resp.setRequestStatus(true);
			} else if (!brk.hasContent()) {
				resp.setPayload(brk);
				resp.setRequestStatus(true);
				resp.setMessage("BondType not found");
			} else {
				resp.setPayload(brk);
				resp.setRequestStatus(true);
				resp.setMessage("Success BondType");
			}
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}
	
}
