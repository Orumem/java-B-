// JAVA 프로그래밍 - https://codereading101.github.io/JAVA/
// 소스파일 - https://github.com/CodeReading101/JAVA/blob/main/src/move/ObjectByKey.java

package B_team_project;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

// 방향키로 이동하는 객체
public class B_inputKey extends KeyAdapter
{
	private Image image;
	protected int x, y, directionX, directionY, direction; //x,y= 플레이어 위치
	protected int minX, minY, maxX, maxY, IMGSIZE = 30;
	public static final int LEFT = -1, RIGHT = 1, UP = -1, DOWN = 1, STOP = 0;
	protected B_main main ; //B_main 클래스 변수
	protected B_game game = null ; //B_game 클래스 변수
	
	protected void where_Bmain(B_main main) {
		this.main = main; // 우리 B_main 위치 알려주는거.
	}
	protected void where_Bgame(B_game game) {
		this.game = game; // B_game 위치 알려주는거.
	}
	
	// 초기화: 이미지, 현재 위치, 이동 허용 범위, 이동 방향을 설정
	public B_inputKey( String image, int x, int y, int minX, int minY, int maxX, int maxY ) {
		this.image = new ImageIcon( image ).getImage();
		this.x = x;
		this.y = y;
		this.minX = minX;
		this.minY = minY;
		this.maxX = maxX;
		this.maxY = maxY;
		this.directionX = STOP;
		this.directionY = STOP;
	}

	// 키를 누르면 상하좌우 이동방향 설정
	@Override
	public void keyPressed( KeyEvent event ) {
		switch( event.getKeyCode() ) {
        case KeyEvent.VK_ESCAPE:
            System.exit(0);
            break;
        case KeyEvent.VK_LEFT: case 'A': case 'a':
        	if(directionY!=0)break;
            directionX = LEFT;
            break;
        case KeyEvent.VK_RIGHT: case 'D': case 'd':
        	if(directionY!=0)break;
            directionX = RIGHT;
            break;
        case KeyEvent.VK_UP: case 'W': case 'w':
        	if(directionX!=0)break;
            directionY = UP;
            break;
        case KeyEvent.VK_DOWN: case 'S': case 's':
        	if(directionX!=0)break;
            directionY = DOWN;
            break;
        case KeyEvent.VK_SPACE: // 스페이스바 명령어임
        	if(main.level_state == -2 ||main.level_state == 1) { //클리어 or 스토리를 다 봤으면 다음 레벨 넘김 상태로 바꿈.
                if(main.panel == null)
                main.level_state = 2;
        	}
            else  if(main.level_state == -1) // 메인화면에서 스토리 화면으로 넘어가게 해줌
        		main.level_state = -2;
			if(game != null) // 게임 진행중일 때 누르면 강제로 게임오버시킴
				game.moving_count=0;
		}
			
	}

	// 키를 해제하면 이동방향 해제
	@Override
	public void keyReleased( KeyEvent event ) {
		switch( event.getKeyCode() ) {
		case KeyEvent.VK_LEFT: case 'A': case 'a':
		case KeyEvent.VK_RIGHT: case 'D': case 'd':
			directionX = STOP;
			break;
		case KeyEvent.VK_UP: case 'W': case 'w':
		case KeyEvent.VK_DOWN: case 'S': case 's':
			directionY = STOP;
			break;
		}
	}

	// 이동 허용 범위내에서만 객체 이동
	public void move() {
		move( directionX, directionY );
	}
	public void move( int directionX, int directionY) { // 캐릭터가 움직이고 맵 밖으로 안 나게 해주는거임

        this.x += directionX;
        this.y += directionY;
        this.x = ( this.x <= minX ) ? minX : this.x;
        this.y = ( this.y <= minY ) ? minY : this.y;
        this.x = ( this.x >= maxX ) ? maxX : this.x;
        this.y = ( this.y >= maxY ) ? maxY : this.y;

    }	
	
	// 현재 위치에 객체를 출력
	public void paint( Graphics g ) { // 얘 근데 차피 오버라이딩 당해서 내용 없어지긴함
		g.drawImage( image, x, y, IMGSIZE, IMGSIZE, null );
	}

	public int directionX() {
		return directionX;
	}

	public int directionY() {
		return directionY;
	}

	public int backgroundWidth(){
		return maxX;
	}

	public int backgroundHeight(){
		return maxY;
	}
}


