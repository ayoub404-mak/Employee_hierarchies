public class Person {
    String name ;
    double age ;
    String address;
    String nationality;
    public Person(){

    }
    public Person(String n,double a, String ad, String nat){
        name =n;
        age=a;
        address =ad;
        nationality = nat;
    }

// SETTERS : 
    public void setname(String n){
        name = n;
    }
    public void setage(double a){
        age =a;
    }
    public void  setaddress(String ad){
        address=ad;
    }
    public void setnationalty(String nat){
        nationality=nat;
    }
// GETTERS 
    public String getname(){
        return name;
    }
    public double getage(){
        return age;
    }
    public String getaddresse(){
        return address;
    }
    public String getnationalty(){
        return nationality;
    }
    public void print_all_detailes(){
        System.out.println("Name : "+name+"|age: "+age+"| nationality: "+nationality+"| addresse: "+address);
    }
}
