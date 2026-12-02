package com.fdm.json;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class SerializeDeserializeTrainee {

	public static void main(String[] args) {
		
			serializeTrainee();
			deserializeTrainee();
			
		}
		
		static void serializeTrainee() {
			
			ObjectMapper mapper = new ObjectMapper();
			
			File destination = new File("toFile.json");
			//Trainee trainee = new Trainee(1, "John");
			Trainee2 trainee = new Trainee2(2, "Smith");
			
			// serialize trainee. Needs a lot of exceptions handles
			
			try {
				mapper.writeValue(destination, trainee);
			} catch (JsonGenerationException e) {
		
				e.printStackTrace();
			} catch (JsonMappingException e) {
				e.printStackTrace();
			} catch (IOException e) {
				e.printStackTrace();
			}
			
		}
		
		/**
		 *   
		 */
		static void deserializeTrainee() {
			
			ObjectMapper mapper = new ObjectMapper();
			
			File destination = new File("toFile.json");
			
			try {
				
				Trainee trainee = mapper.readValue(destination, Trainee.class);
				
				
				System.out.println("Id = " + trainee.getId() + "\nName =" + trainee.getName());
			} catch (JsonParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (JsonMappingException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			
			
		}
		

}
