package com.muchallen.stoq.repositories;

import java.math.BigInteger;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import com.muchallen.stoq.entities.Users;

public interface UsersRepository extends PagingAndSortingRepository<Users, Integer> {
	
	@Query("select u from Users u order by u.usrCode DESC")
	Page<Users> findAll(Pageable pageable);

	Users findByusrNameIgnoreCase(String paramString);

//	Users findByUsrEmail1(String paramString);
	
	@Query("select a from Users a  where a.usrEmail =:usrEmail")
	Users findByUsrEmail(@Param("usrEmail") String paramString);

	Users findByUsrCode(Integer usrCode);
	
	@Query("select a from Users a  where a.usrCode =:usrcode")
	Users findByusrCode(@Param("usrcode") Integer usrCode);
	
	@Query("select a from Users a  where a.usrCode =:usrcode")
	Users findByusrCode1(@Param("usrcode") Users users);
	
	@Query("select a from Users a  where a.usrCode =:usrcode")
	Users findByusrCode2(@Param("usrcode") int usercode);

//	@Query("select a from Users a  where a.usrBrkCode =:batBrkCode")
	@Query("select a from Users a ")
	Page<Users> findSpecific(@Param("usrEmail") Users user, Pageable paramPageable);
	
}
