package com.muchallen.stoq.repositories;

import com.muchallen.stoq.entities.Companies;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

public interface CompaniesRepository extends PagingAndSortingRepository<Companies, Integer>{

	
	@Query("SELECT c FROM Companies c WHERE c.compName like %?1%")
	Page<Companies> findByCompNamePageable(String paramString, Pageable paramPageable);
	
	@Query("SELECT c FROM Companies c WHERE c.compId = :compId")
	Page<Companies> findByCompanyId(@Param("compId")Companies company,Pageable paramPageable);

	@Query("SELECT c FROM Companies c WHERE c.compName = :compName")
	Companies findByCompanyName(String compName);
	
	@Query("SELECT c FROM Companies c WHERE c.compId = :compId")
	Companies findByCompanyId(@Param("compId")Companies comp);
	
	Companies findByCompId(Integer compid);
	
	
}
