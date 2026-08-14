package com.uma.factory;

import com.uma.comps.BlueDart;
import com.uma.comps.Courier;
import com.uma.comps.DTDC;
import com.uma.comps.Flipkart;

//Factory Pattern
public class FlipkartFactory 
{
	//static factory method
	public static Flipkart getInstance(String courierType)
	{
		//Create Dependent class obj
		Courier courier = null;
		if(courierType.equalsIgnoreCase("dtdc"))
			courier = new DTDC();
		else if(courierType.equalsIgnoreCase("blueDart"))
		{
			courier = new BlueDart();
		}
		else
			throw new IllegalArgumentException("Invalid courier type");
		
		//create target class obj
		Flipkart fpkt = new Flipkart();
		//assign dependent class obj to target class obj
		fpkt.setCourier(courier);
		return fpkt;
	}
}
