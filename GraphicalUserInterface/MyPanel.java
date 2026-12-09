package GraphicalUserInterface;

import TeamProject.NewLibMS;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.awt.Label;
import javax.swing.JLabel;

/**
 * MyPanel 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class MyPanel extends JPanel implements ItemListener
{
    private JLabel statusLable;

    /**
     * MyPanel 클래스의 객체 생성자
     */
    public MyPanel(NewLibMS Library)
    {
        this.setLayout(new BorderLayout(8,8));
        this.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));

        String[] functions = {"도서 등록","이용자 등록","대출","반납","도서 목록"};

        JComboBox<String> menu = new JComboBox<String>(functions);

        JPanel menuPanel = new JPanel(new BorderLayout(8, 0));

        menuPanel.add(new JLabel("기능 선택"), BorderLayout.WEST);
        menuPanel.add(menu, BorderLayout.CENTER);

        this.statusLable = new JLabel("선택한 기능 : " + menu.getSelectedItem());
        
        this.add(menuPanel,BorderLayout.NORTH);
        this.add(statusLable,BorderLayout.SOUTH);
        
        menu.addItemListener(this);
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void itemStateChanged(ItemEvent e)
    {
        if(e.getStateChange() == ItemEvent.SELECTED){
            String selected = (String)e.getItem();
            
            statusLable.setText("선택한 기능 : " + selected);
        }
    }

}