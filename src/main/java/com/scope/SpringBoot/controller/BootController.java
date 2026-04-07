package com.scope.SpringBoot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.scope.SpringBoot.model.Employee;
import com.scope.SpringBoot.service.BootService;

import org.springframework.ui.Model;
import com.scope.SpringBoot.model.Employee;
@Controller
public class BootController {
	@Autowired
	private BootService service;
	@RequestMapping("/in")
	public String index(Model mod) {
		mod.addAttribute("a","Anil");
		return "home";
	}
	@RequestMapping("/send")
	public String send(Employee emp) {
		emp.setEmpname("Anil");
		emp.setJob("Manager");
		emp.setSalary(20000);
		service.saveEmployee(emp);
		return "home";
	}
	
	@RequestMapping("form")
	public String form(Model model)
	{
		model.addAttribute("command",new Employee());
		return "form";
	}
	
	@RequestMapping("/save")
	public String save(@ModelAttribute Employee emp, Model model)
	{
		model.addAttribute("employee",emp);
		service.saveEmployee(emp);
		model.addAttribute("success","successfully done");
		return "redirect:/list";
	}
	
	@RequestMapping("list")
	public String listdata(Model model)
	{
		model.addAttribute("employees",service.getEmployees());
		return "employeelist";
	}
	
	@RequestMapping("/edit/{id}")
	public String edit(Model model,@PathVariable int id)
	{
		model.addAttribute("empid",id);
		model.addAttribute("command",service.getEmployeeById(id));
		return "editemployee";
	}
	
	 @RequestMapping("update/{id}")
	 public String update(@PathVariable int id, @ModelAttribute Employee emp) 
	 {
	     service.updateEmployee(emp, id);
	     return "redirect:/list";
	 }
}

