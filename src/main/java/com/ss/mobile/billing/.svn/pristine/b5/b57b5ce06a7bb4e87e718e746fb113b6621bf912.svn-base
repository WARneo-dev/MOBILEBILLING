package com.ss.mobile.billing.controller;
 
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.Principal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ss.mobile.billing.model.User;
import com.ss.mobile.billing.model.UserData;
import com.ss.mobile.billing.repository.UserRepository;
import com.ss.mobile.billing.resources.APIKeyProperties;
import com.ss.mobile.billing.service.UserService;
 
@CrossOrigin(origins = "*")
@RestController
public class UserController {
 

    @Autowired
    private UserService userService;
    
    @Autowired
    private UserRepository userRepository; 
 
    private BCryptPasswordEncoder bCryptPasswordEncoder;
    
    @Autowired
    private APIKeyProperties apiKeyProperties;
    
    
    
    @CrossOrigin(origins = "*")
    @PostMapping("/api/v1/user/login")
    public ResponseEntity<?> login(HttpServletRequest request){
    	// @RequestParam("username") String username, @RequestParam("uservalue") String uservalue,
    	System.out.println("Login..........GEN KEY :: ");
    	
    	String key = apiKeyProperties.getApiKey();
    	System.out.println("## KEY :: "+key);
    	
    	Principal principal = request.getUserPrincipal();
    	
    	System.out.println("## LOGIN SERVICE...... @@ Principal : "+principal.getName());
    	 if (principal == null || principal.getName() == null)
         {
             //Here is will be logout redirection also so consider it as OK. httpStatus -> No error.
             return new ResponseEntity<>(HttpStatus.OK);
         }
    	Optional<User> user = userService.findByUsername(principal.getName());
    	System.out.println("@ User Data : "+user.get().toString());
    	if(user.get().getPassword().equals(user.get().getPassword()))
    	{
    		 key = apiKeyProperties.getApiKey();
        	
    		// getConsumerData();
    		 UserData userDetails = new UserData();
    		 userDetails.setUsername(user.get().getUsername());
    		 userDetails.setName(user.get().getFullname());
    	 	 userDetails.setKeyValue(key);
    	     userDetails.setUserCode(user.get().getUserCode());
    	     try{
    	    	 userDetails.setAccounno(user.get().getAccountNumber());
    	     }
    	     catch(Exception e) {
    	    	 userDetails.setAccounno("");
    	     }
    	     userDetails.setRoleid(""+user.get().getRoleid());
    	 	 System.out.println("# NAME : "+user.get().getFullname());
    		 System.out.println("# Details : "+userDetails.toString());
    		return new ResponseEntity<>(userDetails,HttpStatus.OK);
    		
    	}
    	else {
    		return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    	}
     }
    

    @CrossOrigin(origins = "*")
    @PostMapping("api/v1/user/loginRequest")
    public ResponseEntity<?> login(@RequestParam("username") String username, @RequestParam("uservalue") String uservalue,
    		@RequestParam("userimei") String userimei)
    {
  
    	bCryptPasswordEncoder = new BCryptPasswordEncoder();
    	// @RequestParam("username") String username, @RequestParam("uservalue") String uservalue,
    	String key = apiKeyProperties.getApiKey();
    	
    	System.out.println("Login.........."+key);
     	System.out.println("## Name : "+username);
    	 if (username == null || uservalue == null)
         {
             //Here is will be logout redirection also so consider it as OK. httpStatus -> No error.
             return new ResponseEntity<>(HttpStatus.OK);
         }
    	Optional<User> user = userRepository.getDataByUsername(username.trim());
    //	System.out.println("@ User Data from new : User Value : "+uservalue);
    	
   // 	System.out.println("@ User Data from new : "+user.get().getPassword());
    	if(bCryptPasswordEncoder.matches(uservalue, user.get().getPassword()))
    	{
    		// String json_response = getConsumerData();
    		 //ObjectMapper objectMapper = new ObjectMapper();
    		 key = apiKeyProperties.getApiKey();
        	
    		 UserData userDetails = new UserData();
    		 userDetails.setUsername(user.get().getUsername());
    		 userDetails.setName(user.get().getFullname());
    	 	 userDetails.setKeyValue(key);
    	     userDetails.setUserCode(user.get().getUserCode());
    	     try{
    	    	 userDetails.setAccounno(user.get().getAccountNumber());
    	     }
    	     catch(Exception e) {
    	    	 userDetails.setAccounno("");
    	     }
    	     userDetails.setRoleid(""+user.get().getRoleid());
    	 	 System.out.println("# NAME : "+user.get().getFullname());
    		 System.out.println("# Details : "+userDetails.toString());
    		return new ResponseEntity<>(userDetails,HttpStatus.OK);
    		
    	}
    	else {
    		System.out.println("Password Not Matched");
    		return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    	}
     }
 
    
    @PostMapping("/api/v1/user/logout")
    public ResponseEntity<?> logout(Principal principal,HttpServletRequest request,	HttpServletResponse response)
    {
    	
     	System.out.println("## LOGOUT SERVICE......");
   
    	principal = null;
    	
    	Cookie[] cookies = request.getCookies();
    	try {
    	HttpSession session = request.getSession(false);
	    	if (request.isRequestedSessionIdValid() && session != null) 
	    	{
	    		session.invalidate();
	    	  }
    	}
    	catch(Exception e) {
    		System.out.println("## Session Error: "+e);
    	}
		
		System.out.println("## COOKIES : "+cookies);
		if(cookies != null)
		{
			for (Cookie cookie : cookies) 
			{
				cookie.setMaxAge(0);
				cookie.setValue(null);
				cookie.setPath("/");
				response.addCookie(cookie);
			}
		}
		
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
    	if (auth != null)
    	{
    	  new SecurityContextLogoutHandler().logout(request, response, auth);
    	}
    //	return "redirect:/login";
		
		return new ResponseEntity<>(HttpStatus.OK);
		
    }
    
    public String getConsumerData() {
		String responseData = "";
		BufferedReader reader = null;

    try
    {
    	System.out.println("# Calling Consumer Details");
    	URL url = new URL("https://www.upcl.org/wss/consumerinfo.htm?accNo=40116874972&userkey=UPCL_RK_$13605&userID=4007");
    
        String readLine = null;
        HttpURLConnection conection = (HttpURLConnection) url.openConnection();
        conection.setRequestMethod("GET");
        conection.setDoOutput(true);
		           
        int responseCode = conection.getResponseCode();
        
        System.out.println("REsponse Code : "+responseCode);
       
        if (responseCode == HttpURLConnection.HTTP_OK) 
        {
        	 Map<String,String> dataToSend = new HashMap<String,String>();
   	        // String encodedStr = getEncodedData(dataToSend);
   	     
        	/*   OutputStreamWriter writer = new OutputStreamWriter(conection.getOutputStream());
     	      writer.write(encodedStr);
     	      writer.flush();
     	    */  
        	   StringBuilder sb = new StringBuilder();
               reader = new BufferedReader(new InputStreamReader(conection.getInputStream()));
              
               while((responseData = reader.readLine()) != null) 
               { 
                   sb.append(responseData + "\n");     
               }
               responseData = sb.toString();
               System.out.println("#### Response : "+responseData);

        } else {
            System.out.println("GET NOT WORKED");
        }
    }
    
    catch(Exception e) {
         	System.out.println("## Error While calling..: "+e);
    }
    
    return responseData;
  }
    
	/*private String getEncodedData(Map<String,String> data) {
	       StringBuilder sb = new StringBuilder();
	       for(String key : data.keySet()) {
	           String value = null;
	           try {
	               value = URLEncoder.encode(data.get(key),"UTF-8");
	           } catch (UnsupportedEncodingException e) {
	               e.printStackTrace();
	           }

	           if(sb.length()>0)
	               sb.append("&");

	           sb.append(key + "=" + value);
	       }
	       return sb.toString();
	   }*/
 }
