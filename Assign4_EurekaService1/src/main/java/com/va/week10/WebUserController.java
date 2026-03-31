package com.va.week10;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/webusers")
public class WebUserController {

	private final WebUserService webUserService;

	public WebUserController(WebUserService webUserService) {
		this.webUserService = webUserService;
	}

	@GetMapping
	public String showForm(Model model) {
		if (!model.containsAttribute("webUser")) {
			model.addAttribute("webUser", new WebUser());
		}
		model.addAttribute("states", UserState.values());
		model.addAttribute("webUsers", webUserService.findAll());
		return "webuser-form";
	}

	@PostMapping
	public String saveWebUser(@ModelAttribute WebUser webUser, RedirectAttributes redirectAttributes) {
		webUserService.save(webUser);
		redirectAttributes.addFlashAttribute("successMessage",
				"Web user saved successfully for login id: " + webUser.getLoginId());
		return "redirect:/webusers";
	}
}
