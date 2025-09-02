package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.LinkedHashMap;
import java.util.Map;

@Controller
public class CurrencyController {

	private static final Map<String, Double> RATES = new LinkedHashMap<>();
	static {
		RATES.put("USD", 1.0);
		RATES.put("EUR", 0.9);
		RATES.put("RUB", 90.0);
		RATES.put("KZT", 480.0);
	}

	@GetMapping("/converter")
	public String showForm(Model model) {
		model.addAttribute("currencies", RATES.keySet());
		return "converter";
	}

	@PostMapping("/converter")
	public String convert(@RequestParam("amount") double amount,
	                     @RequestParam("from") String from,
	                     @RequestParam("to") String to,
	                     Model model) {
		Double fromRate = RATES.get(from);
		Double toRate = RATES.get(to);
		if (fromRate == null || toRate == null) {
			model.addAttribute("error", "Unknown currency");
			model.addAttribute("currencies", RATES.keySet());
			return "converter";
		}
		double usdAmount = amount / fromRate;
		double converted = usdAmount * toRate;
		model.addAttribute("result", converted);
		model.addAttribute("from", from);
		model.addAttribute("to", to);
		model.addAttribute("amount", amount);
		model.addAttribute("currencies", RATES.keySet());
		return "converter";
	}
} 