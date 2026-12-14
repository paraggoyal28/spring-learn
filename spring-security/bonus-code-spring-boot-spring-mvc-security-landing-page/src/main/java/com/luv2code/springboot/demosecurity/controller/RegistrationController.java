package com.luv2code.springboot.demosecurity.controller;

import com.luv2code.springboot.demosecurity.entity.User;
import com.luv2code.springboot.demosecurity.service.UserService;
import com.luv2code.springboot.demosecurity.user.WebUser;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.logging.Logger;

@Controller
@RequestMapping("/register")
public class RegistrationController {
	private Logger logger = Logger.getLogger(getClass().getName());

	private UserService userService;

	@Autowired
	public RegistrationController(UserService userService) {
		this.userService = userService;
	}

	@InitBinder
	public void initBinder(WebDataBinder webDataBinder) {
		StringTrimmerEditor stringTrimmerEditor = new StringTrimmerEditor(true);
		webDataBinder.registerCustomEditor(String.class, stringTrimmerEditor);
	}

	@GetMapping("/showRegistrationForm")
	public String showMyLoginPage(Model theModel) {
		logger.info("Inside registration form ");
		theModel.addAttribute("webUser", new WebUser());
		return "register/registration-form";
	}

	@PostMapping("/processRegistrationForm")
	public String registrationForm(
			@Valid @ModelAttribute("webUser") WebUser theWebUser,
			BindingResult bindingResult,
			HttpSession session,
			Model theModel
	) {
		String userName = theWebUser.getUserName();
		logger.info("Processing registration from for: " + userName);

		// form validation
		if (bindingResult.hasErrors()) {
			return "register/registration-form";
		}

		// check the database if user already exists
		User existing = userService.findByUserName(userName);
		if (existing != null){
			theModel.addAttribute("webUser", new WebUser());
			theModel.addAttribute("registrationError", "User name already exists.");

			logger.warning("User name already exists.");
			return "register/registration-form";
		}

		System.out.println("the user: " + theWebUser);
		// create user account and store in the database
		userService.save(theWebUser);

		logger.info("Successfully created user: " + userName);

		// place user in the web http session for later user
		session.setAttribute("user", theWebUser);

		return "register/registration-confirmation";
	}
}
