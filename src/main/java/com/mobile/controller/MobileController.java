package com.mobile.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mobile.entity.MobileEntity;
import com.mobile.service.MobileService;

import globalexceptionhandler.ColorNotFoundException;
import globalexceptionhandler.NameNotFoundException;

@RestController
@RequestMapping (value="/mob/api")
public class MobileController {
@Autowired
MobileService ms;
@PostMapping(value="/postAll")
public String postvalue(@RequestBody List<MobileEntity> a) {
	return ms.postValue(a);
}


@GetMapping(value="/getAll")	
	public List<MobileEntity> getValue() {
		return ms.getValue();
}	
@GetMapping(value="/getId/{a}")	
public MobileEntity getId(@PathVariable int a) {
	return ms.getId(a);
}

@PutMapping(value="/update/{a}")
public String updateValue(@RequestBody MobileEntity m, @PathVariable Integer a)
{
	return ms.updateValue(m,a);
}


@DeleteMapping(value="/delete/{a}")
public String deleteValue(@PathVariable Integer a)
{
	return ms.deleteValue(a);
}

@PatchMapping(value="/patch/{a}") 
public String Patchwork(@RequestBody MobileEntity m, @PathVariable Integer a)
{
	return ms.Patchwork(m,a);
}



//Service class implementation 
@GetMapping (value="/getMaxInteger")
public Integer getMax() {
	return ms.getMax();
}

@GetMapping(value="/getMaxObj")
public  MobileEntity getAll() {
	return ms.getMaxObj();
}

@GetMapping(value="/getBrandsort")
public List<MobileEntity> sortBrand() {
	return ms.sortBrand();
}

@GetMapping(value="/getcolorcount")
public Long  colorcount() {
	return ms.getcolorcount();
}


@GetMapping(value="/getmaximum")
public Integer getmaximum() {
	return ms.getmaximum();
}

@GetMapping(value="/getmaxobject")
public MobileEntity getmaxobject() {
	return ms.getmaxobject();
}

@GetMapping(value="/getstartswith")
public MobileEntity getstartswith() {
	return ms.getstartswith();
}

@GetMapping(value="/pricebetween")
public List<MobileEntity> pricebetween() {
return ms.pricebetween();

}

@GetMapping (value ="/getName/{a}")
public List<MobileEntity> getBrandName(@PathVariable String a) {
	return ms.getBrandName(a);
}

@GetMapping (value ="/getBrandlist")
public List<String> getBrandlist() {
	return ms.getBrandlist();
}

@GetMapping (value="/getBrnadPricebetween")
public List<String> getBrandPricebetween() {
	return getBrandPricebetween();
}

@GetMapping(value="/getbrandname/{a}")
public List<MobileEntity> getbrandname (@PathVariable String a)throws NameNotFoundException {
return ms.getbrandname(a);
}

@GetMapping(value="/getbrandcolor/{a}")
public List<MobileEntity> getbrandcolor (@PathVariable String a)throws ColorNotFoundException {
return ms.getbrandcolor(a);
}
}


















