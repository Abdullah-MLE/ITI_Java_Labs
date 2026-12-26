class Student {
    private int age;
    private String name;
    private double salary;
    public void setAge(int age){
        if(age > 0 && age < 100){
            this.age = age;
        } else{
            throw new InvalidAgeException("Invalid age");
        }
    }
    public int getAge(){
        return age;
    }

    public void setSalary(double salary){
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
