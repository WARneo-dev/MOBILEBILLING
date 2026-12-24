package com.ss.mobile.billing.security;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.ss.mobile.billing.model.MeterReaderUser;
import com.ss.mobile.billing.service.MeterReaderUserService;
import com.ss.mobile.billing.service.UserDetailServiceImpl;

@Component
public class JwtFilter extends OncePerRequestFilter {

	@Autowired
	JwtService JwtService;
	
    @Autowired
    private UserDetailServiceImpl userDetailService;
    
    @Autowired
    private MeterReaderUserService meterReaderUserService;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		String authorizationHeader = request.getHeader("Authorization");
		String token = null;
		String username = null;
		try {
			if(authorizationHeader!=null && authorizationHeader.startsWith("Bearer ")) {
				token = authorizationHeader.substring(7);
				username = JwtService.getUsernameFromToken(token);
			}
			if(username !=null && SecurityContextHolder.getContext().getAuthentication()==null) {
				UserDetails userDetails = userDetailService.loadUserByUsername(username);
				MeterReaderUser userDate = meterReaderUserService.getDataByUsername(username);

				
				if(JwtService.validateToken(token, userDate)) {
					UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = 
							new UsernamePasswordAuthenticationToken(userDetails, null,userDetails.getAuthorities());
					usernamePasswordAuthenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
					SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
				}else {
					setResponse(response,401,"Invalid Token");
				}
			}
		}catch (Exception e) {
			logger.error(e);
			setResponse(response,401,"Session Expired. You can't perform online activities now, please login again to perform online activities.");
		}

        response.setHeader("Permissions-Policy",
                "camera=(), microphone=(), geolocation=()");

        response.setHeader("Referrer-Policy",
                "strict-origin-when-cross-origin");

        response.setHeader("X-Permitted-Cross-Domain-Policies",
                "none");

        response.setHeader("Cross-Origin-Embedder-Policy",
                "require-corp");

        response.setHeader("Cross-Origin-Opener-Policy",
                "same-origin");

        response.setHeader("Cross-Origin-Resource-Policy",
                "same-origin");

		filterChain.doFilter(request, response);
	}

	private void setResponse(HttpServletResponse response,int statusCode, String msg) throws IOException {
		
		response.setStatus(statusCode);
		response.setContentType("application/json"); // set the response content type
		
		String json = "{\"status\": \"ERROR\", \"statusMsg\" : \""+msg+"\"}";

		PrintWriter out = response.getWriter(); // get the PrintWriter object

		out.println(json); // write the JSON string to the client

		out.close(); // c
		
	}
	
}
