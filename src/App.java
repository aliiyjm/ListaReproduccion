public class App {
    public static void main(String[] args) throws Exception {
        
        SinglyLinkedList playlist = new SinglyLinkedList();
        playlist.addSong("Livin' On A Prayer", 210);
        playlist.addSong("Back In Black", 180);
        playlist.addSong("Dogs", 240);

        System.out.println("Playlist:");
        playlist.printList();

        System.out.println("Total Duration: " + playlist.getTotalDuration() + "s");

        playlist.removeSong("Dogs");
        System.out.println(" Playlist Actualizada:");
        playlist.printList();

        System.out.println("Total Duration: " + playlist.getTotalDuration() + "s");
    }
}
