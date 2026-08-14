package com.uma.clinet;

import com.uma.comps.Flipkart;
import com.uma.factory.FlipkartFactory;

public class StrategyDP_FactoryDPTest {

	public static void main(String[] args) 
	{
	// use Factory pattern class to get Flipkart class obj having our choice dependent class obj
		Flipkart fpkt = FlipkartFactory.getInstance("dtdc");
	// Invoke the b.method
		String resultMsg = fpkt.shopping(new String[] {"candles","flowers","cake","wine"}, new double[] {1000.0,2000.0,1000.0,3000.0});
		
		System.out.println(resultMsg);
	}

}
