package assignment_1;

public class anime {
    String name;
    String genre;
    int sumOfEpisodes;
    public int getEpisodes() {
        return sumOfEpisodes;
    }
    public void setSumOfEpisodes(int sumOfEpisodes) {
        if (sumOfEpisodes > 0){
            this.sumOfEpisodes = sumOfEpisodes;
        }
        else {
            System.out.print("sum of episdes cant be less than 1");
        }
    }
    public anime(String name,String genre,int sumOfEpisodes){
        this.name = name;
        this.genre = genre;
        this.sumOfEpisodes = sumOfEpisodes;
    }
    public anime(String name,String genre){
        this.name = name;
        this.genre = genre;
        this.sumOfEpisodes = 100;
    }
    public anime(){
    }
}
