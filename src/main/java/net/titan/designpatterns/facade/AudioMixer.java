package net.titan.designpatterns.facade;

public class AudioMixer {

    public String audioTypeMixer(String type){
        return type.equals("mp3") ? "MP3" : "MP4";
    }
}
