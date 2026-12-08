interface MediaPlayer {

    void play();

    void pause();

    void stop();

}

class AudioPlayer implements MediaPlayer {

    String trackName;

    String status = "Stopped";

    AudioPlayer(String track) {

        trackName = track;

    }

    @Override

    public void play() {

        status = "Playing";

        System.out.println("AudioPlayer -> Playing track: " + trackName + " [Status: " + status + "]");

    }

    @Override

    public void pause() {

        status = "Paused";

        System.out.println("AudioPlayer -> Paused track: " + trackName + " [Status: " + status + "]");

    }

    @Override

    public void stop() {

        status = "Stopped";

        System.out.println("AudioPlayer -> Stopped track: " + trackName + " [Status: " + status + "]");

    }

}

class VideoPlayer implements MediaPlayer {

    String videoTitle;

    String status = "Stopped";

    VideoPlayer(String title) {

        videoTitle = title;

    }

    @Override

    public void play() {

        status = "Playing";

        System.out.println("VideoPlayer -> Playing video: " + videoTitle + " [Status: " + status + "]");

    }

    @Override

    public void pause() {

        status = "Paused";

        System.out.println("VideoPlayer -> Paused video: " + videoTitle + " [Status: " + status + "]");

    }

    @Override

    public void stop() {

        status = "Stopped";

        System.out.println("VideoPlayer -> Stopped video: " + videoTitle + " [Status: " + status + "]");

    }

}

class OnlineStreamingPlayer implements MediaPlayer {

    String streamTitle;

    String status = "Stopped";

    OnlineStreamingPlayer(String title) {

        streamTitle = title;

    }

    @Override

    public void play() {

        status = "Streaming";

        System.out.println("OnlineStreamingPlayer -> Streaming live: " + streamTitle + " [Status: " + status + "]");

    }

    @Override

    public void pause() {

        status = "Buffering/Paused";

        System.out.println("OnlineStreamingPlayer -> Paused stream: " + streamTitle + " [Status: " + status + "]");

    }

    @Override

    public void stop() {

        status = "Disconnected";

        System.out.println("OnlineStreamingPlayer -> Ended stream: " + streamTitle + " [Status: " + status + "]");

    }

}

public class MediaPlayerApplication {

    public static void main(String[] args) {

        MediaPlayer m1 = new AudioPlayer("Song.mp3");

        MediaPlayer m2 = new VideoPlayer("Tutorial.mp4");

        MediaPlayer m3 = new OnlineStreamingPlayer("Live Match");

        m1.play();

        m1.pause();

        m1.stop();

        m2.play();

        m2.pause();

        m2.stop();

        m3.play();

        m3.pause();

        m3.stop();

    }

}

