package com.student;
import com.student.*;

public class test_student {
	public static void main (String args[]) {
		Student s1 = new Student("Vivek", "AI", 78, 29);
		System.out.println("The name of the student is " + s1.Name);
		Student rs = new reegular_student("Vivek", "AI", 78, 29, 90, "H - 703"); 
		rs.display_info(); // parent class fn
		
		Student S1 = new Student();
		Student S2 = new Student();
		
		S1.Search(0);
		S1.Search("Yash","CSEAI");
		S1.Search(0,"YASH");
		S1.Search("Vivek",64);

		
	}
}