package com.nt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.nt.module.MovieInformation;
import com.nt.service.uplodemovieINF;
@Controller("controller")
public class controller {
	@Autowired
	private uplodemovieINF service;
	public String processMovieINF(MovieInformation mf)throws Exception{
		//here using service 
		String resultMsg=service.registerMovieINF(mf);
		return resultMsg;
		
	}

}
