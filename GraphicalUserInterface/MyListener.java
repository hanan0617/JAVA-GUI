package GraphicalUserInterface;
import TeamProject.NewLibMS;
import TeamProject.DB_Elements.*;
import java.awt.event.*;
import java.util.*;

/**
 * MyListener 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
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
    
    public void itemStateChanged(ItemEvent e)
    {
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
            else if (source == panel.borrowerButton) {
                Borrower borrower = library.registerBorrower(panel.borrowerNameField.getText(), panel.borrowerIdField.getText());
                panel.resultArea.setText("[이용자 등록 완료]\n" + borrower);
                panel.borrowerNameField.setText("");
                panel.borrowerIdField.setText("");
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