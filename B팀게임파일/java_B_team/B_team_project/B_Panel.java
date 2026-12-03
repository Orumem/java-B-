// JAVA 프로그래밍 - https://codereading101.github.io/JAVA/
// 소스파일 - https://github.com/CodeReading101/JAVA/blob/main/src/move/ViewPanel.java

package B_team_project;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

// 뷰 패널
public class B_Panel extends JPanel
{
	protected B_inputKey character;
	protected Timer timer;
	protected Timer game_frame;


	public B_Panel( B_inputKey character ){
		// 키리스너에 방향키로 이동하는 캐릭터를 등록
		this.character = character;
		addKeyListener( character );
		setFocusable( true );
		requestFocus();
		setPreferredSize( new Dimension( character.backgroundWidth(), character.backgroundHeight() ) );

		// 주기적으로 활성화되는 타이머 등록
		timer = new Timer( 300, new ActionListener() {
		                	@Override
		                	public void actionPerformed( ActionEvent event ) {

		                		update();
		                		repaint();

		                	}
		                });
		timer.start();
	}
	
	

	// 최신 정보 업데이트
	protected void update() {
		character.move();
	}

	// 화면 출력
	@Override
	public void paint( Graphics g ){
		super.paint( g ); // 이거 화면 초기화
		character.paint( g ); // 새롭게 그리기
	}
	
}


