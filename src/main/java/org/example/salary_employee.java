package org.example;

public class salary_employee extends employee implements display {
    double salary ;
    double bouns;
    double deadaction ;
    public salary_employee (){

    }
    public salary_employee(String name,int SSN,String address,gender gender,
                           double salary,double bouns , double deadaction){
        super(name,SSN,address,gender);
        this.salary=salary;
        this.bouns=bouns;
        this.deadaction=deadaction;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public void setBouns(double bouns) {
        this.bouns = bouns;
    }

    public double getBouns() {
        return bouns;
    }

    public void setDeadaction(double deadaction) {
        this.deadaction = deadaction;
    }

    public double getDeadaction() {
        return deadaction;
    }
    @Override
    public double earning(){
        return (salary+bouns-deadaction);
    }

    @Override
    public void displa_all_information() {
        System.out.println(super.toString());
        System.out.println(toString());




    }

    @Override
    public void displa_earning_information() {
        System.out.println(earning());


    }
    @Override
    public String toString() {
        return "salary_employee{" +
                "salary=" + salary +
                ", bouns=" + bouns +
                ", deadaction=" + deadaction +
                '}';
    }



}
