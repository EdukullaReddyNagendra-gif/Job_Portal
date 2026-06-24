public class Job {
    private int jobId;
    private String jobRole;
    private int salary;
    private String skill;
    private String company;
    private int year;
    Job( int jobId,String jobRole,int salary,String skill,String company,int year){
        this.jobId=jobId;
        this.jobRole=jobRole;
        this.salary=salary;
        this.skill=skill;
        this.company=company;
        this.year=year;
    }
    public void viewjob(){
        System.out.println(" jobId is" +this.jobId);
        System.out.println("jobRole is" +this.jobRole);
        System.out.println("salary is " +this.salary);
        System.out.println("skill is" +this.skill);
        System.out.println("company is" +this.company);
        System.out.println("year is "+ this.year);

    }public  int getyear(){
        return year;
    }


    
}
