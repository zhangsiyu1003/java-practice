package code8;

interface DadLikeDo{
    public void ride();
    public void basketball();
}

interface MomLikeDo{
    public void sing();
    public void dance();
}

public class SonLikeDo implements DadLikeDo, MomLikeDo{
    @Override
    public void ride(){
        System.out.println("儿子喜欢骑车");
    }
    @Override
    public void basketball(){
        System.out.println("儿子喜欢打篮球");
    }
    @Override
    public void sing(){
        System.out.println("儿子喜欢唱歌");
    }
    @Override
    public void dance(){
        System.out.println("儿子喜欢跳舞");
    }
    public static void main(String[] args){
        SonLikeDo s = new SonLikeDo();
        s.ride();
        s.basketball();
        s.sing();
        s.dance();
    }
}
