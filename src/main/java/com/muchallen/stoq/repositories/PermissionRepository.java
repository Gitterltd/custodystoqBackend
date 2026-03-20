package com.muchallen.stoq.repositories;

import java.math.BigDecimal;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;

import com.muchallen.stoq.entities.Permissions;
import com.muchallen.stoq.entities.Users;

public interface PermissionRepository extends PagingAndSortingRepository<Permissions, Integer>{
	Permissions findByPermCode(Integer paramBigDecimal);
	
	@Query("select p from Permissions p ")
	Page<Permissions> findAll(Pageable pageable);
}
