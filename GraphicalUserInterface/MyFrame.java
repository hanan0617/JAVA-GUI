package GraphicalUserInterface;
import javax.swing.*;
import java.awt.BorderLayout;
import TeamProject.NewLibMS;

/**
 * MyFrame 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class MyFrame extends JFrame
{
    /**
     * MyFrame 클래스의 객체 생성자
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