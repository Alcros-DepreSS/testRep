package assignment1;

public class steam {
    String name;
    String genre;
    int price;
    int id;
    private static int count = 1;
    public steam(){}
    public steam(String name,String genre,int price){
        this.id = count++;
        this.name = name;
        this.genre = genre;
        this.price = price;
    }
    public steam(String name,String genre){
        this.id = count++;
        this.name = name;
        this.genre = genre;
        this.price = 3000;
    }
    public void setName( String name){
        this.name = name;
    }
    public void setGenre(String genre){
        this.genre = genre;
    }
    public String getName(){
        return this.name;
    }
    public String getGenre(){
        return this.genre;
    }
}
