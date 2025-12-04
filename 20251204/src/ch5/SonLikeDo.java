package ch5;

interface DadLikeDo {
	void ride();
	void basketball();
}

interface MomLikeDo {
	void sing();
	void dance();
}

public class SonLikeDo implements DadLikeDo,MomLikeDo {
	@Override
	public void ride(){
		System.out.println("¶ù×ÓÏ²»¶Æï³µ");
	}
	
	@Override
	public void basketball(){
		System.out.println("¶ù×ÓÏ²»¶´òÀºÇò");
	}
	
	@Override
	public void sing(){
		System.out.println("¶ù×ÓÏ²»¶³ª¸è");
	}
	
	@Override
	public void dance(){
		System.out.println("¶ù×ÓÏ²»¶ÌøÎè");
	}
	
	public static void main(String[] args){
		SonLikeDo s = new SonLikeDo();
		s.ride();
		s.basketball();
		s.sing();
		s.dance();
	}
}
