package com.muchallen.stoq.repositories;

import com.muchallen.stoq.entities.Customers;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

public interface CustomerRepository extends PagingAndSortingRepository<Customers, Integer>{
	
	@Query("SELECT c FROM Customers c WHERE c.cusSurname like %?1%")
	Page<Customers> findByCustName(String paramString, Pageable paramPageable);
	
	@Query("SELECT c FROM Customers c WHERE c.cusSurname like %?1%")
	Customers findCustByName(String paramString);
	
	/* @Query("SELECT c FROM Customers c WHERE c.cusBrCode =:brCode")
	Page<Customers> findBranchCustomer(@Param("brCode") Branch branch, Pageable paramPageable); */
	
	@Query("SELECT c FROM Customers c WHERE c.cusCode = :cusCode")
	Page<Customers> findByCustCode1(@Param("cusCode")Customers customer, Pageable paramPageable);

	@Query("SELECT c FROM Customers c WHERE c.cusCode = :cusCode")
	Customers findByCust(@Param("cusCode")Customers customer);
	
	@Query("SELECT c FROM Customers c WHERE c.cusCode = :cuscode")
	Customers findByCustInt(int cuscode);
}
