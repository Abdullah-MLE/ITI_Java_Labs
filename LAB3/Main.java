class invalid extends Exception{
    public invalid(String msg){
        super(msg);
    }
}

class test{
    public void checkAge(int age) throws invalid{
        if(age<0){
            throw new invalid("Age can not be negative");
        }else{
            System.out.println(age + " is valid");
        }
    }
    public void checkName(String name) throws invalid{
        if(name.isEmpty()|| name==null){
            throw new invalid("Name can not me empty or null");
        }else{
            System.out.println(name+" is valid");
        }
    }
    public void checkGrade(int grade) throws invalid{
        if(grade <0|| grade>100){
            throw new invalid("grade must be between 0 and 100");
        }else{
             System.out.println(grade+" is valid");
        }
    }
}

class Main{
    public static void main(String [] args){
        test t1 = new test();
        try{
            t1.checkAge(25);
            t1.checkAge(-25);
        }catch(invalid o){
            System.out.println(o.getMessage());
        }final1ly{
            System.out.println("checked the age");
        }

        try{
            t1.checkGrade(50);
            t1.checkGrade(-3);
        }catch(invalid o){
            System.out.println(o.getMessage());
        }finally{
             System.out.println("checked the grade");
        }
        try{
            t1.checkName("ahmed");
            t1.checkName("");
        }catch(invalid o){
            System.out.println(o.getMessage());
        }finally{
            System.out.println("checked the name");
        }
    }
}