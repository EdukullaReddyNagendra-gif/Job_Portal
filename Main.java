import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        ArrayList<Job> jobs=new ArrayList<>();
        ArrayList<applicantdetails> applications=new ArrayList<>(); 
        Scanner sc =new Scanner (System.in);
        jobprovider Jobprovider=new jobprovider();
        Applicant applicant=new Applicant ();
        while (true) { // loops runs infinite times
            System.out.println("welcome to job portal");
            System.out.println("Enter an option");
            System.out.println("1==> job provider");
            System.out.println("2==>  job seeker");
            System.out.println("3==> Exit");
            int choice=sc.nextInt();
            switch (choice) {
                
                case 1:
                int option;
                do { 
                    System.out.println("Enter an option");
                    System.out.println("1==> Add job");
                    System.out.println("2==> view jobs");
                    System.out.println("3==> Applications");
                    System.out.println("4== Back");
                    option=sc.nextInt();
                    switch (option) {
                        case 1 :
                            // System.out.println("Enter an option");
                            // System.out.println("1==> job id");
                            // System.out.println("2==> job role");
                            // System.out.println("3==> salary");
                            // System.out.println("4==> skills");
                            // System.out.println("6==> company");
                            //  System.out.println("5==> location");
                            Jobprovider.addJob(jobs, sc);                           
                             break;
                             case 2:
                            //  System.out.println("all jobs are displayed");
                            Jobprovider.viewJobs(jobs);
                             break;
                             case 3:
                             Jobprovider.viewApplicants(applications);
                            //  System.out.println("all allpications are displayed");
                             break;
                            //  case 4:
                            //  return;

                        default:
                            System.out.println("Enter valid option");
                            break;
                    }

                } while (option!=4);
                
                    System.out.println("job provider");
                    break;
                    case 2:
                    do { 
                       System.out.println("1==> View Jobs");
                       System.out.println("2==> filter by year"); 
                       System.out.println("3==> apply job");
                       System.out.println("4==> back");
                       option =sc.nextInt();
                       switch (option) {
                           case 1:
                                    Jobprovider.viewJobs(jobs);
                            //    System.out.println("all jobs");
                               break;
                               case 2:
                               applicant.filterbyyear(jobs,sc);
                            //    System.out.println("filter by year");
                               break;
                               case 3:
                                applicant.apply(applications,sc);
                               System.out.println("Apply jobs");
                            //    case 4:
                            //    return:
                           default:
                               System.out.println("enter valid option");
                               break;
                       }
                       break;
                    } while (option!=4);
                    // System.out.println("job seeker");
                    // break;
                    case 3:
                    System.out.println("THANK YOU");
                    return;
                default:
                     System.out.println("Enter valid option");
                    //  break;
                    }
            // break;
        }}

    }
    
    

