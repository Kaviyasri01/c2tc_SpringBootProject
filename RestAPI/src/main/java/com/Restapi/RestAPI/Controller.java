package com.Restapi.RestAPI;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class Controller {
	
	@RequestMapping("/hello")
	
	
	public String Welcome()
	{
		
		return "Wecome to the restful API i Spring....";
	}
	

}
