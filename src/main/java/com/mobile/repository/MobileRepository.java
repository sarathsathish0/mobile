package com.mobile.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mobile.entity.MobileEntity;


public interface MobileRepository extends JpaRepository<MobileEntity,Integer> {
	@Query (value="SELECT max(price) FROM mobiletable",nativeQuery=true)
	public Integer getmaximum();



	@Query(value="SELECT*FROM mobiletable WHERE price=(SELECT max(price) FROM mobiletable)",nativeQuery=true)
	public MobileEntity getmaxobject();


	@Query(value="SELECT*FROM mobiletable WHERE brand LIKE 'o%'",nativeQuery=true)
			public MobileEntity getstartswith(); 

	@Query(value="SELECT*FROM mobiletable WHERE price BETWEEN  3000 and 3700",nativeQuery=true)
public List<MobileEntity> pricebetween(); 
	
	@Query(value="SELECT e FROM MobileEntity e WHERE e.brand=?1")
	public List<MobileEntity> getBrandName(String a);
	
	
	@Query(value="SELECT e.brand from MobileEntity e")
	public List<String> getBrandlist();
	
	
	@Query(value="SELECT e FROM MobileEntity e WHERE e.price BETWEEN ?1 and ?2")
	public List<String>getBrandPricebetween();
	
	@Query(value="SELECT*FROM Mobiletable WHERE brand=?1",nativeQuery=true)
	public List<MobileEntity> getbrandname(String a);
			
	@Query(value="SELECT*FROM Mobiletable WHERE color=?1",nativeQuery=true)
	public List<MobileEntity> getbrandcolor(String a);
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
	
	
	
	
	
