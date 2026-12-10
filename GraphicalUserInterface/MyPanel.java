package GraphicalUserInterface;

import TeamProject.NewLibMS;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.io.File;
import javax.swing.JPanel;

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
    JRadioButton bookBasicRadio ; 
    JRadioButton bookFileRadio ; 

    JPanel bookRegisterPanel ; 
    CardLayout bookRegisterCards ; 

    JTextField bookFolderField ;
    JButton bookSearchButton ; 
    JList<File> bookFileList ; 
    JButton bookFileButton;

    JTextField borrowerNameField;
    JTextField borrowerIdField;
    JButton borrowerButton;

    // 파일 - 이용자 등록 
    JRadioButton borrowerBasicRadio;
    JRadioButton borrowerFileRadio;

    CardLayout borrowerRegisterCards;
    JPanel borrowerRegisterPanel;

    JTextField borrowerFolderField;
    JButton borrowerSearchButton;
    JList<File> borrowerFileList;
    JButton borrowerFileButton;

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

        //방식 선택
        bookRegisterCards = new CardLayout();
        bookRegisterPanel = new JPanel(bookRegisterCards);
        
        bookBasicRadio = new JRadioButton("기본", true); 
        bookFileRadio = new JRadioButton("파일로 등록");

        ButtonGroup bookGroup = new ButtonGroup();
        bookGroup.add(bookBasicRadio);
        bookGroup.add(bookFileRadio);

        JPanel bookOptionPanel = new  JPanel(new FlowLayout(FlowLayout.LEFT));

        bookOptionPanel.add(bookBasicRadio);
        bookOptionPanel.add(bookFileRadio);

        //기존 책 등록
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

        JPanel bookBasicCard = new JPanel(new BorderLayout());
        bookBasicCard.add(bookForm, BorderLayout.NORTH);

        // 파일등록
        bookFolderField = new JTextField();
        bookSearchButton = new JButton("조회");
        bookFileList = new JList<File>();
        bookFileButton = new JButton("파일 등록");

        bookFileList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        bookFileList.setVisibleRowCount(3);

        //파일경로 입력
        JPanel bookFolderPanel  = new JPanel(new BorderLayout(6,6));

        bookFolderPanel.add(new JLabel("폴더 경로"), BorderLayout.WEST);
        bookFolderPanel.add(bookFolderField, BorderLayout.CENTER);
        bookFolderPanel.add(bookSearchButton, BorderLayout.EAST);

        //파일 선택 및 등록
        JPanel bookFileForm = new JPanel(new BorderLayout(6,6));

        bookFileForm.add(bookFolderPanel, BorderLayout.NORTH);
        bookFileForm.add(new JScrollPane(bookFileList), BorderLayout.CENTER);
        bookFileForm.add(bookFileButton, BorderLayout.SOUTH);

        // 화면 구성
        bookRegisterPanel.add(bookBasicCard, "기본");
        bookRegisterPanel.add(bookFileForm, "파일");

        JPanel bookCard = new JPanel(new BorderLayout(0, 6));

        bookCard.add(bookOptionPanel, BorderLayout.NORTH);
        bookCard.add(bookRegisterPanel, BorderLayout.CENTER);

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
        
        bookBasicRadio.addItemListener(listener);
        bookFileRadio.addItemListener(listener);
        bookSearchButton.addActionListener(listener);
        bookFileButton.addActionListener(listener);

        borrowerButton.addActionListener(listener);
        loanButton.addActionListener(listener);
        returnButton.addActionListener(listener);
        availableRadio.addActionListener(listener);
        onLoanRadio.addActionListener(listener);
        refreshButton.addActionListener(listener);
    }
}