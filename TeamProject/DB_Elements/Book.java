package TeamProject.DB_Elements;

/**
 * Book 책의 정보를 담은 책 객체를 생성하는 클래스
 *
 * @author (2025320018 진시원, 2025320037 윤승환)
 * @version (2026.12.08)
 */
public class Book extends Element implements Comparable<Book>
{
    private String title;
    private String author;
    private String bookID;

    private Loan loanData;
    /**
     * Book 클래스의 객체 생성자
     * 
     * @param 제목, 저자, 책 등록번호
     */
    public Book(String title, String author, String bookID)
    {
        this.title = title;
        this.author = author;
        this.bookID = bookID;
        this.loanData  = null;
        System.out.println("Book 객체가 생성되었습니다.");
    }

    /**
     * attachLoan() : 책(Book)을 대출(Loan)에 연결시키는 메소드
     *
     * @param  대출객체
     */
    public void attachLoan(Loan loan)
    {
        this.loanData = loan; 
    }

    /**
     * getID() - 책의 등록번호(bookID)를 반환하는 메소드
     *
     * @return 책의 등록번호
     */
    public String getID()
    {
        return bookID;
    }

    /**
     * isOnLoan() - 대출여부를 출력하는 메소드(대출 true, 미대출 false)
     *
     * @return    책이 대출 되었다. 라는 물음에 대한 true, false
     */
    public boolean isOnLoan()
    {
        if(loanData == null){
            return false;
        }else{
            return true;
        }
    }

    /**
     * getLoan() - 책과 연결된 대출 객체를 반환한다.
     *
     * @return    책과 연결된 대출객체(loanData)
     */
    public Loan getLoan()
    {
        return loanData;
    }

    /**
     * removeLoan() - 책과 대출객체의 연결을 없애는 메소드
     *
     * @param   대출 객체
     */
    public void removeLoan(Loan loan)
    {
        loanData = null;
    }

    /**
     * boolean equals(Object obj) - 두 책의 책 등록번호를 비교하여 같으면 true 
     * 다르면 false를 반환하는 메소드
     *
     * @param  자바 내 객체
     * @return "두 책은 동일하다" 라는 명제의 true, false
     */
    public boolean equals(Object obj)
    {
        Book book = (Book)obj;
        return bookID.equals(book.getID());
    }

    /**
     * String toString() - 책의 제목 저자 책 등록번호를 문자열로 반환한다.
     *
     * @return    책의제목 작가 책등록번호
     */
    public String toString()
    {
        return "책 제목: "+title + ", 저자: " + author + ", ISBN : " + bookID;
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public String getTitle()
    {
        return title;
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public String getAuthir()
    {
        return author;
    }

    /**
     * int compareTo(Book book) - 두 책의 책 등록번호를 비교하여 크면 양수 
     * 작으면 음수 동일하다면 0을 반환하는 메소드. 등록번호 안의 숫자 부분은 
     * 숫자 크기로 비교하여 B-2가 B-10보다 앞에 오도록 한다.
     *
     * @param  책 객체
     * @return 두개의 책 객체 간의 비교 결과(양수, 0, 음수)
     */
    public int compareTo(Book book)
    {
        String a = this.bookID ; 
        String b = book.getID() ; 
        int i = 0 ; 
        int j = 0 ; 

        while (i < a.length() && j < b.length()) {
            char ca = a.charAt(i) ; 
            char cb = b.charAt(j) ; 

            if (Character.isDigit(ca) && Character.isDigit(cb)) {   // 숫자 부분은 숫자 크기로 비교
                int startA = i ; 
                int startB = j ; 
                while (i < a.length() && Character.isDigit(a.charAt(i))) {
                    i++ ; 
                }
                while (j < b.length() && Character.isDigit(b.charAt(j))) {
                    j++ ; 
                }
                String numA = a.substring(startA, i).replaceFirst("^0+(?!$)", "") ;   // 앞의 0 제거
                String numB = b.substring(startB, j).replaceFirst("^0+(?!$)", "") ; 
                if (numA.length() != numB.length()) {   // 자릿수가 많으면 큰 수
                    return numA.length() - numB.length() ; 
                }
                int result = numA.compareTo(numB) ; 
                if (result != 0) {
                    return result ; 
                }
            } else {                                                  // 숫자가 아닌 부분은 글자로 비교
                if (ca != cb) {
                    return ca - cb ; 
                }
                i++ ; 
                j++ ; 
            }
        }

        if ((a.length() - i) != (b.length() - j)) {   // 남은 글자가 많은 쪽이 뒤
            return (a.length() - i) - (b.length() - j) ; 
        }
        return a.compareTo(b) ;   // 001과 1처럼 숫자가 같으면 문자열로 구분
    }

    /**
     * display() : 책의 정보를 출력하는 메소드 
     *
     */
    public void display()
    {
        System.out.println(this) ; 
    }

}