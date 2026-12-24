import java.util.Scanner;
// package Labs.Lab3;

// import javax.naming.InvalidNameException;

// class InvalidAgeException extends Exception {

//     InvalidAgeException(String message){
//         super(message);
//     }
// }

// class InvalidSalaryException extends Exception {

//     InvalidSalaryException(String message){
//         super(message);
//     }
// }

// class InvalidStudentNameException extends Exception {

//     InvalidStudentNameException(String message){
//         super(message);
//     }
// }


class InvalidAgeException extends RuntimeException {

    InvalidAgeException(String message){
        super(message);
    }
}

class InvalidSalaryException extends RuntimeException {

    InvalidSalaryException(String message){
        super(message);
    }
}

class InvalidStudentNameException extends RuntimeException {

    InvalidStudentNameException(String message){
        super(message);
    }
}

class Student {
    private int age;
    private String name;
    private double salary;
    public void setAge(int age) throws InvalidAgeException{
        if(age > 0 && age < 100){
            this.age = age;
        } else{
            throw new InvalidAgeException("Invalid age");
        }
    }
    public int getAge(){
        return age;
    }

    public void setSalary(double salary) throws InvalidSalaryException{
        if(salary > 0){
            this.salary = salary;
        } else{
            throw new InvalidSalaryException("Invalid salary");
        }
    }
    public double getSalary(){
        return salary;
    }

    public void setName(String name){
        if(!name.isEmpty()){
            this.name = name;
        } else{
            throw new InvalidStudentNameException("Invalid Student Name");
        }
    }
    public String getName(){
        return this.name;
    }
}

class Main {
    public static void main(String args[]){
        Student s = new Student();
        Scanner scanner = new Scanner(System.in);
        double salary = scanner.nextDouble();
        try{
            s.setAge(-1);
        }catch(InvalidAgeException e){
            System.out.println(e);
        };

        try{
            s.setSalary(salary);
        }catch(InvalidSalaryException e){
            System.out.println(e);
        }

        // s.getSalary();

        try{
            s.setName("");
        }catch(InvalidStudentNameException e){
            System.out.println(e);
        }

        scanner.close();
    }
}
