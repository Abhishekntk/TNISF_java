package org.tnsif.cg.c2tc.seniordeveloper;
import org.tnsif.cg.c2tc.juniordeveloper.*;
//import org.tnsif.cg.c2tc.juniordeveloper.KiaAirBags;
//import org.tnsif.cg.c2tc.juniordeveloper.Kia_SpeedLimit;
public class KiaInternal {

	public static void main(String[] args) {
		KiaAirBags air=new KiaAirBags();
		//org.tnsif.cg.c2tc.juniordeveloper.KiaAirBags air=new org.tnsif.cg.c2tc.juniordeveloper.KiaAirBags();
		air.disp_airBAg();
		
		Kia_SpeedLimit speed=new Kia_SpeedLimit();
		//org.tnsif.cg.c2tc.juniordeveloper.Kia_SpeedLimit speed=new org.tnsif.cg.c2tc.juniordeveloper.Kia_SpeedLimit();
		speed.disp_speedLimit();
	}

}
