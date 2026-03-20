package com.muchallen.stoq.utils;

import com.auth0.jwt.JWTSigner;
import com.muchallen.stoq.entities.Users;
import com.muchallen.stoq.repositories.UsersRepository;
import com.muchallen.stoq.utils.TokenClass;
import com.muchallen.stoq.utils.UserLogin;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.UUID;
import javax.naming.NamingException;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginLdapUtl {
	protected final Logger log = LoggerFactory.getLogger(getClass());

	@Autowired
	private UsersRepository userRepository;

	public DirContext ldapUser(Users usr, UserLogin request) {
		Hashtable<Object, Object> env = new Hashtable<>();
		env.put("java.naming.factory.initial", "com.sun.jndi.ldap.LdapCtxFactory");
		env.put("java.naming.provider.url", "ldap://172.16.4.139:389");
		env.put("java.naming.security.authentication", "simple");
		env.put("java.naming.security.principal", "HERCULES\\" + request.getUserName());
		env.put("java.naming.security.credentials", request.getPassword());
		DirContext ctx = null;
		try {
			ctx = new InitialDirContext(env);
		} catch (NamingException e) {
			e.printStackTrace();
		}
		return ctx;
	}

	public TokenClass generateToken(Users user) {
		TokenClass tk = new TokenClass();
		String myToken = "";
		tk.setAuthSalt(UUID.randomUUID().toString());
		try {
			JWTSigner jwtSigner = new JWTSigner(tk.getAuthSalt());
			Map<String, Object> map = new HashMap<>();
			map.put("username", user.getUsrEmail().trim());
			JWTSigner.Options options = new JWTSigner.Options();
			options.setJwtId(true);
			tk.setToken(jwtSigner.sign(map, options));
		} catch (Exception ex) {
			this.log.error(ex.getLocalizedMessage());
		}
		return tk;
	}
}
