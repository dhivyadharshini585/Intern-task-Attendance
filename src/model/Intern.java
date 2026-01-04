package model;
public class Intern{
    int id ;
    String name;
    public Intern(int id, String name ){
        this.id=id;
        this.name=name;

    }
    public String Tofilestring(){

        return id+","+ name;
    }
}