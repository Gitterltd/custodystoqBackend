package com.muchallen.stoq.services;

import com.muchallen.stoq.elements.DashboardData;
import com.muchallen.stoq.elements.RestResponseObject;
import com.muchallen.stoq.repositories.CustomerOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    @Autowired
    private CustomerOrderRepository customerOrderRepository;

    public RestResponseObject getDashboardData(int year) {
        RestResponseObject resp = new RestResponseObject();
        resp.setMessage("Not Found");
        resp.setPayload(null);
        resp.setRequestStatus(false);
        try {
            DashboardData data = new DashboardData(
                    customerOrderRepository.findCompanyBuyOrders(year),
                    customerOrderRepository.findCompanySellOrders(year),
                    customerOrderRepository.findBondBuyOrders(year),
                    customerOrderRepository.findBondSellOrders(year)
            );
            resp.setPayload(data);
            resp.setRequestStatus(true);
            resp.setMessage("Success");
        } catch (Exception e) {
            resp.setMessage("Server Error. Please try again later.");
            System.err.println(e.toString());
        }
        return resp;
    }
}
