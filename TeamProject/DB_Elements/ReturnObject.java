package TeamProject.DB_Elements;
import java.time.*;

/**
 * ReturnObject 책의 반납 기록을 저장하는 객체를 생성하는 클래스
 *
 * @author (2025320018 진시원, 2025320037 윤승환)
 * @version (2026.12.08)
 */
public class ReturnObject
{
    private String borrowerID;
    private String bookID;
    private LocalDate loanDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    /**
     * ReturnObject 클래스의 객체 생성자
     * 
     * @param 이용자의 학번, 책 등록번호, 대출일, 반납 기한
     */
    public ReturnObject(String borrowerID, String bookID, LocalDate loanDate, LocalDate dueDate)
    {
        this.borrowerID = borrowerID;
        this.bookID = bookID;
        this.loanDate = loanDate;
        this.dueDate = dueDate;
        this.returnDate = LocalDate.now();
    }

    /**
     * getBorrowerID() - 반납한 이용자의 학번을 반환하는 메소드
     *
     * @return  반납한 이용자의 학번
     */
    public String getBorrowerID()
    {
        return borrowerID;
    }
}