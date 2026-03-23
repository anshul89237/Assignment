package com.lpu.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.lpu.Entity.Employee;
import com.lpu.Service.EmployeeService;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Query;

@org.springframework.stereotype.Controller
public class Controller {
	
//	@Autowired
//	private EmployeeService service;
	
//	@RequestMapping("/form")
//	public String getForm()
//	{
//		return "form";
//	}
//	
//	@RequestMapping("/register")
//	public ModelAndView registerEmployee(@ModelAttribute Employee employee)
//	{
//		Employee emp = service.registerEmployee(employee);
//		
//		ModelAndView mv = new ModelAndView();
//		
//		mv.addObject("id", emp.getId());
//		mv.addObject("name", emp.getName());
//		mv.addObject("phone", emp.getPhone());
//		mv.addObject("email", emp.getEmail());
//		mv.setViewName("display");
//		
//		return mv;
//	}
//	
//	@RequestMapping("/updatePage")
//	public ModelAndView updatePage(@RequestParam("id") int id)
//	{
//		Employee emp = service.fetchByID(id);
//		
//		ModelAndView mv = new ModelAndView();
//		mv.addObject("id", emp.getId());
//		mv.addObject("name", emp.getName());
//		mv.addObject("phone", emp.getPhone());
//		mv.addObject("email", emp.getEmail());
//		mv.setViewName("update");
//		
//		return mv;
//	}
//	
//	@RequestMapping("/update")
//	public ModelAndView updateEmployee(@ModelAttribute Employee emp)
//	{
//		service.updateEmployee(emp);
//		
//		ModelAndView mv = new ModelAndView();
//		mv.addObject("id", emp.getId());
//		mv.addObject("name", emp.getName());
//		mv.addObject("phone", emp.getPhone());
//		mv.addObject("email", emp.getEmail());
//		mv.setViewName("redirect:/display");  
//		
//		return mv;
//	}
//	
//	@RequestMapping("/delete")
//	public String deleteEmployee(@RequestParam("id") int id)
//	{
//		service.deleteEmployee(id);
//	    return "form"; 
//	}
	
	@Autowired
	private EntityManagerFactory emf;

	@RequestMapping("register")
	public String register(Model model)
	{
		model.addAttribute("employee", new Employee());
		return "form";
	}
		
	@RequestMapping("/save")
	public String saveEmployee(@ModelAttribute Employee employee)
	{
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		em.persist(employee);
		em.getTransaction().commit();
		return "redirect:/findAll";
	}
	
	@RequestMapping("/findAll")
	public String findAllEmployee(Model model)
	{
		EntityManager em = emf.createEntityManager();
		Query query = em.createQuery("select e from Employee e");
		List<Employee> employee = query.getResultList();
		
		model.addAttribute("list", employee);
		
		return "displayAll";
	}
	
	@RequestMapping("/delete")
	public String deleteEmployee(@RequestParam("id") int id)
	{
		EntityManager em = emf.createEntityManager();
		
		em.getTransaction().begin();
		Employee emp = em.find(Employee.class, id);
		
		if(emp != null)
			em.remove(emp);
		
		em.getTransaction().commit();
		em.close();
		return "redirect:/findAll";
	}
	
	@RequestMapping("/edit")
	public String updateEmployee(@RequestParam("id") int id, Model model)
	{
		EntityManager em = emf.createEntityManager();
		
		Employee emp = em.find(Employee.class, id);
		model.addAttribute("employee", emp);
		
		em.close();
		
		return "update";
	}
	
	@RequestMapping("/mergeMethod")
	public String mergeMethod(@ModelAttribute Employee employee)
	{
		EntityManager em = emf.createEntityManager();
		
		em.getTransaction().begin();
		em.merge(employee);
		em.getTransaction().commit();
		
		return "redirect:/findAll	";
	}
}
