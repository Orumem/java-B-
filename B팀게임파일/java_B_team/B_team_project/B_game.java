// JAVA 프로그래밍 - https://codereading101.github.io/JAVA/
// 소스파일 - https://github.com/CodeReading101/JAVA/blob/main/src/move/TopViewObject.java

package B_team_project;

import java.awt.*;
import javax.swing.*;

// 탑 뷰 캐릭터
public class B_game extends B_inputKey
{
	protected int[][] map;
	protected Image[] image;
	protected final int PATH = 0, WALL = 1, CHARACTER = 2, OBJECT = 3, GOAL = 4;
	protected int moving_count = 3;
	protected int[][] save_map;
	protected int[] save_information = new int[3];
	protected B_main main;
	protected String font = "빈값";


	public B_game( int[][] map, int x, int y, final String imagePath , int counting,B_main main) {
		super( imagePath+"character.png", x, y, 0, 0, map[0].length-1, map.length-1 );
		this.main = main;
		moving_count = counting ;
		this.map = map;
		
		//클리어 실패시 돌아갈 원래 맵 상태 저장
		this.save_map = new int[map.length][map[0].length];
		for (int i = 0; i < map.length; i++) {
		    for (int j = 0; j < map[1].length; j++) {
		        save_map[i][j] = this.map[i][j];
		    }
		}
		
		this.save_information = new int []{x,y,counting}; // 맨 처음 값 저장하는거
		this.image = new Image[5];
		this.image[PATH     ] = new ImageIcon( imagePath + "path.jpg" ).getImage();
		this.image[WALL     ] = new ImageIcon( imagePath + "background.png" ).getImage();
		this.image[CHARACTER] = new ImageIcon( imagePath + "pplayer.jpg" ).getImage();
		this.image[OBJECT] = new ImageIcon( imagePath + "object.jpg" ).getImage();
		this.image[GOAL] = new ImageIcon( imagePath + "cat.png" ).getImage();
	}
	
	// 벽이 아니면 캐릭터 이동
	@Override
	public void move( int directionX, int directionY) {
		if( (map[y+directionY][x+directionX] != WALL)) {
			if((map[y+directionY][x+directionX] == OBJECT) && (map[y+directionY*2][x+directionX*2] == PATH)) {
				map[y+directionY*2][x+directionX*2] = OBJECT;
				map[y+directionY][x+directionX] = PATH;
				super.move( directionX, directionY );
				if(directionX != 0 || directionY !=0)
					moving_count--;
				
			}
			if(map[y+directionY][x+directionX] != OBJECT) {
				super.move( directionX, directionY); //super 적어서 부모메서드로 갈 수 있는거임. super <-이거 핵심
				if(directionX != 0 || directionY !=0)
					moving_count--;
			}
			if(map[y][x] == GOAL && moving_count>=0) { // 클리어 하면 무빙카운트값 키워서 맵 상태 if문에 걸리게 함
				if(directionX != 0 || directionY !=0)moving_count = 20070409; // 이 값은 이스터에그임. 내 생일임.
				
			}
		}
	}

	// 캐릭터와 전체 맵을 출력
	@Override
	public void paint( Graphics g ){
		for( int y = 0; y <= map.length; y++ ){
			for( int x = 0; x <= map[0].length; x++ ){
				int index = WALL;
				if ( ( this.x == x ) && ( this.y == y ) ) // 현재 플레이어 위치
					index = CHARACTER;
				else if ( ( minX <= x ) && ( x <= maxX ) && ( minY <= y ) && ( y <= maxY ) )
					index = map[y][x];
				g.drawImage( image[index], x*IMGSIZE, y*IMGSIZE, IMGSIZE, IMGSIZE, null ); // 맵 출력
			}
		}
		
		// 게임 진행 현황에 맞춰서 폰트 출력해주는거임.
		g.setFont(new java.awt.Font("맑은 고딕", java.awt.Font.BOLD, 40));// 폰트, 스타일, 크기 지정
		if(moving_count >0 && moving_count < 20070400) { // 게임 진행
			g.setColor(java.awt.Color.BLACK); // 글자 색상 지정 
	    	g.drawString("남은 횟수 : "+moving_count, map.length*IMGSIZE/3, 40); // 텍스트 위치랑 폰트 내용 설정
		}
		else if(moving_count==0) { // 게임오버
			g.setColor(java.awt.Color.RED); 
    		g.drawString("게임 오버", map.length*IMGSIZE/3, 40); 
		}
		else if(moving_count>=20070400) { // 클리어
    		main.level_state=1;
    		if(main.level == 6)main.level_state = -3;
		}
		else { // 게임오버 후 처음으로 돌아가기
			for (int i = 0; i < map.length; i++) {
			    for (int j = 0; j < map[1].length; j++) {
			        map[i][j] = save_map[i][j];
			    }
			}
			x = save_information[0];
			y = save_information[1];
			moving_count = save_information[2];
		}
	}

	@Override
	public int backgroundWidth(){
		return IMGSIZE * ( map[0].length );
	}
	@Override
	public int backgroundHeight(){
		return IMGSIZE * ( map.length );
	}
}


