package org.example;
enum gender {male, female};
public abstract class employee {
    String name ;
    int SSN ;
    String address;
    gender gender ;
    public employee()
    {

    }
    public employee (String name,int SSN,String address,gender gender){
        this.name=name;
        this.SSN=SSN;
        this.address=address;
        this.gender= gender;
    }

    public void setName(String name) {
        this.name = name;
    }


    public String getName() {
        return name;
    }

    public void setSSN(int SSN) {
        this.SSN = SSN;
    }

    public int getSSN() {
        return SSN;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }

    public void setGender(org.example.gender gender) {
        this.gender = gender;
    }

    public org.example.gender getGender() {
        return gender;
    }
    public abstract double earning();

    @Override
    public String toString() {
        return "employee{" +
                "name='" + name + '\'' +
                ", SSN=" + SSN +
                ", address='" + address + '\'' +
                ", gender=" + gender +
                '}';
    }
}

