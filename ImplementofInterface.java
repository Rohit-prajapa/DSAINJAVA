class phone{
    public void call(){
        System.out.println("phone call");
    }
    public void sms(){
        System.out.println("ony we can sms");
    }
}
interface ICamera{
    void click();
    void record();
}

interface IMusicPlayer{
    void play();
    void paluse();
    void stop();
}

class smartphone extends phone implements ICamera,IMusicPlayer{
    
    public void videocall(){
        System.out.println("smart phone video calling :");
    }

    public void click(){
        System.out.println("click photo");
    }

    public void record(){
        System.out.println("only for recording: ");
    }

    public void play(){
        System.out.println("play the music");
    }
    public void paluse(){
        System.out.println("pause the music ");
    }

    public void stop(){
        System.out.println("stop the music ");
    }

}


public class ImplementofInterface {
    public static void main(String[] args) {
        smartphone s= new smartphone();
        s.call();
        s.click();
        s.paluse();
        s.play();
        s.record();
        s.sms();
        s.stop();
        s.videocall();
    }
}
