import java.util.Scanner;
public class BmiApp {
	public static void main(String[] args) {
		bmiCalc bc = new bmiCalc();
		Scanner sc = new Scanner(System.in);
		System.out.println("あなたの身長を入力してください(単位:m)");
		double sin = Double.parseDouble(sc.nextLine());
		System.out.println("あなたの体重を入力してください(単位:kg)");
		double tai = Double.parseDouble(sc.nextLine());
		double bmiData = bc.bmi(sin, tai);
		bc.BMIC(bmiData);
		sc.close();
	}
}
