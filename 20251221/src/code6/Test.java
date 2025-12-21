package code6;

import java.util.Random;

class Role{
    private String name;
    private int blood;
    public Role(){}
    public Role(String name, int blood){
        this.name = name;
        this.blood = blood;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public int getBlood(){
        return blood;
    }
    public void setBlood(int blood){
        this.blood = blood;
    }
    public void attack(Role role){
        Random r = new Random();
        int hurt = r.nextInt(20)+1;
        int remainBlood = role.getBlood() - hurt < 0 ? 0 : role.getBlood() - hurt;
        role.setBlood(remainBlood);
        System.out.println(this.getName() + "举起拳头打了" + role.getName() + "一下，造成了" + hurt + "点伤害，" + role.getName() + "还剩下" + remainBlood + "点血");
    }
}

public class Test {
        public static void main(String[] args){
        Role r1 = new Role("乔峰",100);
        Role r2 = new Role("鸠摩智",100);
        while(true) {
            r1.attack(r2);
            if(r2.getBlood() == 0){
                System.out.println(r1.getName() + "K.O了" + r2.getName());
                break;
            }
            r2.attack(r1);
            if(r1.getBlood() == 0){
                System.out.println(r2.getName() + "K.O了" + r1.getName());
                break;
            }
        }
    }
}
