/* Feyza Yalçındağ 250444002 */
public class Track {
    private String title ;
    private String artist ;
    private int durationSeconds ;
    private boolean isExplicit ;
    public Track(String title, String artist , int durationSeconds , boolean isExplicit) {
        this.artist = artist;
        this.title = title;
        this.isExplicit = isExplicit;
        if (durationSeconds < 0) {
            System.out.print("Warning : Invalid duration. Setting to 0.");
            durationSeconds = 0;
        } else {
            this.durationSeconds = durationSeconds;
        }
    }
    public Track(){
        title = "Unknown title" ;
        this.artist = "Unknown artist" ;
        isExplicit = false ;
        durationSeconds = 0 ;
    }
    public Track(String title , String artist ){
        this.title = title ;
        this.artist = artist ;
        isExplicit = false ;
        durationSeconds = 0 ;
    }
    public Track (String title){
        this.title = title ;
        artist = "Unknown Artist" ;
        isExplicit = false ;
        durationSeconds = 0 ;

    }
    public String getTitle(){
        return title;
    }
    public String getArtist(){
        return artist ;
    }
    public int getDurationSeconds(){
        return durationSeconds ;
    }
    public boolean isExplicit(){
        return isExplicit ;
    }
    public String getDurationFormatted(){
        int m = durationSeconds / 60 ;
        int s = durationSeconds % 60 ;
        return String.format("%d:%02d", m, s);
    }
    @Override
    public String toString(){
        if ( isExplicit == false ){
            return getTitle() + " by" + getArtist() + " " + getDurationFormatted() ;
        }else{
            return getTitle() + " by" + getArtist() + " " + getDurationFormatted() + "[Expilicit ]" ;

        }
    }
}
