package com.muchallen.stoq.services;

import com.muchallen.stoq.entities.Bonds;
import com.muchallen.stoq.elements.RestRequestObject;
import com.muchallen.stoq.elements.RestResponseObject;
import com.muchallen.stoq.repositories.BondsRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class BondsService {

	@Autowired
	private BondsRepository bondsRepository;

	public RestResponseObject listall(Bonds broker, Pageable pageable) {
		RestResponseObject resp = new RestResponseObject();

		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		try {
			resp.setPayload(this.bondsRepository.findAllBonds(pageable));
			resp.setRequestStatus(true);
			resp.setMessage("Success listall Bonds");
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}

	public RestResponseObject list(Bonds broker, Pageable pageable) {
		RestResponseObject resp = new RestResponseObject();

		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		try {
			resp.setPayload(this.bondsRepository.findAll());
			resp.setRequestStatus(true);
			resp.setMessage("Success listall Bonds");
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}

	public RestResponseObject search(Bonds bond, Pageable pageable) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		Page<Bonds> brk = this.bondsRepository.findByIssue(bond.getBonIssueNo(), pageable);
		try {
			if (brk == null) {
				resp.setMessage("Bonds not found");
				resp.setRequestStatus(true);
			} else if (!brk.hasContent()) {
				resp.setPayload(brk);
				resp.setRequestStatus(true);
				resp.setMessage("Bonds not found");
			} else {
				resp.setPayload(brk);
				resp.setRequestStatus(true);
				resp.setMessage("Success Bonds");
			}
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}

	public RestResponseObject edit(Bonds req) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Error creating Bonds " + req.getBonIssueNo());
		resp.setPayload(null);
		resp.setRequestStatus(false);
		Bonds brk = this.bondsRepository.findByIssueNo(req.getBonIssueNo());
		try {
			if (brk == null) {
				resp.setMessage("Bonds not found");
				resp.setRequestStatus(true);
			} else if ((((brk.getBonStatus() == 1) ? 1 : 0) | ((brk.getBonStatus() == 2) ? 1 : 0)) != 0) {
				brk.setBonIssueNo(req.getBonIssueNo());
				brk.setBonIsinCode(req.getBonIsinCode());

				brk.setBonBtType(req.getBonBtType());

				brk.setBonIssueDate(req.getBonIssueDate());
				brk.setBonLastCouponPaymentDate(req.getBonLastCouponPaymentDate());
				brk.setBonNextCouponPaymentDate(req.getBonNextCouponPaymentDate());
				brk.setBonMaturityDate(req.getBonMaturityDate());
				brk.setBonTenorToMaturity(req.getBonTenorToMaturity());
				brk.setBonOustandingAmount(req.getBonOustandingAmount());
				brk.setBonFixedCouponRate(req.getBonFixedCouponRate());
				brk.setBonImpliedYield(req.getBonImpliedYield());
				brk.setBonPricePer100(req.getBonPricePer100());
				brk.setBonAccruedIntPer100(req.getBonAccruedIntPer100());
				brk.setBonDirtyPricePer100(req.getBonDirtyPricePer100());
				brk.setBonStatus(2);
				resp.setMessage("Bonds Edit Successfull ");
				Bonds createdbroker = (Bonds) this.bondsRepository.save(brk);
				resp.setPayload(createdbroker);
				resp.setRequestStatus(true);
			} else {
				resp.setMessage("Bonds is Inactive");
			}
		} catch (Exception e) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(e.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}

	public RestResponseObject create(Bonds req) {
		Bonds brk = new Bonds();
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Error creating Bonds " + req.getBonIssueNo());
		resp.setPayload(null);
		resp.setRequestStatus(false);
		System.out.println("Printed Bonds Create " + req.getBonIssueNo());
		try {
			brk.setBonIssueNo(req.getBonIssueNo());
			brk.setBonIsinCode(req.getBonIsinCode());

			brk.setBonBtType(req.getBonBtType());

			brk.setBonIssueDate(req.getBonIssueDate());
			brk.setBonLastCouponPaymentDate(req.getBonLastCouponPaymentDate());
			brk.setBonNextCouponPaymentDate(req.getBonNextCouponPaymentDate());
			brk.setBonMaturityDate(req.getBonMaturityDate());
			brk.setBonTenorToMaturity(req.getBonTenorToMaturity());
			brk.setBonOustandingAmount(req.getBonOustandingAmount());
			brk.setBonFixedCouponRate(req.getBonFixedCouponRate());
			brk.setBonImpliedYield(req.getBonImpliedYield());
			brk.setBonPricePer100(req.getBonPricePer100());
			brk.setBonAccruedIntPer100(req.getBonAccruedIntPer100());
			brk.setBonDirtyPricePer100(req.getBonDirtyPricePer100());
			brk.setBonStatus(2);
			resp.setMessage("Bonds Edit Successfull ");
			Bonds createdbroker = (Bonds) this.bondsRepository.save(brk);
			resp.setMessage("Success Bonds creation");
			resp.setPayload(createdbroker);
			resp.setRequestStatus(true);
		} catch (Exception er) {
			resp.setMessage("Server Error. Please try again later.");
			System.err.println(er.toString());
			resp.setRequestStatus(true);
		}
		return resp;
	}

	public RestResponseObject approve(RestRequestObject<Bonds[]>req) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		for (Bonds r : (Bonds[]) req.getObject()) {
			System.out.println("Length of Object" + ((Bonds[]) req.getObject()).length);
			Bonds brk = this.bondsRepository.findByIssueNo(r.getBonIssueNo());
			if (brk == null) {
				resp.setMessage("Bonds not found");
				resp.setRequestStatus(true);
			} else if (brk.getBonStatus() == 2) {
				try {
					brk.setBonStatus(1);
					resp.setMessage("Bonds Approval Successfull");
					resp.setRequestStatus(true);
					this.bondsRepository.save(brk);
				} catch (Exception e) {
					resp.setMessage("Server Error. Please try again later.");
					System.err.println(e.toString());
					resp.setRequestStatus(true);
				}
			} else {
				resp.setMessage("Bonds has not been marked for approval");
			}
		}
		return resp;
	}

	public RestResponseObject reject(RestRequestObject<Bonds[]> req) {
		RestResponseObject resp = new RestResponseObject();
		resp.setMessage("Not Found");
		resp.setPayload(null);
		resp.setRequestStatus(false);
		for (Bonds r : (Bonds[]) req.getObject()) {
			Bonds brk = this.bondsRepository.findByIssueNo(r.getBonIssueNo());
			if (brk == null) {
				resp.setMessage("customers not found");
				resp.setRequestStatus(true);
			} else if (brk.getBonStatus() != 3) {
				try {
					brk.setBonStatus(3);
					resp.setMessage("Bonds Rejection Successfull");
					resp.setRequestStatus(true);
					this.bondsRepository.save(brk);
				} catch (Exception e) {
					resp.setMessage("Server Error. Please try again later.");
					System.err.println(e.toString());
					resp.setRequestStatus(true);
				}
			} else {
				resp.setMessage("Bonds has not been marked for approval");
			}
		}
		return resp;
	}

}
