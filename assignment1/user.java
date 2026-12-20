package assignment1;

public class user {
    String name;
    int id;
    double balance;
    private static int idcounter = 1;
    public user(String name){
        this.id = idcounter++;
        this.name=name;
    }
    public user(String name, double balance){
        this.id = idcounter++;
        this.name =name;
        this.balance=balance; 
    }
    public int getid(){
        return this.id;
    }
    public String getName(){
        return this.name;
    }

}
