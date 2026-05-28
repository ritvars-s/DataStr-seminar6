package service;

import java.util.HashMap;

import model.City;
import model.Country;

public class MainService {

	public static void main(String[] args) {
		HashMap<String, City> hashMap = new HashMap<String, City>();
		City c1 = new City("Ventspils", 55.4f, "LV-3601", Country.Latvia);
		City c2 = new City("Kuldīga", 13f, "LV-3401", Country.Latvia);
		City c3 = new City("Liepāja", 68.02f, "LV-3201", Country.Latvia);
		hashMap.put(c1.getTitle(), c1);
		hashMap.put(c2.getTitle(), c2);
		hashMap.put(c3.getTitle(), c3);
		
		
		System.out.println(hashMap.get("Ventspils"));
		
		System.out.println(hashMap.keySet());
		if(!hashMap.containsKey("Liepāja"))
		{
			hashMap.put("Liepāja", new City("Saldus", 12.5f, "LV-3700", Country.Latvia));
		}
		System.out.println(hashMap.get("Liepāja"));
		
		hashMap.put(null, new City("Tukums", 35.4f, "LV-2500", Country.Latvia));
		System.out.println(hashMap.entrySet());
		
	}

}
