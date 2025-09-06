package StudentManagemetSystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main2 {

	private static List<Student> studentlist;

	public static void main(String[] args) {

		System.out.println(" ************ Student Management System ************ ");
		System.out.println("************ Welcome ************");

		studentlist = new ArrayList<Student>();
		Student s1 = new Student("RaJ Jain", 22, "S-234");

		s1.enrollCourse("Java");
		s1.enrollCourse("DSA");
		s1.enrollCourse("DevOps");
		// s1.enrollCourse("C#");

		Student s2 = new Student("uday jain", 30, "S-111");
		s2.enrollCourse("DSA");

		Student s3 = new Student("Rajesh", 23, "S-123");
		s3.enrollCourse("DevOps");

		Student s4 = new Student("Ak", 20, "S-1230");
		s4.enrollCourse("DevOps");

		studentlist.add(s1);
		studentlist.add(s2);
		studentlist.add(s3);
		studentlist.add(s4);

		Student result = findStudentId("S-111");
		System.out.println(result);
		sortbyName();

	}

	public static void sortbyName() {

		Comparator<Student> StudentNameComprator = (o1, o2) -> o1.getName().compareTo(o2.getName());

		Collections.sort(studentlist, StudentNameComprator);
		System.out.println(studentlist);
	}

	public static Student findStudentId(String studentId) {

		Student result = null;
		try {
			result = studentlist.stream().filter(x -> x.getStudentId().equalsIgnoreCase(studentId)).findFirst()
					.orElseThrow(() -> new RuntimeException("No Data Found !!!"));
		} catch (RuntimeException e) {
			System.err.println("Student with ID " + studentId + " not found");
		}
		return result;
	}
}
