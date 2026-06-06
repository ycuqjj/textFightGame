package ui;

import Domain.Users;

import java.sql.Array;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Login {
    public void start() {
        System.out.println("______________________");
        System.out.println("__欢迎来到文字版格斗游戏__");
        System.out.println("______________________");
        ArrayList<Users> list = new ArrayList<Users>();
        while (true) {
            System.out.println("请选择：");
            System.out.println("1.登录");
            System.out.println("2.注册");
            System.out.println("3.退出");
            Scanner sc = new Scanner(System.in);
            int choose = sc.nextInt();

            switch (choose) {
                case 1 -> login(list);
                case 2 -> register(list);
                case 3 -> System.exit(0);

            }

        }
    }

    public void login(ArrayList<Users> list) {

        Scanner sc = new Scanner(System.in);


        System.out.println("请输入用户名：");
        String username = sc.next();
        if (!contains(list, username)) {
            System.out.println("当前用户名不存在");
            return;
        }
        int index = findIndex(username, list);
        Users u = list.get(index);
        if (!u.getState()) {
            System.out.println("该账户已被锁定，请联系客服");
            return;
        }
        for (int i = 0; i < 3; i++) {
            System.out.println("请输入密码：");
            String passWord = sc.next();
            while (true) {
                System.out.println("请输入验证码：");

                String rightCode = getCode();
                System.out.println(rightCode);
                String code = sc.next();

                if (code.equalsIgnoreCase(rightCode)) {
                    System.out.println("验证码输入正确");
                    break;

                } else {
                    System.out.println("验证码输入错误，请重新输入：");
                    continue;
                }
            }

            String rightPassword = u.getPassword();
            if (!passWord.equals(rightPassword)) {
                System.out.println("密码输入有误，你还有" + (2 - i) + "次机会");
                if(i==2){
                    System.out.println("该账户已被锁定，请重新注册或联系客服");
                    u.setState(false);
                    return;
                }
                continue;
            } else {
                System.out.println("登录成功，游戏启动！");
                FightingGame fg=new FightingGame();
                fg.gameStart(username);

                break;
            }
            }
        }


    public void register(ArrayList<Users> list) {
        Users users = new Users();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("请输入用户名：");
            String username = sc.next();
            if (!checkLen(username, 3, 16)) {
                System.out.println("用户名的长度有要求，必须为3-16为之间");
                continue;
            }
            if (!checkUsername(username)) {
                System.out.println("用户名输入有误，必须为字母和数字组合");
                continue;
            }
            if (contains(list, username)) {
                System.out.println("已有角色，请重新创建；");
                continue;
            }
            users.setUsername(username);
            break;
        }
        while (true) {
            System.out.println("请输入密码：");
            String password = sc.next();
            if (!checkLen(password, 3, 8)) {
                System.out.println("你输入的密码长度不满足要求，需为3-8位，请重新输入；");
                continue;
            }
            if (!checkPassword(password)) {
                System.out.println("输入的密码有误，需为数字与字母组合；");
                continue;
            }
            System.out.println("请再次输入密码：");
            String password1 = sc.next();
            if (!password.equals(password1)) {
                System.out.println("俩次输入的密码不一致，请重新输入；");
                continue;
            }
            users.setPassword(password);
            break;
        }

        System.out.println("注册成功");
        list.add(users);
    }

    public int[] getCount(String userInfo) {
        int numberCount = 0;
        int charCount = 0;
        int otherCount = 0;
        for (int i = 0; i < userInfo.length(); i++) {
            char c = userInfo.charAt(i);
            if (c >= '0' && c <= '9') {
                numberCount++;
            } else if (c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z') {
                charCount++;
            } else otherCount++;
        }
        return new int[]{numberCount, charCount, otherCount};
    }


    public boolean checkLen(String s, int minLen, int maxLen) {
        return s.length() <= maxLen && s.length() >= minLen;
    }

    //检查用户名是否正确；
    public boolean checkUsername(String username) {
        int[] arr = getCount(username);

        return arr[1] != 0 && arr[2] == 0;
    }

    public boolean checkPassword(String password) {
        int[] arr = getCount(password);
        return arr[1] != 0 && arr[2] == 0 && arr[0] != 0;
    }

    //检查是否有此用户；
    public boolean contains(ArrayList<Users> list, String username) {
        for(int i=0;i< list.size();i++){
            if(list.get(i).getUsername().equals(username)){
                return true;
            }
        }
        return false;
    }


    public static String getCode() {
        ArrayList<Character> list = new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            list.add((char) ('a' + i));
            list.add((char) ('A' + i));

        }
        Random r = new Random();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 4; i++) {
            sb.append(list.get(r.nextInt(list.size())));
        }
        sb.append(r.nextInt(10));
        char[] arr = sb.toString().toCharArray();
        for (int i = 0; i < 5; i++) {
            char temp;
            int t = r.nextInt(5);
            temp = arr[i];
            arr[i] = arr[t];
            arr[t] = temp;

        }

        String code = new String(arr);

        return code;
    }

    public int findIndex(String username, ArrayList<Users> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getUsername().equals(username)) {
                return i;
            }
        }
        return -1;
    }
}

