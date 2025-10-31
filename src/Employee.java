public class Employee extends Person  {
    String rank ;
    String job;
    double salary;


    public Employee(){
        
    }
    public Employee(String n, double a,String ad, String nat,double sal,String r,String j){
        super(n,a,ad,nat);
        salary=sal;
        rank=r;
        job=j;

    }

    

    public void set_salary(double sal){
        salary=sal;
    }
    public void set_rank(String r){
        rank=r;
    }
    public void set_job(String j){
        job=j;
    }

    public double get_salary(){
        return salary;
    }
    public String get_rank(){
        return rank;
    }
    public String get_job(){
        return job;
    }
    
    //@Override
    public void print_all_detailes(){
        super.print_all_detailes();
        System.out.println(/*"Name : "+name+"|age: "+age+"| nationality: "+nationality+"| addresse: "+address+*/ 
        "| salary: "+salary+"| rank: "+rank+"| job: "+job);
    }
}
