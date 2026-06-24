public class applicantdetails {
    private  String name;
    private long phno;
    private String email;
    private int passedout;
    private double cgpa;
    private int jobId;
    applicantdetails(  String name,long phno,String email,int passedout,double cgpa,int jobId){
        this.name=name;
        this.phno=phno;
        this.email=email;
        this.passedout=passedout;
        this.cgpa=cgpa;
        this.jobId=jobId;

    }
    public void viewapplicants(){
        System.out.println("name is" +this.name);
        System.out.println("phno is" +this.phno);
        System.out.println("email is" +this.email);
        System.out.println("passedout is" +this.passedout);
        System.out.println("cgpa is" +this.cgpa);
        System.out.println("jobId is" +this.jobId);
        
    }
    
}
