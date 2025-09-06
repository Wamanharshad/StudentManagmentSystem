package StudentManagemetSystem;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {
	private String name;
	private int age;
	private String studentId;
	private List<String> courses;

	public Student(String name, int age, String studentId) {
		super();
		if (validateAge(age) && validateName(name) && validateStudentID(studentId)) {
			this.name = name;
			this.age = age;
			this.studentId = studentId;
			courses = new ArrayList<String>();
		}
	}

	public void enrollCourse(String course) {
		if (validateCourseName(course)) {
			if (!courses.contains(course)) {
				courses.add(course);
				System.out.println("Student is enrolled to " + course + " Successfully !!");

			} else {
				System.err.println("Student Already Enrolled course " + course);
			}
		}
	}

	public void printStudentInfo() {
		System.out.println(" ***************** Printing Student Information ***************** ");
		System.out.println("Student Name" + name);
		System.out.println("Student age" + age);
		System.out.println("Student studentId" + studentId);
		System.out.println("Student courses" + courses);
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentId=" + studentId + ", courses=" + courses + "]";
	}

	public boolean validateAge(int age) {

		if (age > 19 && age <= 35) {
			return true;
		} else {
			System.err.println("Invalide Age !!!!!!!!!!! Student ages need to between 19 to 35");
			return false;
		}

	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getStudentId() {
		return studentId;
	}

	public List<String> getCourses() {
		return courses;
	}

	public boolean validateName(String name) {
		String nameRegex = "^[a-zA-Z\\s]+$";
		Pattern namePattern = Pattern.compile(nameRegex);
		Matcher nameMatcher = namePattern.matcher(name);
		if (nameMatcher.matches()) {
			return true;
		} else {
			System.err.println("Invalid Name !!!!!!!! Please Enter the Alphabate");
			return false;
		}
	}

	public boolean validateStudentID(String studentId) {
		String studentRegex = "S-\\d+$";
		Pattern studentIdPattern = Pattern.compile(studentRegex);
		Matcher studentIdMatcher = studentIdPattern.matcher(studentId);
		if (studentIdMatcher.matches()) {
			return true;
		} else {
			System.err.println("Invalid StudenID !!!!!!!!!!! please correct the StudentID");
			return false;
		}
	}

	public boolean validateCourseName(String course) {
		if (course.equalsIgnoreCase("Java") || course.equalsIgnoreCase("DSA") || course.equalsIgnoreCase("DevOps")) {
			return true;
		}
		else {
			System.err.println("Invalid course name !!!!!!!!! Please select courses from list [Java, DSA and DevOps]");
			return false;
		}
	}
}
