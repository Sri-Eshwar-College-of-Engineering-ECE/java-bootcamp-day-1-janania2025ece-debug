
public class Employee {

	public
	int basicSalary = 30000;
	public void calculateSalary()
	{
		int bonus = 5000;
		System.out.println("Basic Salary: " + basicSalary + "\n" +"Bonus: " + bonus + "\n" + "Total Salary: " + (basicSalary+bonus));
	}
	public static void main(String[] args) {
		Employee salary = new Employee();
		salary.calculateSalary();
	}

}
