class Ex2 {
    public static void main(String args[]){
        String str="Potatoe1s";
        boolean f=true;
        for(int i=0;i<str.length();i++){
            if(!Character.isLetter(str.charAt(i))){
                f=false;
            }
        }
        if(f){
            System.out.println("String Contains only alphabetical letters");
        }else{
            System.out.println("String doesn't Contains only alphabetical letters");
        }
        String str2="Jarjorrr1";
        boolean res=str2.chars().allMatch(Character::isLetter);
        if(res){
            System.out.println("String Contains only alphabetical letters");
        }else{
            System.out.println("String doesn't Contains only alphabetical letters");
        }
        
    }    
}
