package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StuController {

	@Autowired
	private StuService serv;
	
	@Autowired
	private AuthenticationManager authManager;
	
	
	@Autowired
	private JWTService jwtservice;
	
	// Logic for Registration
	
	@PostMapping("/register")
	public ResponseEntity<String>RegUser(@RequestBody Students studs){
		 Students Saved=serv.SaveStuds(studs);
		 
		if(Saved!=null) {
			return new ResponseEntity("Success",HttpStatus.CREATED);
		}else {
			return new ResponseEntity("Failed",HttpStatus.INTERNAL_SERVER_ERROR);
		}	
	}
	
	
	// Logic for Login
	@PostMapping("/login")
	public ResponseEntity<String>Login(@RequestBody Students studs){
		
		UsernamePasswordAuthenticationToken token=new UsernamePasswordAuthenticationToken(studs.getSemail(),studs.getSpwd());
		Authentication authenticate=authManager.authenticate(token);
		
		boolean status=authenticate.isAuthenticated();
		if(status) {
			return new ResponseEntity("Logged In",HttpStatus.OK);
		}else {
			return new ResponseEntity("Logged In Failed",HttpStatus.INTERNAL_SERVER_ERROR);
		}	
	}

	
	// Login for delete
	@DeleteMapping("/delete/{sid}")
	public void DeleteById(@PathVariable int sid) {
		serv.DeleteById(sid);
	}
	
	
	@PostMapping("/authenticate")
	public String authenticate(@RequestBody AuthRequest authrequest) {
		Authentication authenticate=authManager.authenticate(
				
				new UsernamePasswordAuthenticationToken(authrequest.getUsername(),
						authrequest.getPassword()));		
		
		if(authenticate.isAuthenticated()) {
			return jwtservice.generateToken(authrequest.getUsername());
			
		}
		return null;
		
	}
}
