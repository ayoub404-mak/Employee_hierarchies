public class Salaried_Employeed extends Employee {
    double bonus;
    double deduction;

    public Salaried_Employeed(){

    }
    public Salaried_Employeed(String n, double a,String ad, String nat,double sal,String r,String j,double b,double d){
        super(n,a,ad, nat,sal, r,j);
        bonus=b;
        deduction=d;
    }
    @Override
    public double get_salary(){
        return salary+bonus-deduction;
    }



}
