package com.fdmgroup;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
@DiscriminatorValue("TVSHOW")
public class TVShow extends Media {
	

	private int seasons;
	
	
	
	public int getSeasons() {
		return seasons;
	}
	public void setSeasons(int seasons) {
		this.seasons = seasons;
	}
	
	
	public TVShow(int seasons) {
		super();
		
		this.seasons = seasons;
	}
	
	
	public TVShow() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	@Override
	public String toString() {
		return "TVShow [seasons=" + seasons + "]";
	}
	
	
	
	
	

}
