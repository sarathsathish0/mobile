package com.mobile.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

import com.mobile.entity.MobileEntity;
import com.mobile.repository.MobileRepository;

@Repository
public class MobileDao {
	@Autowired
	MobileRepository mr;
	public String postValue (List<MobileEntity> a)
	{
	mr.saveAll(a);	
		return"Svaed Sucessfully";
	}
	public List<MobileEntity> getValue() {
		return mr.findAll();
	}
	
	public MobileEntity getId(@PathVariable int a) {
		return mr.findById(a).orElse(null);
	}

	public String updateValue(MobileEntity m, Integer a)
	{
		MobileEntity x=mr.findById(a).get();
		x.setBrand(m.getBrand());
		x.setPrice(m.getPrice());
		x.setColor(m.getColor());
		x.setSize(m.getSize());
		mr.save(x);
		return "Update Sucessfully";
	}

	public String deleteValue( Integer a) 
	{
		mr.deleteById(a);
	return "Deteled Sucessfully";
	
	}	

	public String Patchwork(MobileEntity m, Integer a)
	{
		MobileEntity x=mr.findById(a).get();
		x.setBrand(m.getBrand());
		mr.save(x);
		return "Updated Sucessfully";
	}

	public Integer getmaximum() {
		return mr.getmaximum();
	}

	public MobileEntity getmaxobject() {
		return mr.getmaxobject();
	}

	public MobileEntity getstartswith() {
		return mr.getstartswith();
}
	public List<MobileEntity> pricebetween() {
		return mr.pricebetween() ;
			
		}
	public List<MobileEntity> getBrandName(String a) {
		
		return mr.getBrandName(a);
	}
				
	public List<String> getBrandlist() {
		return mr. getBrandlist();

}

	public List<String> getBrandPricebetween() {
		return getBrandPricebetween();
	}

	public List<MobileEntity> getbrandname(String a) {
		return mr.getBrandName(a);
	}
	
	public List<MobileEntity> getbrandcolor(String a) {
		return mr.getbrandcolor(a);
	}
}
	
	
	
	
	