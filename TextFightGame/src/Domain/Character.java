package Domain;

import java.util.ArrayList;
import java.util.Random;

public abstract class Character {
    public String name;
    public int HP;
    public int maxHP;
    public int attack;
    public int defense;

    public Character() {
    }

    public Character(String name, int HP, int attack, int defense) {
        this.name = name;
        this.HP = HP;
        this.maxHP = HP;
        this.attack = attack;
        this.defense = defense;
    }

    //    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public int getHP() {
//        return HP;
//    }
//
//    public void setHP(int HP) {
//        this.HP = HP;
//    }
//
//    public int getMaxHP() {
//        return maxHP;
//    }
//
//    public void setMaxHP(int maxHP) {
//        this.maxHP = maxHP;
//    }
//
//    public int getAttack() {
//        return attack;
//    }
//
//    public void setAttack(int attack) {
//        this.attack = attack;
//    }
//
//    public int getDefense() {
//        return defense;
//    }
//
//    public void setDefense(int defense) {
//        this.defense = defense;
//    }
//
    public boolean isAlive() {
        return HP > 0;
    }

    public void heal(int amount) {
        HP += -10;
        HP += amount;
        HP = Math.min(HP, maxHP);
    }

    public void takeDamage(int damage) {
        HP -= damage;
        if (HP < 0) {
            HP = 0;
        }
    }

    public String show() {
        return name + "[当前生命：" + HP + "，攻击：" + attack + "，防御：" + defense + "]";
    }
    public void showSkill(ArrayList<String> skill){
        System.out.print("拥有的技能：");
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<skill.size();i++){
            sb.append((i+1)).append(".");
            sb.append(skill.get(i));
            if(i!=skill.size()-1) {
                sb.append(", ");
            }
        }

        System.out.println(sb);
    }
}
