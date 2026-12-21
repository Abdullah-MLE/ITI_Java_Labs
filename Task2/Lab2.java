import java.util.StringTokenizer;
import java.util.function.Function;

class Lab2
{
	public static void main(String args[])
	{
		String str = "ITI develops people and ITI house of developers and ITI for 			people";
		System.out.println(str);
		String target = "ITI";
		String[] words = str.split(" ");
		int count = 0;
		for(int i = 0;i< words.length;i++)
		{
			if(words[i].equals(target))
				count++;
		}
		System.out.println("num of times word " + target + " occured : " + count);
		
		System.out.println("-------------------------------------");
		
		int count2 = 0;
		
		for(int i = 0;i<str.length();i++)
		{
			if(str.charAt(i) == target.charAt(0) && str.substring(i,i+target.length()).equals(target))
			{
				count2++;
			}
		}
		
		System.out.println("num of times word " + target + " occured : " + count2);
		
		System.out.println("-------------------------------------");
		
		String delimiter = "ITI";
		
		String str2 = str.replace(delimiter,"$");
		
		System.out.println(str2);
		
		StringTokenizer s = new StringTokenizer(str2 , "$");
		
		while (s.hasMoreTokens()) {
		    System.out.println(s.nextToken());
		}
		
		System.out.println("-------------------------------------");
		
		String IP = "192.168.1.1";
		
		System.out.println(IP);
		
		String[] splitedIP = IP.split("\\.");

		for(int i = 0;i< splitedIP.length;i++)
		{
			System.out.println(splitedIP[i]);
		}
		
		System.out.println("-------------------------------------");
		
		Temp t = new Temp();
		System.out.println(t.apply(5));
		
		System.out.println("-------------------------------------");
		
		Quadratic q = new Quadratic();
		
		Double[] QuadArgs = new Double[3];
		
		QuadArgs[0] = 1.0;
		QuadArgs[1] = -5.0;
		QuadArgs[2] = 6.0;
		
		Double [] res = q.apply(QuadArgs);
		
		for(int i = 0;i<res.length;i++)
			System.out.println(res[i]);
	}
}

class Temp implements Function<Integer,Integer>
{
	@Override
    public Integer apply(Integer C) {
        return C * (9/5) + 32;
    }
}

class Quadratic implements Function<Double [] ,Double[]>
{
	@Override
    public Double[] apply(Double[] args) {
        Double a = args[0];
        Double b = args[1];
        Double c = args[2];
        
        double under_root = b*b - (4*a*c);
        under_root = Math.sqrt(under_root);
        
        Double[] ans = new Double[2]; 
        
        ans[0] = (-b + under_root)/(2*a);
        ans[1] = (-b - under_root)/(2*a);
        
   	return ans;
    }
}
