package com.jbk;

public class Employee {
	 private int empId;
	    private String empName;
	    private double salary;
	    private String department;

	    // No Argument Constructor
	    public Employee() {

	    }

	    // Getter and Setter

	    public int getEmpId() {
	        return empId;
	    }

	    public void setEmpId(int empId) {
	        this.empId = empId;
	    }

	    public String getEmpName() {
	        return empName;
	    }

	    public void setEmpName(String empName) {
	        this.empName = empName;
	    }

	    public double getSalary() {
	        return salary;
	    }

	    public void setSalary(double salary) {
	        this.salary = salary;
	    }

	    public String getDepartment() {
	        return department;
	    }

	    public void setDepartment(String department) {
	        this.department = department;
	    }

	    // toString Method

	    @Override
	    public String toString() {
	        return "Employee [empId=" + empId
	                + ", empName=" + empName
	                + ", salary=" + salary
	                + ", department=" + department + "]";
	    }
	}


