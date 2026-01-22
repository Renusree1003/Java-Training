package abstraction;

public class Task8 {
	public static void main(String[] args) {

        MediaPlayer audio = new AudioPlayer(10, 4.5);
        MediaPlayer video = new VideoPlayer(120);

        audio.play();
        System.out.println(audio.getMediaDuration());
        audio.pause();

        video.play();
        System.out.println( video.getMediaDuration());
        video.pause();
    }

}
abstract class MediaPlayer {

    void play() {
        System.out.println("Media is playing");
    }

    void pause() {
        System.out.println("Media is paused");
    }

    abstract double getMediaDuration(); 
}

class AudioPlayer extends MediaPlayer {

    private int numberOfTracks;
    private double averageTrackDuration; 

    AudioPlayer(int numberOfTracks, double averageTrackDuration) {
        this.numberOfTracks = numberOfTracks;
        this.averageTrackDuration = averageTrackDuration;
    }

    
    double getMediaDuration() {
        return numberOfTracks * averageTrackDuration;
    }
}

class VideoPlayer extends MediaPlayer {

    private double duration; 

    VideoPlayer(double duration) {
        this.duration = duration;
    }

   
    double getMediaDuration() {
        return duration;
    }
}



