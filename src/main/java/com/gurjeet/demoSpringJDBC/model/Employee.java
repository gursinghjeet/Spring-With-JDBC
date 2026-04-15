package com.gurjeet.demoSpringJDBC.model;

import org.springframework.stereotype.Component;

@Component
public class Employee {

    private int Eid;
    private String Ename;
    private String Esalary;
    private String Edepartment;

    public int getEid() {
        return Eid;
    }

    public void setEid(int eid) {
        Eid = eid;
    }

    public String getEname() {
        return Ename;
    }

    public void setEname(String ename) {
        Ename = ename;
    }

    public String getEsalary() {
        return Esalary;
    }

    public void setEsalary(String esalary) {
        Esalary = esalary;
    }

    public String getEdepartment() {
        return Edepartment;
    }

    public void setEdepartment(String edepartment) {
        Edepartment = edepartment;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "Eid=" + Eid +
                ", Ename='" + Ename + '\'' +
                ", Esalary='" + Esalary + '\'' +
                '}';
    }
}
