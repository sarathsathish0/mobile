package com.mobile.service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;


import com.mobile.dao.MobileDao;
import com.mobile.entity.MobileEntity;

import globalexceptionhandler.ColorNotFoundException;
import globalexceptionhandler.NameNotFoundException;

@Service
public class MobileService {
@Autowired
MobileDao md;
public String postValue( List<MobileEntity> a)
{
return md.postValue(a);
}
	
public List<MobileEntity> getValue() {
	return md.getValue();
}

public MobileEntity getId(@PathVariable int a) {
 return md.getId(a);	
}

public String updateValue( MobileEntity m, Integer a) {
	return md.updateValue(m,a);
}

public String deleteValue(Integer a) {
	return md.deleteValue(a);
}

public String Patchwork(MobileEntity m, Integer a) {
	return md.Patchwork(m,a);
}


//Service class implementation

public Integer getMax() {
	List<MobileEntity> x =md.getValue();
	return x.stream().map(y->y.getPrice()).max(Comparable::compareTo).get();
}

public MobileEntity getMaxObj() {
	List<MobileEntity> x=md.getValue();
	return x.stream().max(Comparator.comparing(MobileEntity::getPrice)).get();
}

public List<MobileEntity> sortBrand() {
	List<MobileEntity> x=md.getValue();
	return  x.stream().sorted(Comparator.comparing(MobileEntity::getBrand)).collect(Collectors.toList());
}

public Long getcolorcount() {
	List<MobileEntity>x=md.getValue();
	return x.stream().map(y->y.getColor()).count();
}


public Integer getmaximum() {
	return md.getmaximum();
}

public MobileEntity getmaxobject() {
	return md.getmaxobject();
}

public MobileEntity getstartswith() {
	return md.getstartswith();
}


public List<MobileEntity> pricebetween() { 

return md.pricebetween();
}

public List<MobileEntity> getBrandName (String a) {
return md.getBrandName(a);
}

public List<String> getBrandlist() {
	return md.getBrandlist();
}

public List<String> getBrandPricebetween() {
	return getBrandPricebetween();
}

public List<MobileEntity> getbrandname(String a) throws NameNotFoundException {
	List<MobileEntity> result=md.getbrandname(a);
	if(result.isEmpty()) {
		throw new NameNotFoundException("Not Found");
	}
	else {
		return md.getBrandName(a);
	}
}

public List<MobileEntity> getbrandcolor(String a) throws ColorNotFoundException {
	List<MobileEntity> result=md.getbrandcolor(a);
	if(result.isEmpty()) {
		throw new ColorNotFoundException("Not Found");
	}
	else {
		return md.getbrandcolor(a);

	}
}
}












