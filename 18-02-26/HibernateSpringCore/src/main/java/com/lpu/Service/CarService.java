package com.lpu.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.lpu.DAO.CarDAO;
import com.lpu.Entity.Car;

@Component
public class CarService {
	
	@Autowired
	private CarDAO service;
	
	public Car registerCar(int id, String brand)
	{
		Car c = new Car(id, brand);
		
		return service.saveCar(c);
	}
	
	public Car findById(int id)
	{
		return service.findById(id);
	}
	
	public void updateCarBrand(int id, String name)
	{
		service.updateCarBrand(id, name);
	}
	
	public void deleteCar(int id)
	{
		service.deleteCar(id);
	}
}
