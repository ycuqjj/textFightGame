package ui;

import Domain.EnemyCharacter;
import Domain.HeroCharacter;

import javax.imageio.plugins.tiff.GeoTIFFTagSet;
import java.util.ArrayList;
import java.util.IllegalFormatCodePointException;
import java.util.Random;
import java.util.Scanner;
import java.util.concurrent.LinkedBlockingQueue;

public class FightingGame {
    public void gameStart(String username) {
        System.out.println("--------------------------");
        System.out.println(username + "欢迎来到文字格斗游戏");
        HeroCharacter hc = new HeroCharacter();
        HeroCharacter player = creatPlayerCharacter(username);
        System.out.println("角色创建成功！");
        player.show();

        player.showSkill(player.skillList);
        ArrayList<EnemyCharacter> enemyList = new ArrayList<>();

        enemyList.add(new EnemyCharacter("初级战士", 80, 15, 10, "猛击"));
        enemyList.add(new EnemyCharacter("敏捷刺客", 60, 20, 5, "快速攻击"));
        enemyList.add(new EnemyCharacter("重装坦克", 120, 10, 20, "防御姿态"));
        enemyList.add(new EnemyCharacter("神秘法师", 90, 15, 15, "火球术"));

        int count = 1;
        int wins = 0;
        while (player.isAlive()) {


            if (wins != 0) {
                for (int i = 0; i < enemyList.size(); i++) {
                    EnemyCharacter c = enemyList.get(i);
                    c.maxHP += 10;
                    c.HP = c.maxHP;
                    c.attack += 3;
                    c.defense += 2;
                    c.defending = false;
                }
            }
            Random r = new Random();
            int index = r.nextInt(enemyList.size());
            EnemyCharacter enemy = enemyList.get(index);
            System.out.println(enemy.show());
            //战斗开始
            System.out.println("--------------------------------------");
            System.out.println("第" + count + "场战斗开始！对手：" + enemy.name);
            //第几回合
            int round = 1;
            while (player.isAlive()) {
                System.out.println("--------------");
                System.out.println(getHealthBar(player.name, player.HP, player.maxHP));
                System.out.println("第" + round + "回合开始！对手：");
                //打印血条

                System.out.println(getHealthBar(enemy.name, enemy.HP, enemy.maxHP));
                playerTurn(player, enemy);

                if (!enemy.isAlive()) {
                    System.out.println("恭喜您击败了" + enemy.name);
                    wins++;
                    break;
                }
                enemyTurn(enemy, player);
                if(!player.isAlive()){
                    System.out.println("你被"+enemy.name+"击败了");
                    break;
                }

                    round++;
                    wins++;


            }
            if (!player.isAlive()){
                break;
            }
            count++;
            player.HP+=20;
            player.HP=player.HP>player.maxHP?player.maxHP: player.HP;
            if(wins%3==0){
                player.attack+=10;
                player.defense+=5;
                player.maxHP+=20;
                player.HP+=20;
            }
        }
        System.out.println("游戏结束，感谢游玩");

    }

    //敌人回合
    private void enemyTurn(EnemyCharacter enemy, HeroCharacter player) {
        System.out.println("=====" + enemy.name + "的回合==");
        String action;
        Random r = new Random();
        int num = r.nextInt(10);
        if (num >= 5) {
            action = enemy.skill;
            System.out.println(enemy.skill);
        } else {
            action = "普通攻击";
        }
        switch (action) {
            case "普通攻击":
                System.out.println("敌人采取了普通攻击");
                int damage1 = calculateDamage(enemy.attack, player.defense);
                System.out.println(enemy.name + "对你使用了普通攻击" + "造成了" + damage1 + "点伤害！");
                player.takeDamage(damage1);
                break;
            case "猛击":
                System.out.println("敌人采取了猛击");
                int damage2 = calculateDamage((int) (enemy.attack * 1.5), player.defense);
                System.out.println(enemy.name + "对你使用了猛击" + "造成了" + damage2 + "点伤害！");
                player.takeDamage(damage2);
                break;
            case "快速攻击":
                System.out.println("敌人采取了快速攻击");
                int damage3 = 0;
                for (int i = 0; i < 2; i++) {
                    int temp = calculateDamage(enemy.attack / 2, player.defense);
                    damage3 += temp;

                }
                System.out.println(enemy.name + "对你使用了快速攻击" + "造成了" + damage3 + "点伤害！");
                player.takeDamage(damage3);
                break;
            case "防御姿态":
                System.out.println("敌人采取了防御姿态");
                enemy.defending = true;
                System.out.println(enemy.name + "摆出了防御姿态");
                break;

            case "火球术":
                System.out.println("敌人采取了火球术");

                int damage4 = calculateDamage((int) (enemy.attack * 1.8), player.defense);
                System.out.println(enemy.name + "对你使用了火球术造成了" + damage4 + "点伤害！");
                player.takeDamage(damage4);
                break;


        }
    }


    public String getHealthBar(String name, int HP, int maxHP) {
        StringBuilder sb = new StringBuilder();
        int barLength = 20;
        int filled = (int) ((HP * 1.0 / maxHP) * barLength);
        sb.append(name);
        sb.append("[");
        for (int i = 0; i < barLength; i++) {
            if (i < filled) {
                sb.append("-");
            } else {
                sb.append(" ");
            }
        }
        sb.append("]");
        sb.append(" ").append(HP).append("/").append(maxHP).append(" HP");
        return sb.toString();
    }


    public HeroCharacter creatPlayerCharacter(String username) {
        System.out.println("创建您的角色：");
        System.out.println("您的角色名为：" + username);
        int point = 20;

        HeroCharacter hc = new HeroCharacter();
        System.out.println("请分配属性点：（共20点）");
        System.out.println(" 1.生命力（每点+10点HP）");
        System.out.println(" 2.攻击力（每点+2点ATK）");
        System.out.println(" 3.防御力（每点+1点DEF）");

        Scanner sc = new Scanner(System.in);
        String[] attributes = {"生命力", "攻击力", "防御力"};
        int[] values = new int[3];

        for (int i = 0; i < attributes.length; i++) {
            System.out.println("分配点数到" + attributes[i] + "【剩余点数：" + point + "】:");
            if (!checkPoint(point)) {
                System.out.println("剩余点数为0，已跳过分配" + attributes[i] + "点数");
                values[i] = 0;
                continue;
            }

            int input = sc.nextInt();
            if (input < 0) {
                System.out.println("请输入正确的点数");
                continue;
            } else if (input > point) {
                System.out.println("要求的点数大于剩余点数，剩余点数已全部分配给" + attributes[i]);
                input = point;
                point = 0;
                break;
            } else point -= input;
            values[i] = input;
        }
        HeroCharacter player = new HeroCharacter(username, 100 + values[0] * 10, 10 + values[1] * 2, values[2]);
        player.skillList.add("普通攻击");
        player.skillList.add("强力一击");
        player.skillList.add("生命汲取");


        return player;
    }

    public boolean checkPoint(int point) {
        return point > 0;
    }

    public void playerTurn(HeroCharacter player, EnemyCharacter enemy) {
        System.out.println("你的回合：");
        player.showSkill(player.skillList);
        System.out.println("请选择您的技能");
        Scanner sc = new Scanner(System.in);
        String choose = sc.next();
        switch (choose) {
            default:
                System.out.println("没有这个操作，默认普通攻击");

            case "1":
                System.out.println("您选择了普通攻击");
                int damage1 = calculateDamage(player.attack, enemy.defense);
                System.out.println("你对 " + enemy.name + "造成了" + damage1 + "点伤害！");
                enemy.takeDamage(damage1);
                break;

            case "2":
                System.out.println("您选择了强力一击");
                if (player.HP > 10) {
                    player.takeDamage(10);
                    int damage2 = calculateDamage((int) (player.attack * 1.8), enemy.defense);
                    enemy.takeDamage(damage2);
                    System.out.println("消耗了 10点HP," + "你对 " + enemy.name + "造成了" + damage2 + "点伤害！");
                } else {
                    System.out.println("体力不足，攻击失败");
                }

                break;

            case "3":
                System.out.println("您选择了生命汲取");
                if (player.HP > 10) {
                    player.takeDamage(10);
                    Random r = new Random();
               int healHP=r.nextInt(21);
                    player.heal(healHP);

                    System.out.println("消耗了 10点HP," + "你使用了生命汲取回复了" +healHP+  "点生命！");
                } else {
                    System.out.println("体力不足，回复失败~");
                }
                 break;


        }

    }

    public int calculateDamage(int attack, int defense) {
        int i = attack - defense;
        return attack - defense > 0 ? i : 1;
    }


}
