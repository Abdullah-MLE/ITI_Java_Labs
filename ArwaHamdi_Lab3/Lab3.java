class InvalidDataException extends Exception {
    public InvalidDataException(String message){
        super(message);
    }
}
class Employee{
public void checkAge (int n) throws InvalidDataException{
if (n<18){
throw new InvalidDataException("age must be greater than 18");
}
else{
    System.out.println("age is valid");
}
}


public void checkpassword (int n) throws InvalidDataException{
if (String.valueOf(n).length()<8){
throw new InvalidDataException("password must be greater than or equal to 8 characters");
}
else{
    System.out.println("password is valid");
}
}


public void checkSalary (int n) throws InvalidDataException{
if (n<5000){
throw new InvalidDataException("salary is too low");
}
else{
    System.out.println("Salary is valid");
}
}
}

class NotValidDataException extends RuntimeException {
    public NotValidDataException(String message){
        super(message);
    }
}

class Employee2{
public void checkAge (int n) throws NotValidDataException{
if (n<18){
throw new NotValidDataException("age must be greater than 18");
}
else{
    System.out.println("age is valid");
}
}


public void checkpassword (int n) throws NotValidDataException{
if (String.valueOf(n).length()<8){
throw new NotValidDataException("password must be greater than or equal to 8 characters");
}
else{
    System.out.println("password is valid");
}
}


public void checkSalary (int n) throws NotValidDataException{
if (n<5000){
throw new NotValidDataException("salary is too low");
}
else{
    System.out.println("Salary is valid");
}
}
}
class Lab3 {
public static void main(String args[]){
Employee e=new Employee();
Employee2 em=new Employee2();
try{
e.checkAge(16);
} catch(InvalidDataException error){
    System.out.println(error);
}

try{
e.checkpassword(1234567);
}catch(InvalidDataException err){
 System.out.println(err);
}

try{
e.checkSalary(3050);
}catch(InvalidDataException err){
 System.out.println(err);
}

em.checkAge(13);
em.checkpassword(34567);
em.checkSalary(4500);

}
}


