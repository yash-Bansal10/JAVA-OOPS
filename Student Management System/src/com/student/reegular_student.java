
package com.student;

public class reegular_student extends Student {
	int att;
	String class_room;
	
	public reegular_student(String Name, String Dpt_name, int roll_no, int age, int att, String class_room) {
		super(Name,Dpt_name,roll_no,age);
		this.att = att;
		this.class_room = class_room;		
	}
	public reegular_student() {
		
	}
}