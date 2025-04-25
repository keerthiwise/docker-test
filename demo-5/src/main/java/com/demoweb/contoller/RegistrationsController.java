package com.demoweb.contoller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.demoweb.dto.RegistrationsDto;
import com.demoweb.entity.Registrations;
import com.demoweb.service.RegistrationsService;

@Controller
public class RegistrationsController {
	
	@Autowired
	private RegistrationsService registrationsService;
	
	
	//Handler method
	
	//http://localhost:8080/views
	
	@RequestMapping("/views")
	public String viewRegistrationsPage() {
		return "registrations";
	}
	
	@RequestMapping("/saveRegistrations")
	public String saveRegistrations(
			RegistrationsDto registrationsDto,
			
				Model model) {
		Registrations registrations = new Registrations();
		registrations.setName(registrationsDto.getName());
		registrations.setEmailId(registrationsDto.getEmailId());
		registrations.setMobile(registrationsDto.getMobile());
//		registrations.setName(name);
//		registrations.setEmailId(emailId);
//		registrations.setMobile(mobile);
		
		registrationsService.saveRegistrations(registrations);
		model.addAttribute("msg", "record is saved");
		
		//2nd way
		//@RequestParam String name,
//		@RequestParam String emailId,
//		@RequestParam String mobile,
//				1st way(@ModelAttribute Registrations registrations, Model model) 
//		
//		System.out.println(registrations.getId());
//		System.out.println(registrations.getName());
//		System.out.println(registrations.getEmailId());

		return "registrations";

	}
	@RequestMapping("/deleteReg")
	public String deleteRegistrations(
			@RequestParam long id, Model model) {
		registrationsService.deleteRegistration(id);
		List<Registrations>	registration=registrationsService.getRegistration();
		model.addAttribute("registration", registration);
		return "list_registration";

	}
	@RequestMapping("/allRegistrations")
	public String getRegistration(Model model) {
	List<Registrations>	registration=registrationsService.getRegistration();
	model.addAttribute("registration", registration);
	return "list_registration";
	}
	

}
