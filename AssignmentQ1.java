/*01.	Develop a class named Person and another class Address with appropriate data members for first name, last name, age , street, city, pin code. Create necessary accessors and mutators. Arrange to display the values on the console. */
public class Address{
    String street,city,pinCode;
    //Setter Function
    public void setStreet(String street){
        this.street=street;
    }

    public void setCity(String city){
        this.city=city;
    }

    public void getPinCode(String pinCode){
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
}

public class Person{
    String firstName,lastName;
    int age;
    Address address;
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
}

class AssignmentQ1{
    public static void main(String args[]){

    }
}