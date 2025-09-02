package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalculatorController {

	@GetMapping("/calculator")
	public String calculatorForm() {
		return "calculator";
	}

	@PostMapping("/calculator")
	public String calculate(@RequestParam("a") double a,
	                        @RequestParam("b") double b,
	                        @RequestParam("op") String operation,
	                        Model model) {
		double result;
		switch (operation) {
			case "+":
				result = a + b;
				break;
			case "-":
				result = a - b;
				break;
			case "*":
				result = a * b;
				break;
			case "/":
				result = b != 0 ? a / b : Double.NaN;
				break;
			default:
				result = Double.NaN;
		}
		model.addAttribute("result", result);
		return "redirect:/calculator/result?value=" + result;
	}

	@GetMapping("/calculator/result")
	public String calculatorResult(@RequestParam("value") String value, Model model) {
		model.addAttribute("value", value);
		return "calculator-result";
	}
} 