package com.academy.application.exception;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

@ControllerAdvice
public class ControllerExceptionHandler {

	@ExceptionHandler(ControllerException.class)
	public String authenticateException(ControllerException se,Model model) {
		model.addAttribute("errorCode", se.getErrorCode());
		model.addAttribute("errorMessage", se.getErrorMessage());
		
		return "error";
	}

}
