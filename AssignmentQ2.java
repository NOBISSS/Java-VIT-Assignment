// 02.	Develop a simpe payroll system to calculate the net pay to be drawn by an employee. The application should capture the basic details of an employee that includes employee id, name, emp gender, basic pay, allowances, deductions and net pay. Display the output in the format “Mr.X is drawing Rs.5000/- as an net pay”
class Employee{
    private String empId,empName,empGender;
    private double basicPay,allowances,deductions,netPay;
    //Setter Function
    public void setEmpId(String empId){
        this.empId=empId;
    }

    public void setEmpName(String empName){
        this.empName=empName;
    }

    public void setEmpGender(String empGender){
        this.empGender=empGender;
    }

    public void setBasicPay(double basicPay){
        this.basicPay=basicPay;
    }

    public void setAllowances(double allowances){
        this.allowances=allowances;
    }

    public void setDeductions(double deductions){
        this.deductions=deductions;
    }

    public void setNetPay(double netPay){
        this.netPay=netPay;
    }

    //Getter Function
    public String getEmpId(){
        return empId;
    }

    public String getEmpName(){
        return empName;
    }

    public String getEmpGender(){
        return empGender;
    }

    public double getBasicPay(){
        return basicPay;
    }

    public double getAllowances(){
        return allowances;
    }

    public double getDeductions(){
        return deductions;
    }

    public double getNetPay(){
        return netPay;
    }

    public void calculateNetPay(){
        netPay = basicPay + allowances - deductions;
    }

    public void displayEmployeeDetails(){
        if(empGender.equalsIgnoreCase("Male")){
            System.out.println("Mr. " + empName + " is drawing Rs." + netPay + "/- as a net pay");
        } else if(empGender.equalsIgnoreCase("Female")){
            System.out.println("Ms. " + empName + " is drawing Rs." + netPay + "/- as a net pay");
        } else {
            System.out.println(empName + " is drawing Rs." + netPay + "/- as a net pay");
        }
        
    }
}

class AssignmentQ2{
    public static void main(String[] args){
        Employee employee1=new Employee();
        employee1.setEmpId("E001");
        employee1.setEmpName("John Doe");
        employee1.setEmpGender("Male");
        employee1.setBasicPay(5000);
        employee1.setAllowances(1000);
        employee1.setDeductions(500);
        employee1.calculateNetPay();
        employee1.displayEmployeeDetails();
    }
}