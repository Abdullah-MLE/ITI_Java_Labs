			class Main {
			
			
				static int countWord(String sentence , String word) 
						
				{
					String[] myArray = sentence.split(" ");
					int count = 0;
						for(int i =0 ; i< myArray.length ; i++)
						{
							if (word.equals(myArray[i])) count++;
						}
						return count;
				}
				
				
					static int countWord2(String sentence , String word) 
						
				{
					String[] myArray = sentence.split(" ");
					int count = 0;
						for(int i =0 ; i< myArray.length ; i++)
						{
							if (word.compareTo(myArray[i]) == 0 ) count++;
						}
						return count;
				}
				
				static String tokenize(String sentence , String delimiter) {
					String res ="" ;
					sentence = sentence.replaceAll(delimiter, "#");
					String[] myArray = sentence.split("#");
					for(int i =0 ; i< myArray.length ; i++)
					{
						res+=myArray[i];
					}
					return res;
					
				}
				
				
					static String tokenizeIP(String sentence) {
					
					String[] myArray = sentence.split("\\.");
					return String.join("", myArray);
					
				}
				
			public static void main (String args[])
				{  
		
//					 System.out.println( countWord("hello mo hi mo we love mo","mo") );
//					 System.out.println( countWord2("hello mo hi mo we love mo","mo") );
					
// 				 				 System.out.println(  tokenize("ITI develops people and ITI house of developers and ITI for people","ITI") );
			
								  System.out.println( tokenizeIP("11111.22222.33333.33333"));

				
				} // endmain
				
				
			}
