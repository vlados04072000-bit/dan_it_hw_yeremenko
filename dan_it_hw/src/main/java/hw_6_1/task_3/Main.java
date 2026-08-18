package hw_6_1.task_3;

public class Main {

    public static void main(String[] args) {

        Media media = new Media("Unknown Media", 10);
        Media music = new Music("Shape of You", 4, "Ed Sheeran");
        Media video = new Video("Java Tutorial", 30, "1920x1080");

        media.play();
        music.play();
        video.play();
    }
}