package com.muchallen.stoq.elements;

import com.muchallen.stoq.entities.CustomerOrders;
import java.util.List;

public class DashboardData {

    private List<CustomerOrders> companyBuyOrders;
    private List<CustomerOrders> companySellOrders;
    private List<CustomerOrders> bondBuyOrders;
    private List<CustomerOrders> bondSellOrders;

    public DashboardData(List<CustomerOrders> companyBuyOrders,
                         List<CustomerOrders> companySellOrders,
                         List<CustomerOrders> bondBuyOrders,
                         List<CustomerOrders> bondSellOrders) {
        this.companyBuyOrders = companyBuyOrders;
        this.companySellOrders = companySellOrders;
        this.bondBuyOrders = bondBuyOrders;
        this.bondSellOrders = bondSellOrders;
    }

    public List<CustomerOrders> getCompanyBuyOrders() {
        return companyBuyOrders;
    }

    public List<CustomerOrders> getCompanySellOrders() {
        return companySellOrders;
    }

    public List<CustomerOrders> getBondBuyOrders() {
        return bondBuyOrders;
    }

    public List<CustomerOrders> getBondSellOrders() {
        return bondSellOrders;
    }
}
