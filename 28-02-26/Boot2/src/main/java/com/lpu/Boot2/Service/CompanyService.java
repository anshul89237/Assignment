package com.lpu.Boot2.Service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lpu.Boot2.Entity.Company;
import com.lpu.Boot2.Entity.Employee;
import com.lpu.Boot2.Exception.CompanyNotFoundException;
import com.lpu.Boot2.Repository.CompanyRepository;

@Service
public class CompanyService {
	
	@Autowired
	private CompanyRepository repository;
	
	public Company saveCompany(Company company)
	{
		repository.save(company);
		return company;
	}
	
	public Company saveCompanyAndMapWithEmp(Company company)
	{
		company.getEmployees().forEach((employee) -> employee.setCompany(company));
		return repository.save(company);
	}
	
	public Company findById(int id)
	{
		return repository.findById(id).orElse(null);
	}
	
	public Company findCompanyById(int id)
	{
		return repository.findById(id).orElseThrow(() -> new CompanyNotFoundException("Company not found with id " + id + " not exist"));
	}
	
	public List<Company> findAll()
	{
		return repository.findAll();
	}
	
	public void deleteById(int id)
	{
		repository.deleteById(id);
	}
	
	public Company saveEmployeeToExistingCompany(int companyId, List<Employee> employees)
	{
		Company company = repository.findById(companyId).orElse(null);
		company.getEmployees().addAll(employees);
		return saveCompanyAndMapWithEmp(company);
	}
}
