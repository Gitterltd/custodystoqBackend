package com.muchallen.stoq.repositories;

import com.muchallen.stoq.entities.Customers;
import com.muchallen.stoq.entities.CustomerOrders;
import com.muchallen.stoq.entities.Companies;

import java.util.Date;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

public interface CustomerOrderRepository extends PagingAndSortingRepository<CustomerOrders, Integer>{

	@Query("SELECT c FROM CustomerOrders c WHERE c.coCusCode = :cusCode")
	Page<CustomerOrders> findByCustomer(@Param("cusCode")Customers customer, Pageable paramPageable);
	
	@Query("SELECT c FROM CustomerOrders c WHERE c.coCompId = :compId")
	Page<CustomerOrders> findByCompanies(@Param("compId")Companies companies, Pageable paramPageable);
	
	@Query("SELECT c FROM CustomerOrders c WHERE c.coId = :coCompId")
	Page<CustomerOrders> findByOrder(@Param("coCompId")CustomerOrders order, Pageable paramPageable);
	
	@Query("SELECT c FROM CustomerOrders c WHERE c.coId = :coCompId")
	Page<CustomerOrders> findByComp(@Param("coCompId")CustomerOrders order, Pageable paramPageable);

	@Query("SELECT c FROM CustomerOrders c WHERE c.coId = :coId")
	CustomerOrders findByCustomerOrder(@Param("coId")CustomerOrders co);
	
	CustomerOrders findByCoId(Integer coId);

	@Query("SELECT c FROM CustomerOrders c WHERE c.coDate BETWEEN :startDate AND :endDate")
	Page<CustomerOrders> findByDateRange(@Param("startDate") Date startDate, @Param("endDate") Date endDate, Pageable pageable);

	@Query("SELECT c FROM CustomerOrders c WHERE c.coCompId.compName = :compName")
	Page<CustomerOrders> findByCompanyReport(@Param("compName") String compName, Pageable pageable);

	@Query("SELECT c FROM CustomerOrders c WHERE c.coBonId.bonBtType.btDescription = :btDescription")
	Page<CustomerOrders> findByBondType(@Param("btDescription") String btDescription, Pageable pageable);

	@Query("SELECT c FROM CustomerOrders c WHERE c.coCompId IS NOT NULL AND c.coBuyPrice IS NOT NULL AND YEAR(c.coDate) = :year")
	List<CustomerOrders> findCompanyBuyOrders(@Param("year") int year);

	@Query("SELECT c FROM CustomerOrders c WHERE c.coCompId IS NOT NULL AND c.coSellPrice IS NOT NULL AND YEAR(c.coDate) = :year")
	List<CustomerOrders> findCompanySellOrders(@Param("year") int year);

	@Query("SELECT c FROM CustomerOrders c WHERE c.coBonId IS NOT NULL AND c.coBuyPrice IS NOT NULL AND YEAR(c.coDate) = :year")
	List<CustomerOrders> findBondBuyOrders(@Param("year") int year);

	@Query("SELECT c FROM CustomerOrders c WHERE c.coBonId IS NOT NULL AND c.coSellPrice IS NOT NULL AND YEAR(c.coDate) = :year")
	List<CustomerOrders> findBondSellOrders(@Param("year") int year);
}
