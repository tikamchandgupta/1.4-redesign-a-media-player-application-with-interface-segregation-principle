package com.epam.campus;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        Radio radio = new Radio();
        Tv tv = new Tv();
        radio.audioPlayer.play();
        tv.videoPlayer.play();
        tv.audioPlayer.play();
    }
}
