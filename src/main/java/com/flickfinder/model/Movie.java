package com.flickfinder.model;

/**
 * Represents a movie with its unique identifier, title, and release year.
 */
public class Movie {

	private int id;
	private String title;
	private int year;
	private float rating;
	private int votes;

	/**
	 * Constructs a Movie object with the specified id, title, and year.
	 *
	 * @param id    the unique identifier of the movie
	 * @param title the title of the movie
	 * @param year  the release year of the movie
	 */
	public Movie(int id, String title, int year) {
		this.id = id;
		this.title = title;
		this.year = year;
	}

	public Movie(int id, String title, int year, float rating, int votes) {
		this.id = id;
		this.title = title;
		this.year = year;
		this.rating = rating;
		this.votes = votes;
	}

	/**
	 * Returns the unique identifier of the movie.
	 *
	 * @return the id of the movie
	 */
	public int getId() {
		return id;
	}

	/**
	 * Sets the unique identifier of the movie.
	 *
	 * @param id the id to set
	 */
	public void setId(int id) {
		this.id = id;
	}

	/**
	 * Returns the title of the movie.
	 *
	 * @return the title of the movie
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * Sets the title of the movie.
	 *
	 * @param title the title to set
	 */
	public void setTitle(String title) {
		this.title = title;
	}

	/**
	 * Returns the release year of the movie.
	 *
	 * @return the release year of the movie
	 */
	public int getYear() {
		return year;
	}

	/**
	 * Sets the release year of the movie.
	 *
	 * @param year the release year to set
	 */
	public void setYear(int year) {
		this.year = year;
	}

	public float getRating() {
		return rating;
	}

	public void setRating(float rating) {
		this.rating = rating;
	}

	public int getVotes() {
		return votes;
	}

	public void setVotes(int votes) {
		this.votes = votes;
	}

	/**
	 * Returns a string representation of the Movie object.
	 * This is primarily used for debugging purposes.
	 *
	 * @return a string representation of the Movie object
	 */
	@Override
	public String toString() {
		return "Movie [id=" + id + ", title=" + title + ", year=" + year + "]";
	}

}