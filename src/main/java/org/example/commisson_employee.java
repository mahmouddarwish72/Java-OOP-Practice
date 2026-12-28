package org.example;

public class commisson_employee extends employee implements display {
    double gross_salary;
    double comissoion_rate  ;
    public commisson_employee(){

    }
    public commisson_employee(String name,int SSN,String address,gender gender,
                              double gross_salary , double comissoion_rate){
        super(name,SSN,address,gender);
        this.gross_salary=gross_salary;
        this.comissoion_rate=comissoion_rate;
    }

    public void setGross_salary(double gross_salary) {
        this.gross_salary = gross_salary;
    }

    public double getGross_salary() {
        return gross_salary;
    }

    public void setComissoion_rate(double comissoion_rate) {
        this.comissoion_rate = comissoion_rate;
    }

    public double getComissoion_rate() {
        return comissoion_rate;
    }
    @Override
    public double earning(){
        return (gross_salary*comissoion_rate);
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
        return "commisson_employee{" +
                "gross_salary=" + gross_salary +
                ", comissoion_rate=" + comissoion_rate +
                '}';
    }
}
