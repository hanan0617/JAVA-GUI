package GraphicalUserInterface;

import TeamProject.NewLibMS;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.io.File;

/**
 * MyPanel 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class MyPanel extends JPanel
{
    JLabel statusLabel;
    CardLayout cards;
    JPanel cardPanel;

    JTextField bookTitleField;
    JTextField bookAuthorField;
    JTextField bookIdField;
    JButton bookButton;
    
    // 파일 - 도서 등록 
    JPanel registerByFileBook ; 
    CardLayout cards2 ; 
    JRadioButton bookKeyboardRadioButton ; 
    JRadioButton bookFileRadioButton ; 

    JTextField bookForderField ;
    JButton bookForderCheck ; 
    JList<File> bookFileList ; 
    JButton bookRegisterButton;
    
    // 파일 - 이용자 등록 
    JPanel registerByFileBorrower ; 
    CardLayout cards3 ; 
    JRadioButton borrowerKeyboardRadioButton ; 
    JRadioButton borrowerFileRadioButton ; 

    JTextField borrowerForderField ;
    JButton borrowerForderCheck ; 
    JList<File> borrowerFileList ; 
    JButton borrowerRegisterButton;
    

    JTextField borrowerNameField;
    JTextField borrowerIdField;
    JButton borrowerButton;

    JTextField loanBorrowerIdField;
    JTextField loanBookIdField;
    JButton loanButton;

    JTextField returnBookIdField;
    JButton returnButton;

    JRadioButton availableRadio;
    JRadioButton onLoanRadio;
    JButton refreshButton;
    JTextArea listArea;

    JPanel resultPanel;
    JTextArea resultArea;
    
    

    /**
     * MyPanel 클래스의 객체 생성자
     *
     * @param library 화면에서 사용할 도서관 관리 시스템 객체
     */
    public MyPanel(NewLibMS library)
    {
        this.setLayout(new BorderLayout(8, 8));
        this.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        String[] functions = {"도서 등록", "이용자 등록", "대출", "반납", "도서 목록"};
        JComboBox<String> menu = new JComboBox<String>(functions);

        JPanel menuPanel = new JPanel(new BorderLayout(8, 0));
        menuPanel.add(new JLabel("기능 선택"), BorderLayout.WEST);
        menuPanel.add(menu, BorderLayout.CENTER);

        cards = new CardLayout();
        cardPanel = new JPanel(cards);

        bookTitleField = new JTextField();
        bookAuthorField = new JTextField();
        bookIdField = new JTextField();
        bookButton = new JButton("등록");

        JPanel bookForm = new JPanel(new GridLayout(4, 2, 6, 6));
        bookForm.add(new JLabel("제목"));      
        bookForm.add(bookTitleField);
        bookForm.add(new JLabel("저자"));      
        bookForm.add(bookAuthorField);
        bookForm.add(new JLabel("등록번호"));  
        bookForm.add(bookIdField);
        bookForm.add(new JLabel());            
        bookForm.add(bookButton);

        JPanel bookCard = new JPanel(new BorderLayout());
        bookCard.add(bookForm, BorderLayout.NORTH);
        cardPanel.add(bookCard, "도서 등록");

        borrowerNameField = new JTextField();
        borrowerIdField = new JTextField();
        borrowerButton = new JButton("등록");

        JPanel borrowerForm = new JPanel(new GridLayout(3, 2, 6, 6));
        borrowerForm.add(new JLabel("이름"));
        borrowerForm.add(borrowerNameField);
        borrowerForm.add(new JLabel("학번"));
        borrowerForm.add(borrowerIdField);
        borrowerForm.add(new JLabel());    
        borrowerForm.add(borrowerButton);

        
        
        JPanel borrowerCard = new JPanel(new BorderLayout());
        borrowerCard.add(borrowerForm, BorderLayout.NORTH);
        cardPanel.add(borrowerCard, "이용자 등록");

        loanBorrowerIdField = new JTextField();
        loanBookIdField = new JTextField();
        loanButton = new JButton("대출");

        JPanel loanForm = new JPanel(new GridLayout(3, 2, 6, 6));
        loanForm.add(new JLabel("학번"));
        loanForm.add(loanBorrowerIdField);
        loanForm.add(new JLabel("책 등록번호"));
        loanForm.add(loanBookIdField);
        loanForm.add(new JLabel());
        loanForm.add(loanButton);

        JPanel loanCard = new JPanel(new BorderLayout());
        loanCard.add(loanForm, BorderLayout.NORTH);
        cardPanel.add(loanCard, "대출");

        returnBookIdField = new JTextField();
        returnButton = new JButton("반납");

        JPanel returnForm = new JPanel(new GridLayout(2, 2, 6, 6));
        returnForm.add(new JLabel("책 등록번호"));
        returnForm.add(returnBookIdField);
        returnForm.add(new JLabel());
        returnForm.add(returnButton);

        JPanel returnCard = new JPanel(new BorderLayout());
        returnCard.add(returnForm, BorderLayout.NORTH);
        cardPanel.add(returnCard, "반납");

        availableRadio = new JRadioButton("대출 가능", true);
        onLoanRadio = new JRadioButton("대출 중");
        ButtonGroup group = new ButtonGroup();
        group.add(availableRadio);
        group.add(onLoanRadio);
        refreshButton = new JButton("새로고침");
        
        

        JPanel optionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        optionPanel.add(availableRadio);
        optionPanel.add(onLoanRadio);
        optionPanel.add(refreshButton);

        listArea = new JTextArea();
        listArea.setEditable(false);

        JPanel listCard = new JPanel(new BorderLayout(0, 6));
        listCard.add(optionPanel, BorderLayout.NORTH);
        listCard.add(new JScrollPane(listArea), BorderLayout.CENTER);
        cardPanel.add(listCard, "도서 목록");

        resultArea = new JTextArea(4, 20);
        resultArea.setEditable(false);

        resultPanel = new JPanel(new BorderLayout(0, 4));
        resultPanel.add(new JLabel("처리 결과"), BorderLayout.NORTH);
        resultPanel.add(new JScrollPane(resultArea), BorderLayout.CENTER);

        JPanel centerPanel = new JPanel(new BorderLayout(0, 8));
        centerPanel.add(cardPanel, BorderLayout.CENTER);
        centerPanel.add(resultPanel, BorderLayout.SOUTH);

        statusLabel = new JLabel("선택한 기능 : " + menu.getSelectedItem());

        this.add(menuPanel, BorderLayout.NORTH);
        this.add(centerPanel, BorderLayout.CENTER);
        this.add(statusLabel, BorderLayout.SOUTH);

        MyListener listener = new MyListener(library, this);

        menu.addItemListener(listener);
        bookButton.addActionListener(listener);
        borrowerButton.addActionListener(listener);
        loanButton.addActionListener(listener);
        returnButton.addActionListener(listener);
        availableRadio.addActionListener(listener);
        onLoanRadio.addActionListener(listener);
        refreshButton.addActionListener(listener);
    }
}