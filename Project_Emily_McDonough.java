import java.util.*;
import java.io.*;

public class Project_Emily_McDonough
{
	public static void main(String[] args) throws FileNotFoundException {		
		String provName = "PLACEHOLDER";
		String polNameFirst;
		String polNameLast;
		String polSmoke = "PLACEHOLDER";
		String polNumber;
      String blank = " ";
      
		double polAge = 0;
		double polHeight = 0;
      double polWeight = 0;
      double bmi = 0;
      double feeTotal = 0;
      
      int smokeNo = 0;
      int smokelessNo = 0;
      
      File polsrc = new File("PolicyInformation.txt");
      Scanner reader = new Scanner(polsrc);
      
      ArrayList<Policy> data = new ArrayList<Policy>();
      
//end of variables
      
      while(reader.hasNext()) {
		   polNumber = reader.nextLine();
         provName = reader.nextLine();
         polNameFirst = reader.nextLine();
         polNameLast = reader.nextLine();
         
         blank = reader.nextLine();
         polAge = Double.parseDouble(blank);
         
         polSmoke = reader.nextLine();
         
         blank = reader.nextLine();
         polHeight = Double.parseDouble(blank);
         
         blank = reader.nextLine();
         polWeight = Double.parseDouble(blank);
         
         if(reader.hasNext()) {
            reader.nextLine();
         }
         
         data.add(new Policy (polNumber, provName, polNameFirst, polNameLast, polAge, polSmoke, polHeight, polWeight));
      }
      
      reader.close();
      
      for(Policy policy : data) {
         System.out.println("Policy Number: " + policy.getPolNumber());
         System.out.println("Provider Name: " + policy.getProvName());
         System.out.println("Policyholder's First Name: " + policy.getPolNameFirst());
         System.out.println("Policyholder's Last Name: " + policy.getPolNameLast());
         System.out.println("Policyholder's Age: " + policy.getPolAge());
         System.out.println("Policyholder's Smoking Status: " + policy.getPolSmoke());
         if (policy.getPolSmoke().equalsIgnoreCase("smoker")) {
            smokeNo ++;
         } else {
            smokelessNo ++;
         }
         System.out.println("Policyholder's Height: " + policy.getPolHeight());
         System.out.println("Policyholder's Weight: " + policy.getPolWeight());
         System.out.printf("Policyholder's BMI: %.2f \n", policy.bmiCalc(polHeight, polWeight, bmi));
         System.out.printf("Policy Price: %.2f \n", policy.feeCalc(polAge, polSmoke, bmi, feeTotal));
         System.out.println();
      }
      
      System.out.println("The number of policies with a smoker is " + smokeNo);
      System.out.println("The number of policies with a non-smoker is " + smokelessNo); 
	}
}