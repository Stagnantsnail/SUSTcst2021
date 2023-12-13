package team.team7;
import robocode.*;
//import java.awt.Color;

// API help : https://robocode.sourceforge.io/docs/robocode/robocode/Robot.html

/**
 * GX244 - a robot by (your name here)
 */
import robocode.*;
import static robocode.util.Utils.normalRelativeAngleDegrees;
import java.awt.*;


public class GX244 extends AdvancedRobot {
	boolean movingForward; // 当setAhead被调用时设置为true，setBack被调用时设置为false
	boolean inWall;

	public void run() {
		// Set colors
		setBodyColor(new Color(221, 175, 19));
		setGunColor(new Color(11,77,113));
		setRadarColor(new Color(99,228,199));
		setBulletColor(new Color(255,238,0));
		setScanColor(new Color(255,241,46));
		
		// 机器人的每个部分都能自由移动
		setAdjustRadarForRobotTurn(true);
		setAdjustGunForRobotTurn(true);
		setAdjustRadarForGunTurn(true);
		
		// 检查机器人是否距离墙壁小于50
		if (getX() <= 50 || getY() <= 50 || getBattleFieldWidth() - getX() <= 50 || getBattleFieldHeight() - getY() <= 50) {
				inWall = true;
			} else {
			inWall = false;
		}
		
		setAhead(40000); // 继续知道执行下一条命令
		setTurnRadarRight(360); // 扫描，直到找到第一个敌人
		movingForward = true;
		
		while (true) {
			/**
 			* 检查是否靠近墙体，并检查是否注意到
			* 如果已经注意到了，什么也不要做
			* 如果还没注意到，设置inWall为真
 			*/
			if (getX() > 50 && getY() > 50 && getBattleFieldWidth() - getX() > 50 && getBattleFieldHeight() - getY() > 50 && inWall == true) {
				inWall = false;
			}
			if (getX() <= 50 || getY() <= 50 || getBattleFieldWidth() - getX() <= 50 || getBattleFieldHeight() - getY() <= 50 ) {
				if ( inWall == false){
					reverseDirection();
					inWall = true;
				}
			}

			// 如果雷达停止转动，扫描整个区域直到我们发现新的敌人
			if (getRadarTurnRemaining() == 0.0){
			setTurnRadarRight(360);
			}
			
			execute();
			
		}
	}
	

	public void onHitWall(HitWallEvent e) {
		// 反弹
		reverseDirection();
	}


	public void reverseDirection() {
		if (movingForward) {
			setBack(40000);
			movingForward = false;
		} else {
			setAhead(40000);
			movingForward = true;
		}
	}

	
	public void onScannedRobot(ScannedRobotEvent e) {
		// 计算机器人的准确位置
		double absoluteBearing = getHeading() + e.getBearing();
		double bearingFromGun = normalRelativeAngleDegrees(absoluteBearing - getGunHeading());
		double bearingFromRadar = normalRelativeAngleDegrees(absoluteBearing - getRadarHeading());
		
		//盘旋在我们的敌人周围。90度将环绕它(始终平行)
		//80和100让我们每转一圈都更近一点
		if (movingForward){
			setTurnRight(normalRelativeAngleDegrees(e.getBearing() + 80));
		} else {
			setTurnRight(normalRelativeAngleDegrees(e.getBearing() + 100));
		}
		

		// 如果距离够近，开火
		if (Math.abs(bearingFromGun) <= 4) {
			setTurnGunRight(bearingFromGun); 
			setTurnRadarRight(bearingFromRadar); // 保持雷达对准敌人

			
			// 离机器人越近，子弹越大
			// 瞄准越精确，子弹越大
			if (getGunHeat() == 0 && getEnergy() > .2) {
				fire(Math.min(4.5 - Math.abs(bearingFromGun) / 2 - e.getDistance() / 250, getEnergy() - .1));
			} 
		} //否则就把枪设置成旋转方向
		else {
			setTurnGunRight(bearingFromGun);
			setTurnRadarRight(bearingFromRadar);
		}
		//如果我们看到一个机器人，生成另一个扫描事件
		//我们只需要调用这个如果雷达
		//没有旋转，否则，将自动调用scan
		if (bearingFromGun == 0) {
			scan();
		}
	}		

	public void onHitRobot(HitRobotEvent e) {
		if (e.isMyFault()) {
			reverseDirection();
		}
	}
}