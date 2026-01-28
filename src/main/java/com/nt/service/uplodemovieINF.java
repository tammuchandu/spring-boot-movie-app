package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.DAO.InsertMovieInformation;
import com.nt.module.MovieInformation;
@Service
public class uplodemovieINF implements servicINF {
@Autowired
private InsertMovieInformation DAO;
	@Override
	public String registerMovieINF(MovieInformation mf) throws Exception {
	    int result = DAO.inserttBossMovieInformation(mf);
/*return result == 0 
	       ? "movie information was not inserted" 
	    	       : "movie information was inserted";*/
	    if (result != 0) {
	        return "movie information was inserted";
	    } else {
	        return "movie information was not inserted";
	    }
	}


}
