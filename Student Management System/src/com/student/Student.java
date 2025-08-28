package com.student;

public class Student {
	protected String Name;
	protected String Dpt_name;
	int roll_no;
	public int age;
	float cgpa;
	
	public Student (String Name, String Dpt_name, int roll_no, int age) {
		this.Name =  Name;
		this.Dpt_name = Dpt_name;
		this.roll_no = roll_no;
		this.age = age;
	}
	
	public Student () {
		this.Name =  null;
		this.Dpt_name = null;
		this.roll_no = 0;
		this.age = 0;
	}
	
	public void Search(int roll_no) {
		System.out.println("This function only have roll no as an argument");
	}
	public void Search(String Name, String Department) {
		System.out.println("This function only have name and department");
	}
	public void Search(int roll_no,String Name){
		System.out.println("This function only prints roll no and name");
	}
	public void Search(String Name, int roll_no) {
		System.out.println("This function only prints name and roll no");
	}
	public void studying(int hours) {
	}
	
	public void read_write () {
		System.out.println("The student" + Name + "can read and write");
	}
	
	public void display_info () {
		System.out.println("Student's name is " + Name + " and his/her age is " + age + " he/she is from the department " + Dpt_name + " and his/her roll no is " + roll_no + " he/she got a cgpa score of " + cgpa);
	}
	
	public void payfee () {
		System.out.println("The Student paid his tuition fee");
	}
}