package ATM;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Random;

public class ATM {
    private ArrayList<Account> accounts = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);
    private Account loginAcc = new Account(); // 用来记住登录后的用户账户

    /** 启动ATM系统，展示欢迎页面*/
    public void start(){
        while(true){
            System.out.println("*****欢迎进入ATM系统*****");
            System.out.println("1.用户登录");
            System.out.println("2.用户开户");
            System.out.println("0.退出系统");
            System.out.println("请选择：");

            int command = sc.nextInt();

            switch(command){
                case 1:
                    login();
                    // 用户登录
                    break;
                case 2:
                    // 用户开户
                    createAccount();
                    break;
                case 0:
                    System.out.println("正在退出系统……");
                    return;
                default:
                    System.out.println("没有该操作");
                    break;

            }
        }
    }

    /** 完成用户开户操作*/
    private void createAccount(){
        System.out.println("*****系统开户操作*****");
        // 创建一个账户对象，用来封装用户信息
        Account acc = new Account();
        // 输入自己的开户信息，复制给账户对象
        System.out.println("请输入用户名：");
        String userName = sc.next();
        acc.setUserName(userName);

        while(true){
            System.out.println("请输入性别：");
            char sex = sc.next().charAt(0);
            if (sex == '男' || sex == '女'){
                acc.setSex(sex);
                break;
            }
            else{
                System.out.println("您输入的性别有误，只能是男或女，请重新输入");
            }
        }

        while(true){
            System.out.println("请输入密码：");
            String password1 = sc.next();
            System.out.println("请确认密码：");
            String password2 = sc.next();
            if(password1.equals(password2)) {
                acc.getPassword(password1);
                break;
            }else{
                System.out.println("两次输入的密码不一致，请重试");
            }
        }

        System.out.println("请输入您的取现额度：");
        double limit = sc.nextDouble();
        acc.setLimit(limit);

        // 为账户生成一个卡号
        acc.setCardID(createCardID());

        // 把账户对象存入账户集合中
        accounts.add(acc);

        System.out.println("恭喜您，" + acc.getUserName() + "开户成功，您的卡号是：" + acc.getCardID());
    }

    /** 返回一个8位数字的卡号且不能和已有卡号重复*/
    private String createCardID(){
        String cardID = "";
        Random r = new Random();
        while(true){
            for(int i = 0;i < 8;i ++){
                int data = r.nextInt(0,10);
                cardID += data;
            }
            // 查询当前卡号是否与已有卡号重复：根据卡号查找账户，查找不到即未重复
            Account acc = getAccountByCardID(cardID);
            if(acc == null){
                return cardID;
            }
        }
    }

    /** 完成用户的登录操作 */
    private void login(){
        System.out.println("*****用户登录*****");
        if(accounts.size() == 0){
            System.out.println("当前系统中没有用户。");
            return;
        }

        while(true){
            System.out.println("请输入您的卡号：");
            String cardID = sc.next();
            Account acc = getAccountByCardID(cardID);
            if(acc == null){
                System.out.println("您输入的卡号不存在，请重试");
            }
            else{
                while(true){
                    System.out.println("请输入您的密码：");
                    String password = sc.next();
                    if(acc.getPassword().equals(password)){
                        loginAcc = acc;
                        System.out.println("恭喜您" + acc.getUserName() + "登录成功，您的卡号是：" + acc.getCardID());
                        showUserCommand();
                        break;
                    }else{
                        System.out.println("您输入的密码不正确，请重试");
                    }
                }
            }
        }
    }

    /** 根据卡号查询账户对象并返回*/
    private Account getAccountByCardID(String cardID){
        // 遍历全部的账户对象
        for(int i = 0;i < accounts.size();i++){
            Account acc = accounts.get(i);
            // 判断acc的卡号是不是要找的卡号
            if(acc.getCardID().equals(cardID)){
                return acc;
            }
        }
        return null;
    }

    /** 展示用户操作界面*/
    private void showUserCommand(){
        while(true){
            System.out.println("***************");
            System.out.println(loginAcc.getUserName() + "，请选择您要进行的操作");
            System.out.println("1.查询账户");
            System.out.println("2.存款");
            System.out.println("3.取款");
            System.out.println("4.转账");
            System.out.println("5.密码修改");
            System.out.println("6.退出登录");
            System.out.println("7.注销当前账户");
            int command = sc.nextInt();
            switch(command) {
                case 1:
                    showLoginAccount();
                    // 查询账户
                    break;
                case 2:
                    // 存款
                    break;
                case 3:
                    // 取款
                    break;
                case 4:
                    // 转账
                    break;
                case 5:
                    // 修改密码
                    break;
                case 6:
                    // 退出登录
                    break;
                case 7:
                    // 注销当前账户
                    break;
                default:
                    System.out.println("不存在该操作。");
                    break;
            }
        }
    }

    /** 展示当前账户信息*/
    private void showLoginAccount(){
        System.out.println("*****用户信息*****");
        System.out.println("卡号：" + loginAcc.getCardID());
        System.out.println("用户名：" + loginAcc.getUserName());
        System.out.println("性别：" + loginAcc.getSex());
        System.out.println("余额：" + loginAcc.getMoney());
        System.out.println("取现额度：" + loginAcc.getLimit());
    }
}
