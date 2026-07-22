package org.example;

public class Car {
    private String carname;
    private String companyname;
    private Tyre tyre;


    public String getCarname() {
        return carname;
    }

    public void setCarname(String carname) {
        this.carname = carname;
    }

    public String getCompanyname() {
        return companyname;
    }

    public void setCompanyname(String companyname) {
        this.companyname = companyname;
    }

    public Tyre getTyre() {
        return tyre;
    }

    public void setTyre(Tyre tyre) {
        this.tyre = tyre;
    }

    @Override
    public String toString() {
        return "Car{" +
                "carname='" + carname + '\'' +
                ", companyname='" + companyname + '\'' +
                ", tyre=" + tyre.getCompanyname()  + " tyreAge= "  + tyre.getLifeoftyre() +
                '}';
    }

    public static void main(String[] args) {
        Car c = new Car();
        Tyre tyre = new Tyre();

        c.setCompanyname("Mahendra");
        c.setCarname("Thar");
        c.setTyre(tyre);
        tyre.setCompanyname("Apollo ");
        tyre.setLifeoftyre(5);
        System.out.println(c.toString());
    }
}
