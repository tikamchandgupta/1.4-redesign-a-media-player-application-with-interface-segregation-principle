package com.epam.campus;

interface AudioPlayer extends Player{
    public void play(){
        System.out.println("Audio is playing");
    }
}