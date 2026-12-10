package GraphicalUserInterface;
import TeamProject.NewLibMS;
import TeamProject.DB_Elements.*;
import java.awt.event.*;
import java.util.*;
import java.io.*;

/**
 * MyListener 도서관관리 시스템을 GUI로 구현하기 위해 사용하는 Listener 클래스
 *
 * @author (2022320001 이승건, 2025320018 진시원)
 * @version (2026.12.10)
 */
public class MyListener implements ItemListener, ActionListener
{
    private NewLibMS library;
    private MyPanel panel;

    /**
     * MyListener 클래스의 객체 생성자
     */
    public MyListener(NewLibMS library, MyPanel panel)
    {
        this.library = library;
        this.panel = panel;
    }

    /**
     * itemStateChanged - GUI에서 Radio를 눌렀을 때 일어나는 이벤트의 리스너 메소드
     *
     * @param  ItemEvent e(라디오 변경메소드)
     */    
    public void itemStateChanged(ItemEvent e)
    {
        if (e.getStateChange() == ItemEvent.SELECTED) {

            Object source = e.getSource();

            // 도서 기본 등록
            if (source == panel.bookBasicRadio) {
                panel.bookRegisterCards.show(
                    panel.bookRegisterPanel, "기본"
                );
            }
            // 도서 파일 등록
            else if (source == panel.bookFileRadio) {
                panel.bookRegisterCards.show(
                    panel.bookRegisterPanel, "파일"
                );
            }
            // 이용자 기본 등록
            else if (source == panel.borrowerBasicRadio) {
                panel.borrowerRegisterCards.show(
                    panel.borrowerRegisterPanel, "기본"
                );
            }
            // 이용자 파일 등록
            else if (source == panel.borrowerFileRadio) {
                panel.borrowerRegisterCards.show(
                    panel.borrowerRegisterPanel, "파일"
                );
            }

            if (e.getStateChange() == ItemEvent.SELECTED) {
                String selected = (String) e.getItem();
                panel.cards.show(panel.cardPanel, selected);
                panel.statusLabel.setText("선택한 기능 : " + selected);
                panel.resultArea.setText("");  

                if (selected.equals("도서 목록")) {
                    panel.refreshButton.doClick();
                }
            }
        }
    }
    
    /**
     * itemStateChanged - GUI에서 Radio를 눌렀을 때 일어나는 이벤트의 리스너 메소드
     *
     * @param  ItemEvent e(버튼 눌렀을 때 발생하는 이벤트 메소드)
     */     
    public void actionPerformed(ActionEvent e)
    {
        Object source = e.getSource();

        try {
            if (source == panel.bookButton) {
                Book book = library.registerBook(panel.bookTitleField.getText(), panel.bookAuthorField.getText(), panel.bookIdField.getText());
                panel.resultArea.setText("[도서 등록 완료]\n" + book);
                panel.bookTitleField.setText("");
                panel.bookAuthorField.setText("");
                panel.bookIdField.setText("");
            }
            else if (source == panel.bookSearchButton) {
                File folder = new File(panel.bookFolderField.getText());

                File[] files = folder.listFiles();

                if (files == null || files.length == 0) {
                    panel.bookFileList.setListData(new File[0]);
                    panel.resultArea.setText("파일이 없거나 잘못된 경로입니다.");
                }
                else {
                    panel.bookFileList.setListData(files);
                    panel.resultArea.setText("파일 조회가 완료되었습니다.");
                }
            }
            else if (source == panel.bookFileButton) {

                File file = panel.bookFileList.getSelectedValue();

                if (file == null) {
                    panel.resultArea.setText("파일을 선택해주세요.");
                }
                else if (!file.getName().equals("Book.txt")) {
                    panel.resultArea.setText("Book.txt 파일을 선택해주세요.");
                }
                else {
                    String result = library.registerByFile(file.getPath());

                    panel.resultArea.setText(result);
                }
            }
            else if (source == panel.borrowerButton) {
                Borrower borrower = library.registerBorrower(panel.borrowerNameField.getText(), panel.borrowerIdField.getText());
                panel.resultArea.setText("[이용자 등록 완료]\n" + borrower);
                panel.borrowerNameField.setText("");
                panel.borrowerIdField.setText("");
            }
            else if (source == panel.borrowerSearchButton) {
                File folder = new File(panel.borrowerFolderField.getText());

                File[] files = folder.listFiles();

                if (files == null || files.length == 0) {
                    panel.borrowerFileList.setListData(new File[0]);
                    panel.resultArea.setText("파일이 없거나 잘못된 경로입니다.");
                }
                else {
                    panel.borrowerFileList.setListData(files);
                    panel.resultArea.setText("파일 조회가 완료되었습니다.");
                }
            }
            else if (source == panel.borrowerFileButton) {

                File file = panel.borrowerFileList.getSelectedValue();

                if (file == null) {
                    panel.resultArea.setText("파일을 선택해주세요.");
                }
                else if (!file.getName().equals("Borrower.txt")) {
                    panel.resultArea.setText("Borrower.txt 파일을 선택해주세요.");
                }
                else {
                    String result = library.registerByFile(file.getPath());

                    panel.resultArea.setText(result);
                }
            }
            else if (source == panel.loanButton) {
                Loan loan = library.borrowBook(panel.loanBorrowerIdField.getText(), panel.loanBookIdField.getText());
                panel.resultArea.setText("[대출 완료]\n" + loan.getBook() + "\n" + loan.getBorrower() + "\n대출일: " + loan.getLoanDate() + ", 반납 기한: " + loan.getDueDate());
                panel.loanBorrowerIdField.setText("");
                panel.loanBookIdField.setText("");
            }
            else if (source == panel.returnButton) {
                ReturnObject returnObject = library.returnBook(panel.returnBookIdField.getText());
                panel.resultArea.setText("[반납 완료]\n책 등록번호: " + panel.returnBookIdField.getText() + "\n이용자 학번: " + returnObject.getBorrowerID());
                panel.returnBookIdField.setText("");
            }
            else if (source == panel.availableRadio || source == panel.onLoanRadio || source == panel.refreshButton) {
                ArrayList<Book> books;

                if (panel.availableRadio.isSelected()) {
                    books = library.displayBooksForLoan();
                } else {
                    books = library.displayBooksOnLoan();
                }

                String text = "";

                for (Book book : books) {
                    text += book + "\n";

                    if (book.isOnLoan()) {
                        Loan loan = book.getLoan();
                        text += "->대출자 학번: " + loan.getBorrower().getID() + ", 반납 기한: " + loan.getDueDate() + "\n";
                    }
                }

                if (books.isEmpty()) {
                    text = "표시할 책이 없습니다.";
                }

                panel.listArea.setText(text);
                panel.statusLabel.setText("선택한 기능 : 도서 목록 (" + books.size() + "권)");
            }
        } catch (IllegalArgumentException ex) {
            panel.resultArea.setText("[오류]\n" + ex.getMessage());
        }
    }

}