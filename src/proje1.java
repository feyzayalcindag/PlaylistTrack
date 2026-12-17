/* Feyza Yalçındağ 250444002 */
public class proje1 {
    public static void main(String[] args ){
        System.out.println("===Playlist Track Demo === \n");
        Track t4 = new Track() ;
        Track t1 = new Track("Believer");
        Track t2 = new Track("Believer", "Imagine Dragons");
        Track t3 = new Track("Believer", "Imagine Dragons", 204, false);
        Track t5 = new Track("Believer", "Imagine Dragons", -23, false ) ;
        Track t6 = new Track("Believer", "Imagine Dragons", 204, true );


        System.out.println("Default Track");
        System.out.println(t4);
        System.out.println("Title-only track" );
        System.out.println(t1);
        System.out.println("Title + Artist Track");
        System.out.println(t2);
        System.out.println("Full Track (non-expilicit");
        System.out.println(t3);
        System.out.println("Invalid Duration Test");
        System.out.println(t5);
        System.out.println("Expilicit test");
        System.out.println(t6);
        System.out.println("Getter Test");
        System.out.println(t3.getTitle());
        System.out.println(t3.getArtist());
        System.out.println(t3.getDurationFormatted());
        System.out.println(t3.isExplicit());
    }
}
