package com.muchallen.stoq.repositories;

import com.muchallen.stoq.entities.Bonds;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

public interface BondsRepository extends PagingAndSortingRepository<Bonds, Integer>{
	
	
	@Query("SELECT b FROM Bonds b WHERE b.bonIssueNo like %?1%")
	Bonds findByIssueNo(String paramString);
	
	@Query("SELECT b FROM Bonds b WHERE b.bonIssueNo like %?1%")
	Page<Bonds> findByIssue(String paramString,Pageable pageable);

	@Query("SELECT b FROM Bonds b where b.bonIsinCode !='1'")
	Page<Bonds> findAllBonds(Pageable pageable);
	
	@Query("SELECT b FROM Bonds b WHERE b.bonIssueNo like %?1%")
	Bonds findByIssue(String paramString);
}
