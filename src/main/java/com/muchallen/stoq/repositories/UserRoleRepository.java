package com.muchallen.stoq.repositories;

import java.math.BigDecimal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import com.muchallen.stoq.entities.Roles;
import com.muchallen.stoq.entities.UserRoles;
import com.muchallen.stoq.entities.Users;

public interface UserRoleRepository extends PagingAndSortingRepository<UserRoles, Integer> {
	UserRoles findByUsroleCode(Integer paramBigDecimal);

	@Query("select r.roleName, u.usroleStatus,r.roleCode from Roles r, UserRoles u where r.roleCode = u.usroleRoleCode and u.usroleUsrCode =:userCode")
	Page<UserRoles> findSpecific(@Param("userCode") Users paramUsers, Pageable paramPageable);

	@Query("select a from UserRoles a where a.usroleUsrCode =:userCode and a.usroleRoleCode =:roleCode")
	UserRoles findForDeletion(@Param("userCode") Users paramUsers, @Param("roleCode") Roles paramRoles);

	Page<UserRoles> findByUsroleUsrCode(Users paramUsers, Pageable paramPageable);

	UserRoles findByUsroleUsrCode(Users paramUsers);
}
