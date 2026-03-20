package com.muchallen.stoq.repositories;

import com.muchallen.stoq.entities.Sectors;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

public interface SectorsRepository extends PagingAndSortingRepository<Sectors, Integer>{
	
	@Query("SELECT s FROM Sectors s WHERE s.secName like %?1%")
	Page<Sectors> findBySectorByPageable(String paramString, Pageable paramPageable);
	
	@Query("SELECT s FROM Sectors s WHERE s.secId = :secId")
	Page<Sectors> findBySectorId(@Param("secId")Sectors sector,Pageable paramPageable);

	@Query("SELECT s FROM Sectors s WHERE s.secName = :secName")
	Sectors findBySectorName(String secName);
	
	@Query("SELECT s FROM Sectors s WHERE s.secId = :secId")
	Sectors findBySectorId(@Param("secId")Sectors sector);

}
