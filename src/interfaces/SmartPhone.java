package interfaces;

public class SmartPhone implements Camera, MusicPlayer {
    @Override
    public void clickPhoto() {
        System.out.println("Smart Phone Clicked Photo");
    }

    @Override
    public void playMusic() {
        System.out.println("Smart Phone Played Music");
    }
}
