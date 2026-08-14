package com.uma.comps;

public class DTDC implements Courier {

	public DTDC()
	{
		System.out.println("DTDC::0-param constructor");
	}
	@Override
	public String deliver(int oid) {
		return oid+"order id oder is assinged to DTDC  for Delivery";
	}

}
