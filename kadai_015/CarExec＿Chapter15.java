package kadai_015;

public class CarExec＿Chapter15 {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
	      Car_Chapter15 car = new Car_Chapter15();

	        // 初期状態で走行（ギア1、速度10km）
	        car.run();

	        // ギアを3に変更して走行
	        car.changeGear(3);
	        car.run();

	        // ギアを5に変更して走行
	        car.changeGear(5);
	        car.run();

	        // 範囲外のギア（例：6）に変更して走行
	        car.changeGear(6);
	        car.run();
	}
}
