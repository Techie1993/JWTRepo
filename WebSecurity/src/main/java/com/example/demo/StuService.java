package com.example.demo;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Repository;

@Repository
public class StuService implements UserDetailsService {

	@Autowired
	private StuRepo srepo;
	
	@Autowired
	private BCryptPasswordEncoder pwdEncode;
	
	
	public Students SaveStuds(Students studs) {
		
		System.out.println("Saved Student name is:"+studs.getSname());
		System.out.println("Saved Student email is:"+studs.getSemail());
		System.out.println("Saved Student Id is:"+studs.getSid());
	
		String encode=pwdEncode.encode(studs.getSpwd());
		studs.setSpwd(encode);
		return srepo.save(studs);
	}


	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		Students studs=srepo.findBySemail(username);
		  
		if(studs==null) {
			throw new UsernameNotFoundException("User Not Found:"+username);
		}
		return new org.springframework.security.core.userdetails.User(
	            studs.getSemail(),
	            studs.getSpwd(),
	            Collections.emptyList());
	    }
	
	
	
		public void DeleteById(int sid) {
			srepo.deleteById(sid);
		}
		
    }
