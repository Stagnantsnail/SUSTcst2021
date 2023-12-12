import java.util.Scanner;

public class run {
	public static void main(String[] args) {
		try (Scanner input = new Scanner(System.in)) {
			String choice = "1";
			ScoreList studentScoreList = new ScoreList();
			System.out.println("**********学生成绩管理系统********");
			while (choice.equals("0") == false) {
				System.out.println("1.查看学生成绩单");
				System.out.println("2.添加学生成绩记录");
				System.out.println("3.修改学生信息");
				System.out.println("4.删除学生信息");
				System.out.println("5.成绩排序后输出");
				System.out.println("0.退出程序");
				System.out.print("请输入你的选择项 ");
				choice = input.next();
				switch (choice) {
					case "0":
						System.out.println("谢谢您的使用，欢迎下次光临！\n" + "**********按任意键结束程序**********");
						break;

					case "1":
						studentScoreList.transcript();
						System.out.println("请问您还需要什么服务？\n");
						break;

					case "2":
						int i = 1;
						do {
							studentScoreList.add();
							System.out.println("\n是否继续添加？" + "\n" + "0.否" + "\n" + "1.是");
							i = input.nextInt();
						} while (i == 1);
						System.out.println("请问您还需要什么服务？\n");
						break;

					case "3": 
						studentScoreList.recompose();
						System.out.println("请问您还需要什么服务？\n");
						break;
					
					case "4":
						studentScoreList.delete();
						System.out.println("请问您还需要什么服务？\n");
						break;
					

					case "5":
			    	studentScoreList.sort();
			    	studentScoreList.transcript();
			    	System.out.println("请问您还需要什么服务？\n");
			    	break;

					default:
						System.out.println("请重新输入！");
						break;
				}
		}
	}
}
}
