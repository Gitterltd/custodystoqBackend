package com.muchallen.stoq.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import com.muchallen.stoq.entities.BondType;

public interface BondTypeRepository extends PagingAndSortingRepository<BondType, Integer> {
	
	@Query("SELECT b FROM BondType b WHERE b.btDescription like %?1%")
	Page<BondType> findBondTypeByDesc(String paramString,Pageable pageable);

}
