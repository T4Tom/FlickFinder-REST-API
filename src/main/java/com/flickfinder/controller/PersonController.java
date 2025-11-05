package com.flickfinder.controller;

import java.sql.SQLException;
import java.util.List;

import com.flickfinder.dao.PersonDAO;
import com.flickfinder.model.Person;

import io.javalin.http.Context;

public class PersonController {

	// to complete the must-have requirements you need to add the following methods:
	// getAllPeople
	// getPersonById
	// you will add further methods for the more advanced tasks; however, ensure your have completed 
	// the must have requirements before you start these.  

	private final PersonDAO personDAO;

	public PersonController(PersonDAO personDAO) {
		this.personDAO = personDAO;
	}

	public void getAllPeople(Context ctx) {
		try {
			List<Person> people = personDAO.getAllPeople();
			String limit = ctx.queryParam("limit");
			if (limit != null) {
				people = personDAO.getAllPeople(limit);	
			}

			ctx.json(people);
		} catch (SQLException e) {
			ctx.status(500);
			ctx.result("Database error");
			e.printStackTrace();
		}
	}

	public void getMoviesStarringPerson(Context ctx) {
		int person_id = Integer.parseInt(ctx.pathParam("id"));
		try {
			Person person = personDAO.getPersonById(person_id);
			if (person == null) {
				ctx.status(404);
				ctx.result("Person not found");
				return;
			}
			ctx.json(personDAO.getMoviesStarringPerson(person_id));
		} catch (SQLException e) {
			ctx.status(500);
			ctx.result("Database error");
			e.printStackTrace();
		}
	}

	public void getPersonById(Context ctx) {

		int id = Integer.parseInt(ctx.pathParam("id"));
		try {
			Person person = personDAO.getPersonById(id);
			if (person == null) {
				ctx.status(404);
				ctx.result("Person not found");
				return;
			}
			ctx.json(personDAO.getPersonById(id));
		} catch (SQLException e) {
			ctx.status(500);
			ctx.result("Databse error");
			e.printStackTrace();
		}
	}
}