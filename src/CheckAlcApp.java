import java.util.Scanner;

public class CheckAlcApp {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		ServiceCheck drinkCheck = new ServiceCheck();
		
		String title = drinkCheck.showTitle();
		System.out.println(title);
		
		System.out.println("生まれた西暦を入力してください");
		int year = scanner.nextInt();
		
		int age = drinkCheck.ageCalc(year);
		System.out.println("今年" + age + "歳になります");
		
		System.out.println("本日、運転しているか回答してください");
		System.out.println("はい(Y)  または　いいえ(N)");
		String driver = scanner.nextLine();
		
		boolean AlcServer = drinkCheck.lastCheck(age, driver);
		
		if(AlcServer) {
			System.out.println("アルコール飲料を提供できます");
		} else {
			System.out.println("ソフトドリンクのみ提供できます");
		}
		
		scanner.close();
	}

}
