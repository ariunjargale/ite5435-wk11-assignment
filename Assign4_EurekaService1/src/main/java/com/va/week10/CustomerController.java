package com.va.week10;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/customers")
public class CustomerController {

	private final CustomerService customerService;

	public CustomerController(CustomerService customerService) {
		this.customerService = customerService;
	}

	@GetMapping
	public String showForm(Model model) {
		if (!model.containsAttribute("customer")) {
			model.addAttribute("customer", new Customer());
		}
		model.addAttribute("customers", customerService.findAll());
		model.addAttribute("webUsers", customerService.findAllWebUsers());
		return "customer-form";
	}

	@PostMapping
	public String saveCustomer(@ModelAttribute Customer customer, @RequestParam String webUserLoginId,
			RedirectAttributes redirectAttributes) {
		customerService.save(customer, webUserLoginId);
		redirectAttributes.addFlashAttribute("successMessage",
				"Customer saved successfully for id: " + customer.getId());
		return "redirect:/customers";
	}
}
