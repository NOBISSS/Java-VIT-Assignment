/*01.	Develop a class named Person and another class Address with appropriate data members for first name, last name, age , street, city, pin code. Create necessary accessors and mutators. Arrange to display the values on the console. */
 class Address{
    private String street,city,pinCode;
    //Setter Function
    public void setStreet(String street){
        this.street=street;
    }

    public void setCity(String city){
        this.city=city;
    }

    public void setPinCode(String pinCode){
        this.pinCode=pinCode;
    }

    //Getter Function
    public String getStreet(){
        return street;
    }

    public String getCity(){
        return city;
    }

    public String getPinCode(){
        return pinCode;
    }

    public void displayAddressDetails(){
        System.out.println("Street: " + street);
        System.out.println("City: " + city);
        System.out.println("Pin Code: " + pinCode);
    }
}

 class Person{
    private String firstName,lastName;
    private int age;
    //Setter Function
    public void setFirstName(String firstName){
        this.firstName=firstName;
    }

    public void setLastName(String lastName){
        this.lastName=lastName;
    }

    public void setAge(int age){
        this.age=age;
    }

    //Getter Function
    public String getFirstName(){
        return firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public int getAge(){
        return age;
    }

    public void displayPersonDetails(){
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Age: " + age);
    }
}

class AssignmentQ1{
    public static void main(String args[]){
        Person person1=new Person();
        Address address1=new Address();

        person1.setFirstName("John");
        person1.setLastName("Doe");
        person1.setAge(30);

        address1.setStreet("123 Main St");
        address1.setCity("New York");
        address1.setPinCode("10001");

        System.out.println("Person Details:");
        System.out.println("First Name: " + person1.getFirstName());
        System.out.println("Last Name: " + person1.getLastName());
        System.out.println("Age: " + person1.getAge());

        System.out.println("\nAddress Details:");
        System.out.println("Street: " + address1.getStreet());
        System.out.println("City: " + address1.getCity());
        System.out.println("Pin Code: " + address1.getPinCode());

        person1.displayPersonDetails();
        address1.displayAddressDetails();
    }
}