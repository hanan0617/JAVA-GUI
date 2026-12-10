package GraphicalUserInterface;
import javax.swing.*;
import java.awt.BorderLayout;
import TeamProject.NewLibMS;

/**
 * MyFrame 도서관관리 시스템을 GUI로 구현하기 위해 사용하는 Frame 클래스
 *
 * @author (2022320001 이승건, 2025320018 진시원)
 * @version (2026.12.10)
 */
public class MyFrame extends JFrame
{
    /**
     * MyFrame 클래스의 객체 생성자
     * 
     * @param  도서관관리 시스템
     */
    public MyFrame(NewLibMS library)
    {
        this.setTitle("NewLibMS");
        this.setSize(600,400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        this.setLayout(new BorderLayout());
        
        MyPanel libraryPanel = new MyPanel(library);

        this.add(libraryPanel, BorderLayout.CENTER);
        this.setVisible(true);
    }
}