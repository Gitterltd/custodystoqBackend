package com.muchallen.stoq.repositories;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import com.muchallen.stoq.entities.Roles;
import com.muchallen.stoq.entities.Users;

public interface RolesRepository extends PagingAndSortingRepository<Roles, Integer> {
	Roles findByRoleCode(Integer paramBigDecimal);

	@Query("select b from Roles b order by b.roleCode DESC")
	Page<Roles> findAllByRoleCode(Pageable paramPageable);

	@Query("select b from Roles b order by b.roleCode DESC")
	List<Roles> findAllRoleCodes();

	@Query("select a from Roles a  where a.roleCode not in(select b.usroleRoleCode from UserRoles b where b.usroleUsrCode =:userCode)and a.roleStatus='1'")
	Page<Roles> findSpecific(@Param("userCode") Users paramUsers, Pageable paramPageable);

	@Query("select a.roleName from Roles a  where a.roleCode in(select b.usroleRoleCode from UserRoles b where b.usroleUsrCode =:userCode and b.usroleStatus='1')")
	String[] findRoles(@Param("userCode") Users paramUsers);
}
