 import java.util.ArrayList;
  import java.util.Scanner;

public class Applicant {
    public void apply(ArrayList<applicantdetails> applications,Scanner sc){
        System.out.println("enter the name");
        String name=sc.nextLine();
        System.out.println("enter phone number");
        long phno=sc.nextLong();
        System.out.println("enter email");
        String email=sc.nextLine();
        System.out.println("enter passedout year");
        int passedout=sc.nextInt();
        System.out.println("enter cgpa");
        double cgpa=sc.nextDouble();
        System.out.println("enter jobid");
        int jobid=sc.nextInt();
    }
        public void filterbyyear(ArrayList<Job>jobs,Scanner sc){
            System.out.println("enter the year");
            int year=sc.nextInt();
            boolean found=false;
            for(Job j:jobs){
                if(year==j.getyear()){
                    j.viewjob();
                    found=true;

                }
            }
                if(found==false){
                        System.out.println("no jobs");
                    }

                }
            }           



       
    


    

