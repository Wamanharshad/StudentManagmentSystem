package StudentManagemetSystem;

public class Main {

	public static void main(String[] args) {

		System.out.println(" ************ Student Management System ************ ");
		System.out.println("************ Welcome ************");

		Student s1 = new Student("RaJ Jain", 22, "S-234");

		s1.enrollCourse("Java");

		System.out.println(s1);
		
		Student s2 = new Student("uday jain", 30, "S-111");
		s2.enrollCourse("DSA");
		
		System.out.println(s2);
		
		Student s3 = new Student("Rajesh", 23, "S-123");
		s3.enrollCourse("DevOps");
		
		System.out.println(s3);

	}

}
