package com.nt.DAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.nt.module.MovieInformation;
@Repository
public class InsertMovieInformation implements DAOInterfac {
	private static final String INSERT_BOSS_MOVIES_INF="insert into boss_movies(year,Movie_Name,TOTAL_COLLECTIONS)values(?,?,?)";
	@Autowired
    private DataSource ds;
	@Override
	public int inserttBossMovieInformation(MovieInformation mf) throws Exception {
		int result=0;
		try(//get pool connection
				Connection con=ds.getConnection();
				PreparedStatement ps=con.prepareStatement(INSERT_BOSS_MOVIES_INF);)
		{
			//set values to query
			ps.setInt(1, mf.getYear());
			ps.setString(2, mf.getMovie_Name());
			ps.setInt(3, mf.getCOLLECTIONS());
			
			//execute the sql query
			result=ps.executeUpdate();
			
		}
		catch(SQLException se) {
			se.printStackTrace();
			throw se;
		}
		catch(Exception e) {
			e.printStackTrace();
			throw e;
		}
		return result;
	}

}
