package com.epam.campus;

public class Tv implements AudioPlayer, VideoPlayer{
    @Override
    public void playAudio(){
        System.out.println("Tv's audio is playing");
    }

    @Override
    public void playVideo(){
        System.out.println("Tv's video is playing");
    }
}
