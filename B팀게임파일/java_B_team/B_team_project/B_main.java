// JAVA 프로그래밍 - https://codereading101.github.io/JAVA/
// 소스파일 - https://github.com/CodeReading101/JAVA/blob/main/Chapter15/TopViewGameMain.java
package B_team_project;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.*;

import javax.swing.*;

public class B_main
{
	final String imagePath = "D:\\.상명대\\1-2\\자바\\java_B_team\\image\\";
	B_Panel panel = null;
	protected int level = 0, hight = 50;// 50이란 값은 걍 아무값 넣은거. 값엔 의미없음.
	protected int level_state = -1; // 0 = 게임 진행중 , 1 = 클리어 상태 , 2 = 다음 레벨 넘김 상태, -1 = 게임 시작, -2 = 스토리
	protected JPanel backgroundPanel;
	protected B_inputKey character;
	
	
	protected void level() {
		
		// 0=길, 1=벽, 3=돌, 4=도작치
		int[][] map_1 = { { 1,1,1,1,1,1,1,1,1,1,1 },// SSDSD WWDDS DSDDW D
						{ 1,0,1,0,0,3,1,0,0,1,1 },
						{ 1,0,3,0,3,0,0,3,0,0,1 },
						{ 1,3,0,3,0,3,3,0,3,4,1 },
						{ 1,0,3,0,3,0,3,3,0,0,1 },
						{ 1,1,0,3,0,3,0,0,1,0,1 },
						{ 1,1,1,1,1,1,1,1,1,1,1 }
						};
		int[][] map_2 = { { 1,1,1,1,1,1,1,1,1,1,1 }, //DDSSA SSDDD WWWDD DSSSS SSAAA AAASA
						{ 1,0,3,0,0,0,3,3,3,3,1 },
						{ 1,3,3,3,3,0,3,0,0,0,1 },
						{ 1,0,3,0,3,0,3,3,3,3,1 },
						{ 1,3,3,0,3,3,3,3,0,3,1 },
						{ 1,3,0,3,0,0,0,3,0,3,1 },
						{ 1,3,0,3,3,3,3,3,0,3,1 },
						{ 1,3,3,3,3,3,3,3,0,3,1 },
						{ 1,0,0,0,0,0,0,3,0,3,1 },
						{ 1,4,0,3,3,3,3,3,0,3,1 },
						{ 1,1,1,1,1,1,1,1,1,1,1 }
						};
		int[][] map_3 = { { 1,1,1,1,1,1,1,1,1,1,1 }, // DWWAA WWWDW AWDW
						{ 1,0,1,0,1,4,1,0,1,0,1 },
						{ 1,0,0,3,0,3,0,3,0,0,1 },
						{ 1,0,1,0,3,0,3,0,1,0,1 },
						{ 1,1,1,3,0,3,0,3,1,1,1 },
						{ 1,0,1,0,0,3,0,0,1,0,1 },
						{ 1,0,0,3,0,1,0,3,0,0,1 },
						{ 1,1,1,0,3,0,3,0,1,1,1 },
						{ 1,1,1,1,0,3,0,1,1,1,1 },
						{ 1,0,0,0,0,0,0,0,0,0,1 },
						{ 1,1,1,1,1,1,1,1,1,1,1 }
      					};
		int[][] map_4 =  {{1,1,1,1,1,1,1,1,1,1,1}, // SSDDD SDDSD DSDS
						{1,0,3,0,1,0,3,0,0,0,1},
						{1,0,1,0,1,0,1,3,1,0,1},
						{1,3,0,0,3,0,1,0,0,0,1},
						{1,0,1,1,0,3,0,0,1,0,1},
						{1,0,0,3,0,1,3,0,0,1,1},
						{1,1,0,1,1,0,0,1,3,0,1},
						{1,0,0,3,0,0,1,0,0,4,1},
						{1,1,1,1,1,1,1,1,1,1,1}
		          		}; 
		int[][] map_5 = { { 1,1,1,1,1,1,1,1,1,1,1 }, // WWAAS SSSDD DDWWW WDDSS SSSSA AAAAA AAWWW WWWW
                		{ 1,3,0,0,0,0,0,0,0,3,1 },
                		{ 1,4,1,3,1,0,1,0,1,0,1 },
                		{ 1,0,0,0,3,0,3,0,0,0,1 },
                		{ 1,0,1,3,1,3,1,0,1,0,1 },
                		{ 1,0,3,0,3,0,3,0,3,0,1 },
                		{ 1,0,1,0,1,3,1,3,1,0,1 },
                		{ 1,0,3,0,3,0,0,0,0,0,1 },
                		{ 1,0,1,0,1,3,1,3,1,0,1 },
                		{ 1,0,0,0,0,0,0,0,0,0,1 },
                		{ 1,1,1,1,1,1,1,1,1,1,1 }
              			};
		int[][] map_6 = {
		          		{1,1,1,1,1,1,1,1,1,1,1}, // DSSSS SDDWD WDWAW WDDDD
		          		{1,0,0,0,1,0,0,0,0,4,1},
		          		{1,0,0,0,1,0,1,1,1,1,1},
		          		{1,1,0,1,0,3,0,3,0,3,1},
		          		{1,0,0,1,3,0,3,0,3,0,1},
		          		{1,3,0,3,0,3,0,3,0,3,1},
		          		{1,0,3,0,3,0,0,0,1,1,1},
		          		{1,0,0,1,0,1,0,0,1,0,1},
		          		{1,0,0,1,1,1,0,1,1,0,1},
		          		{1,1,0,0,0,0,0,0,0,0,1},
		          		{1,1,1,1,1,1,1,1,1,1,1}
		      			};
		int[] player_x = {1,1,5,1,5,1}; 
		int[] player_y = {1,1,9,1,5,1}; // 초기 플레이어 위치
		int[] move_count = {16,30,15,14,39,21};//움직일 수 있는 횟수
		level++;// level()이 호출되면 자동으로 다음 레벨로 가도록 설정
			// 레벨에 맞게 맵 정보 전달
			if( level == 1) {
				B_game game_map = new B_game(map_1, player_x[level-1], player_y[level-1], imagePath, move_count[level-1], this);
				game_map.IMGSIZE = hight/map_1.length; // 맵이 화면 가득 차도록 해주는거
			    game_map.where_Bmain(this); // 게임맵 패널속 인풋키한테 우리 B_main 클래스 위치알려주려고 하는거에요
			    game_map.where_Bgame(game_map); // 이거는 같은 인풋키한테 B_game 위치 알려주려는거
			    panel = new B_Panel(game_map);
			}
			if( level == 2) {
				B_game game_map = new B_game(map_2, player_x[level-1], player_y[level-1], imagePath, move_count[level-1], this);
				game_map.IMGSIZE = hight/map_2.length;
			    game_map.where_Bmain(this);
			    game_map.where_Bgame(game_map); 
			    panel = new B_Panel(game_map);
			}
			if( level == 3) {
				B_game game_map = new B_game(map_3, player_x[level-1], player_y[level-1], imagePath, move_count[level-1], this);
				game_map.IMGSIZE = hight/map_3.length;
			    game_map.where_Bmain(this);
			    game_map.where_Bgame(game_map);
			    panel = new B_Panel(game_map);
			}
			if( level == 4) {
				B_game game_map = new B_game(map_4, player_x[level-1], player_y[level-1], imagePath, move_count[level-1], this);
				game_map.IMGSIZE = hight/map_4.length;
			    game_map.where_Bmain(this);
			    game_map.where_Bgame(game_map);			    
			    panel = new B_Panel(game_map);
			}
			if( level == 5) {
				B_game game_map = new B_game(map_5, player_x[level-1], player_y[level-1], imagePath, move_count[level-1], this);
				game_map.IMGSIZE = hight/map_5.length;
			    game_map.where_Bmain(this); 
			    game_map.where_Bgame(game_map);
			    panel = new B_Panel(game_map);
			}
			if( level == 6) {
				B_game game_map = new B_game(map_6, player_x[level-1], player_y[level-1], imagePath, move_count[level-1], this);
				game_map.IMGSIZE = hight/map_6.length;
			    game_map.where_Bmain(this);
			    game_map.where_Bgame(game_map);
			    panel = new B_Panel(game_map);
			}
	}
	
	

	public void game() {
		
		// B_main 클래스 내부의 캐릭터를 생성하는 곳, 키 입력 받으려고 하는 거
		character = new B_inputKey(imagePath + "character.png", 100, 100, 0, 0, 800, 600);
		character.where_Bmain(this);
		
		//배경 설정하는 곳. 배경 이미지 정하고 배경 그리는 곳임.
		backgroundPanel = new JPanel(new java.awt.GridBagLayout()) {
				//배경 이미지들 설정
				Image gamebg = new ImageIcon(imagePath + "background.png").getImage();
		    	Image clearbg  = new ImageIcon(imagePath + "clear.png").getImage();
		    	Image startbg  = new ImageIcon(imagePath + "start.png").getImage();
		    	Image storybg  = new ImageIcon(imagePath + "story.png").getImage();
		    	Image endbg  = new ImageIcon(imagePath + "ending.png").getImage();

		    	@Override
		    	protected void paintComponent(java.awt.Graphics g) {
		        	super.paintComponent(g);
		        	// 창 크기에 맞춰 이미지를 0,0 좌표부터 현재 패널의 너비와 높이만큼 꽉 채워 그림
		        	hight = getHeight();
		        	if (level_state == 1) { // 클리어 상태라면
		            	g.drawImage(clearbg, 0, 0, getWidth(), getHeight(), null);
		        	} 
		        	else if (level_state == -1) {// 시작 화면
		        		g.drawImage(startbg, 0, 0, getWidth(), getHeight(), null);
		        		
		        	}
		        	else if (level_state == -2) {// 스토리 화면
		        		g.drawImage(storybg, 0, 0, getWidth(), getHeight(), null);
		        		
		        	}
		        	else if (level_state == -3) {// 엔딩 화면
		        		g.drawImage(endbg, 0, 0, getWidth(), getHeight(), null);
		        		
		        	}
		        	else { // 일반 게임 플레이 상태라면
		            	g.drawImage(gamebg, 0, 0, getWidth(), getHeight(), null);
		        	}
		    	}
			};
		//게임 상태 확인해주는거임. 0,5초마다 확인
		Timer timer = new Timer( 500, new ActionListener() {
	       	@Override
	       	public void actionPerformed( ActionEvent event ) {
	       		game_check(); // 게임 상태 확인 메서드
	       	}
	    });
		
		timer.start();
			
			
		// 프레임 설정
		JFrame frame = new JFrame( "나비를 찾아라!" ); // 제목임
		frame.getContentPane().add( backgroundPanel ); // backgroundPanel이 우리 모니터에 뜨도록 추가해주는거
		frame.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE ); // 나가기 버튼
		frame.setExtendedState(JFrame.MAXIMIZED_BOTH); // 전체 화면 설정
		frame.setLocationRelativeTo(null); //모니터 중앙에 오게 함.
			
		//배경이 키 입력받을 수 있게 해줌
		backgroundPanel.setFocusable(true); // 입력 가능
		backgroundPanel.requestFocusInWindow(); // 입력 주체 설정
		backgroundPanel.addKeyListener(character); // 리스너 추가
			
		frame.setVisible(true); // 보이게 해줌
		
	}
	
	public void game_check() { // 현재 게임 상태를 지속적으로 확인해줌
		//이거 화면 다시 그리기
		backgroundPanel.revalidate(); // 화면 다시 그리기 전에 상태 체크. ( 패널이 추가되거나 지워졌을때 자리,크기등을 다시 계산). 이거 있어야지 패널 추가, 삭제가 반영됨.
        backgroundPanel.repaint(); // 이건 그냥 다시 그리는거
        
		if(level_state==2) { // 게임이 다음 레벨을 불러오는 상태일때
			level();
			level_state = 0;
			if(level_state == 0)backgroundPanel.add(panel);// 실질적으로 플레이되는 게임 패널을 추가해서 화면에 띄울려는거임
	        if(panel!=null) {
	        	
	        	panel.setFocusable(true); // 키보드 입력 받을 수 있게 해줌
		        panel.requestFocusInWindow(); // 얘가 키보드 입력 받는 주 패널로 설정
	        }
		}
		if(level_state != 0) {// 레벨 클리어하면 게임 패널 없애는거
			if(panel!=null) {
				backgroundPanel.remove(panel);
				panel = null;
				backgroundPanel.repaint();
	        }
		}
	}
	
	public void main( String[] args )
	{
		new B_main().game();
		
	}
}


