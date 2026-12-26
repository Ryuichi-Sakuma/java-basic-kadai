package kadai_015;

public class Car_Chapter15 {
    private int gear = 1;
    private int speed = 10;


    //ギアの値により速度を変える
    public void changeGear(int changeGear) {      
    	int oldGear = gear;      // 変更前のギアを一旦退避させておく
    	gear = changeGear;
    	switch (gear) {
        case 1:
            speed = 10;
            break;
        case 2:
            speed = 20;
            break;
        case 3:
            speed = 30;
            break;
        case 4:
            speed = 40;
            break;
        case 5:
            speed = 50;
            break;
        default:
            speed = 10;
            break;
    	}
    	// ギアチェンジのメッセージを表示
        System.out.println("ギア" + oldGear + "から" + gear + "に切り替えました");
    }
 // ギアチェンジ後の速度を表示する
    public void run() {
         System.out.println("速度は時速" + speed + "kmです。");
    }    

}
