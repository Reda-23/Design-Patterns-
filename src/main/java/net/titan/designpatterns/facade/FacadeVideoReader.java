package net.titan.designpatterns.facade;

public class FacadeVideoReader {

    public String videoReader(){
        FileLoader fileLoader = new FileLoader();
        fileLoader.loadFile("pan.vid");
        VideoDecoder videoDecoder = new VideoDecoder();
        videoDecoder.decodingVideo();
        AudioMixer audioMixer =new AudioMixer();
        String typeMixer = audioMixer.audioTypeMixer("mp3");
        VideoRenderer videoRenderer = new VideoRenderer();
        videoRenderer.videoLoading();
        return typeMixer + " !";
    }
}
