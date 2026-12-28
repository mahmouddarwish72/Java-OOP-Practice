package org.example;

public class hourly_employee extends employee implements display{
    double hour_rate ;
    int number_of_hour ;

    public hourly_employee() {
    }

    public hourly_employee(String name, int SSN, String address, org.example.gender gender
    , double hour_rate ,int number_of_hour) {
        super(name, SSN, address, gender);
        this.hour_rate = hour_rate ;
        this. number_of_hour=number_of_hour;
    }

    public double getHour_rate() {
        return hour_rate;
    }

    public void setHour_rate(double hour_rate) {
        this.hour_rate = hour_rate;
    }

    public int getNumber_of_hour() {
        return number_of_hour;
    }

    public void setNumber_of_hour(int number_of_hour) {
        this.number_of_hour = number_of_hour;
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
    public double earning() {
        return (hour_rate* number_of_hour);
    }

    @Override
    public String toString() {
        return "hourly_employee{" +
                "hour_rate=" + hour_rate +
                ", number_of_hour=" + number_of_hour +
                '}';
    }
}
