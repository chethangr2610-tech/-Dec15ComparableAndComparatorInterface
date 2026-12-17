package com.SortBasedOnNthCharacterOfName;


import java.util.ArrayList;
import java.util.Collections;

class Student extends Object implements Comparable<Student>{ //Since we are comparing student object
	private int id; //variables, fields, arguments
	private String name;
	private float height;
	
	//Zero parameterized
	public Student(){
	
	}
	
	//Parameterized Constructor
	public Student(int id, String name, float height){
		this.id = id;
		this.name = name;
		this.height = height;
	}
	
	//Setters
	public void setId(int id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setHeight(float height) {
		this.height = height;
	}
	
	//Getters
	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public float getHeight() {
		return height;
	}
	
	//The method which inherited from Object class
	@Override
	public String toString() {
		return id + " " + name + " " + height;
	}

	@Override
	public int compareTo(Student o2) {
		Character value1= this.name.charAt(0); //current Object ID
		Character value2 = o2.name.charAt(0); //another object passed by sort( ) algorithm internally
		
		if(value1.compareTo(value2) > 0) {
			return 1; //return Positive value to sort( ), and swapping happens
		}
		else if(value1.compareTo(value2) < 0 ) {
			return -1;  //negative value no swapping
		}
		else {
			return 0; //If both are same, then return 0 to sort method and no swapping
		}
	}
}

public class Main {

	public static void main(String[] args) {
		Student s1 = new Student(2, "Mukesh", 5.11f);
		Student s2 = new Student(1, "Sukesh", 5.9f);
		Student s3 = new Student(3, "Kalesh", 6.1f);
		
		ArrayList<Student> al = new ArrayList<>();
		al.add(s1);
		al.add(s2);
		al.add(s3);
		System.out.println("Before sort() and compareTo(): "+al.toString());
		
		//Now I want to sort the ArrayList al
		Collections.sort(al); //This will go each object of Student, and calls it's compareTo() method
		System.out.println("After sorting based on 1st character of name: "+al);

	}

}

