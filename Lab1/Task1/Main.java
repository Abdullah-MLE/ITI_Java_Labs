public class Main 

{
    public static void main(String[] args) 
    
    
    {



int array[] = new int[1000];



for (int i=0;i<1000;i++)
{
    array[i]=i;
}
int min=array[0];
int max=array[0];

var timeBeforeBrouteForce=System.nanoTime();

for (int j=0;j<1000;j++)
    
    
    {
    
      if (array[j]<min)
      {
      min=array[j];
      }
      if (array[j]>max)

      {
          max=array[j];    
      }
    
}


var timeAfterBrouteForce= System.nanoTime();



System.out.println("broute force time ");
System.out.println(timeAfterBrouteForce-timeBeforeBrouteForce);

var target=999;
var start =0;
var end=999;
boolean found=false;




var timeBeforeBST=System.nanoTime();
while(start<=end)
{
	var mid=(start+end) /2;

	if(array[mid]==target )
	{
		found=true;
		break;
		
	}
	else if (target>array[mid])
	{
		start=mid+1;
		
	}
	
	else
	{
		end=mid-1;
	}
			



}


System.out.println(found);
var timeAfterBST=System.nanoTime();



System.out.println("BST time ");
System.out.println(timeAfterBST-timeBeforeBST);


	}

}