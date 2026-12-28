package org.example;

import java.io.PrintStream;

public class base_plus_commission extends commisson_employee implements display{
    double base ;

    public base_plus_commission(double base) {
        this.base = base;
    }

    public base_plus_commission(String name, int SSN, String address, org.example.gender gender, double gross_salary, double comissoion_rate, double base) {
        super(name, SSN, address, gender, gross_salary, comissoion_rate);
        this.base = base;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    @Override
    public double earning() {
        return (base+(comissoion_rate*gross_salary));
    }

    @Override
    public void displa_all_information() {
        super.displa_all_information();
        System.out.println(toString());

    }

    @Override
    public void displa_earning_information() {
        System.out.println(earning());

    }

    @Override
    public String toString() {
        return "base_plus_commission{" +
                "base=" + base +
                '}';
    }
}
