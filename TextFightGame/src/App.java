//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。


import ui.FightingGame;
import ui.Login;

public class App {
    public static void main(String[] args) {
       Login l=new Login();
        l.start();
        FightingGame fg=new FightingGame();
        fg.gameStart("zhansan");
    }
}