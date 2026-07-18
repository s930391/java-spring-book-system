package com.example.demo.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import data.Course;
import data.Taken;

@Repository
public class JdbcTakenRepository implements TakenRepository {

	private JdbcTemplate jdbcTemplate;

	public JdbcTakenRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	@Override
	public Iterable<Taken> findALL() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Iterable<Taken> findById(String studentId) {
	    // 查詢該學生已選的所有課程
		return jdbcTemplate.query("select sid, cid from Taken where sid = ?", this::mapRowToTaken,studentId);
	}


	@Override
	public void save(List<Taken> takenList) {
		// TODO Auto-generated method stub
		for (Taken t : takenList) {

			jdbcTemplate.update("insert into Taken(sid, cid) values (?, ?)", t.getSid(), t.getCid());

		}

	}
	
	private Taken mapRowToTaken(ResultSet rs, int rowNum) throws SQLException {
	    Taken taken = new Taken();
	    taken.setSid(rs.getString("sid"));
	    taken.setCid(rs.getString("cid"));
	    
	    return taken;
	}



}
