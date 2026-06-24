
import java.util.ArrayList;
import java.util.Scanner;

public class jobprovider {
    public void addJob(ArrayList<Job>jobs,Scanner sc){
        System.out.println("enter job id");
        int id =sc.nextInt();
        sc.nextLine();
        System.out.println("enter job role");
        String role=sc.nextLine();
        sc.nextLine();
        System.out.println("enter salary in LPA");
        int salary=sc.nextInt();
         sc.nextLine();
        System.out.println("enter job skill");
        String skill=sc.nextLine();
         sc.nextLine();
        System.out.println("enter company");
        String company=sc.nextLine();
         sc.nextLine();
        System.out.println("enter the year");
        int year=sc.nextInt();
        jobs.add(new Job(id,role,salary,skill,company,year));
        System.out.println("Job added successfully");


    }
    public void viewJobs(ArrayList<Job> jobs){
        if(jobs.isEmpty()){
            System.out.println("no jobs");
        }
        for(Job j:jobs){
            j.viewjob();
        }
    }
    public void viewApplicants(ArrayList<applicantdetails> applications){
        if(applications.isEmpty()){
            System.out.println("no application is found");
        }
        for(applicantdetails i:applications){
            i.viewapplicants();
        }
    }
    
}
