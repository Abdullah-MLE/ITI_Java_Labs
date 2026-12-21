		class Main {
								@FunctionalInterface
				interface Convert {
				public double centToFahrenheit(double c );
				} 
				
				public static class Temperature implements  Convert {
			
					public double centToFahrenheit(double c ) {
						
						return 	(c * 9/5) + 32 ;
						
					}
					
				}
					
						interface Root {
				public double[] getRoots(double a , double b, double c );
				} 
				
					public static class Quad implements  Root {
			
					public double[] getRoots(double a , double b, double c ){
						
						double arr[] = new double[2];
						
						arr[0] = ((b*-1) + Math.sqrt(b*b  - 4*a*c))/ (2*a);
						arr[1] = ((b*-1) - Math.sqrt(b*b  - 4*a*c))/ (2*a);
						return arr;
					}
					
				}
				
				
			public static void main (String args[])
				{  
				
		//	Temperature t = new Temperature();
		
		//			 System.out.println( t.centToFahrenheit(12));
		
		
		Quad q = new Quad();
		
		
		double arr[] = new double[2] ;
		arr = 	q.getRoots(1,-5,6); // 2 , 3
			System.out.println( arr[0]); 
			System.out.println( arr[1]); 
			
				
				} // endmain
				
			}
