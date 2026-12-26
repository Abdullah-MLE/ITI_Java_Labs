import java.util.Scanner;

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
