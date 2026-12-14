package com.luv2code.springboot.demosecurity.security;

import com.luv2code.springboot.demosecurity.entity.User;
import com.luv2code.springboot.demosecurity.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {
	public UserService userService;

	public CustomAuthenticationSuccessHandler(UserService theUserService) {
		userService = theUserService;
	}

	@Override
	public void onAuthenticationSuccess(HttpServletRequest request,
										HttpServletResponse response,
										Authentication authentication) throws IOException {
		System.out.println("In customAuthenticationHandler");

		String userName = authentication.getName();

		System.out.println("userName: " + userName);

		User theUser = userService.findByUserName(userName);

		// New place in the session
		HttpSession session = request.getSession();
		session.setAttribute("user", theUser);

		// Forward to Home page
		response.sendRedirect(request.getContextPath() + "/");
	}
}
