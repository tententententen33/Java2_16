
public class bmiCalc {
	double sintyou;
	double taijyu;
	double bmi(double sin,double tai) {
		double BMI = tai / (sin * sin);
		return BMI;
	}
	void BMIC (double d) {
		System.out.printf("あなたのBMIは%.2fです%n",d);
		if(d <= 18.5) {
			System.out.println("あなたのBMIはやせ型です");
		}else if(d <= 25) {
			System.out.println("あなたのBMIは普通です");
		}else {
			System.out.println("あなたのBMIは肥満です");
		}
	}
}
