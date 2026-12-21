public class Temperature implements TempConvert<Integer,Integer> {
        public  void calculate(Integer Temp,Integer res){

        res= (Temp * 9 / 5) + 32;
        }
    static public void main(String args[]){
    //   Integer Temp=25;
    //   double  res=calculate(Temp);

    }
}
