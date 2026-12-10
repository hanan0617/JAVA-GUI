package TeamProject;
import TeamProject.DB_Elements.*;
import TeamProject.DataBase.*;
import java.util.* ; 
import java.time.* ; 
import java.io.*;

/**
 * NewLibMS 클래스 : 책 대출, 신규 이용자 등록, 신규 책 등록 기능을 
 * 제공하는 도서관 관리 시스템의 클래스 .  
 *
 * @author (2025957072 강서윤, 2025320018 진시원, 2025320037 윤승환)
 * @version (2026.12.08)
 */
public class NewLibMS
{
    private String libraryName ;
    private LibDB<Borrower> borrowerDB ; 
    private LoanDB loanDB ; 
    private LibDB<Book> bookDB ; 
    private ReturnDB returnDB ; 

    /**
     * NewLibMS 생성자 1 : 도서관 이름을 기본으로 지정해줌. 
     * 
     */
    public NewLibMS()
    {
        this.libraryName = "New Library" ;  
        this.borrowerDB = new LibDB<Borrower>() ;
        this.loanDB = new LoanDB() ;
        this.bookDB =new LibDB<Book>() ;
        this.returnDB = new ReturnDB() ; 
    }

    /**
     * NewLibMS 생성자 2 : 사용자가 도서관 이름을 세팅할 수 있게끔 함.  
     * 
     * @param 도서관의 이름
     */
    public NewLibMS(String libraryName)
    {
        this.libraryName = libraryName ; 
        this.borrowerDB = new LibDB<Borrower>() ;
        this.loanDB = new LoanDB() ;
        this.bookDB =new LibDB<Book>() ;
        this.returnDB = new ReturnDB() ;
    }

    /**
     * borrowBook() : 학번과 책 등록 번호를 토대로 대출 객체를 
     * 생성하고 대출 완료와 반납 기한을 출력하는 메소드 
     *
     * @param     학번 (borrowerID) , 책 등록 번호 (bookID)
     */
    public Loan borrowBook(String borrowerID , String bookID)
    {
        // 입력값 앞뒤 공백 제거
        if (borrowerID != null) {
            borrowerID = borrowerID.trim() ; 
        }
        if (bookID != null) {
            bookID = bookID.trim() ; 
        }

        // 이용자, 책이 시스템에 존재하는지 찾기 
        Borrower borrower = borrowerDB.findElement(borrowerID) ; 
        Book book = bookDB.findElement(bookID) ;

        if (borrower == null) {
            throw new IllegalArgumentException("등록되지 않은 이용자입니다. 대출이 불가능합니다. ") ;         
        } 
        else if(book == null) {   // 이용자가 없으면 이용자 메시지만 출력하고 마침
            throw new IllegalArgumentException("등록되지 않은 책입니다. 대출이 불가능합니다.") ; 
        }
        
        // 책의 대출 가능 여부 확인 
        boolean onLoan = book.isOnLoan() ;
        if(onLoan==true) {
            throw new IllegalArgumentException("대출 불가 : 책이 이미 대출중입니다.") ;
        }
        
        // 이용자의 대출 가능 여부 확인
        boolean result = borrower.isUnderLoanLimit() ; 
        if (result == false){
            throw new IllegalArgumentException("대출 불가 : 이용자의 대출 가능 권수가 0권입니다. ") ; 
        } 

        // 대출 객체 생성 (대출 ---> 이용자, 책)
        Loan loan = new Loan(borrower,book) ; 

        // 양방향 연결 ! (이용자,책 ----> 대출)
        borrower.attachLoan(loan) ; 
        book.attachLoan(loan) ; 

        // 대출 DB에 저장
        loanDB.saveLoan(loan) ; 

        System.out.println("대출이 성공적으로 완료되었습니다 ! 반납 기한 : " + loan.getDueDate()) ; 
        
        return loan;
    }
    /**
     * registerBook() : 신규 책 등록 후 그 내용을 고지하는 메소드.  
     *
     * @param     책 제목(title), 저자(author), 책 등록번호(bookId)
     */
    public Book registerBook(String title , String author, String bookID)
    {
        if (title == null || author == null || bookID == null
        || title.trim().isEmpty() || author.trim().isEmpty() || bookID.trim().isEmpty()) {
            throw new IllegalArgumentException("입력되지 않은 정보가 있어 신규 등록이 불가합니다") ; 
        }

        // 입력값 앞뒤 공백 제거
        title = title.trim() ; 
        author = author.trim() ; 
        bookID = bookID.trim() ; 

        Book registeredBook = bookDB.findElement(bookID) ;   // 향후 getID() 추가 예정 

        if (registeredBook != null) { // 이미 등록된 책일 경우 
            throw new IllegalArgumentException("이미 등록된 책이어서 신규 등록이 불가합니다") ;   //  seq dgm과 동일하게 작성
        }
        else{
            Book book = new Book(title,author,bookID) ; 
            bookDB.saveElement(book) ;   // 책DB에 저장 
            return book; 
        }
    }

    /**
     * registerBorrower() : 신규 이용자 등록 후 그 내용을 고지하는 메소드 . 
     *
     * @param    이용자 이름 (name), 학번 (borrowerID)
     */
    public Borrower registerBorrower(String name, String borrowerID) 
    {
        if (name == null || borrowerID == null
        || name.trim().isEmpty() || borrowerID.trim().isEmpty()) {
            throw new IllegalArgumentException("입력되지 않은 정보가 있어 신규 등록이 불가합니다") ; 
        }

        // 입력값 앞뒤 공백 제거
        name = name.trim() ; 
        borrowerID = borrowerID.trim() ; 

        Borrower registeredBorrower = borrowerDB.findElement(borrowerID) ;  // 향후 getID() 추가 예정 

        if (registeredBorrower != null) { // 이미 등록된 이용자일 경우 오류 메시지 
            throw new IllegalArgumentException("이미 등록된 이용자여서 신규 등록이 불가합니다") ;  // seq dgm과 동일하게 작성
        }
        else{
            Borrower borrower = new Borrower(name, borrowerID) ; 
            borrowerDB.saveElement(borrower) ;
            return borrower;
        }

    }

    /**
     * returnBook() : 대출한 책 1권을 반납하는 메소드 . 
     *
     * @param     책의 등록 번호
     */
    public ReturnObject returnBook(String bookID)
    {
        // 입력값 앞뒤 공백 제거
        if (bookID != null) {
            bookID = bookID.trim() ; 
        }

        Book book = bookDB.findElement(bookID) ; 

        if (book == null){
            throw new IllegalArgumentException("등록되지 않은 책입니다. 책 반납이 불가능합니다.") ; 
        } else {
            System.out.println("등록된 책입니다. 책 반납이 가능합니다.") ;

            boolean onLoan = book.isOnLoan() ; 

            if (onLoan == false) {
                throw new IllegalArgumentException("대출중인 책이 아닙니다. 책 반납이 불가능합니다.") ; 
            } else  {
                // 대출 객체 찾기 
                Loan loan = book.getLoan() ; 

                // 이용자, 대출일, 반납 기한 찾기 
                Borrower borrower = loan.getBorrower() ; 
                LocalDate loanDate = loan.getLoanDate() ; 
                LocalDate dueDate = loan.getDueDate() ; 

                // 반납 객체 생성 
                ReturnObject returnObject = new ReturnObject(borrower.getID(), bookID, loanDate, dueDate) ; 

                returnDB.saveReturnObject(returnObject) ; 

                // 링크 끊기 (이용자, 책 --/---> 대출)
                borrower.removeLoan(loan) ; //
                book.removeLoan(loan) ; 

                // 링크 끊기 (대출 --/---> 이용자, 책)
                loanDB.deleteLoan(loan) ; 

                return returnObject;
            }
        }
    }

    /**
     * registerByFile - 지정한 폴더의 파일에 따라서 이용자나 책 객체를 생성한다.
     *
     * @param  폴더의 경로
     * @return 등록완료 메시지
     */
    public String registerByFile(String foderPath)
    {
        //1
        File folder = new File(foderPath); //486쪽
        File[] files = folder.listFiles();

        if(files == null || files.length == 0){
            return "폴더가 비어있어 파일 등록을 진행할 수 없습니다." ;
        }
        //2
        for(File file : files){
            System.out.println(file.getName());
        }

        //3
        Scanner scan = new Scanner(System.in); 
        System.out.println("원하는 파일을 입력해주세요");
        File file =new File(folder, scan.next());

        //4~5
        try{
            BufferedReader reader = new BufferedReader(new InputStreamReader(
                        new FileInputStream(file.getPath())));
            int registerCount = 0;
            String line = "";

            if(file.getName().equals("Book.txt")){
                while((line = reader.readLine()) != null){
                    StringTokenizer st = new StringTokenizer(line, ",");
                    Book book = new Book(st.nextToken(),
                            st.nextToken(),
                            st.nextToken());

                    Book result = bookDB.findElement(book.getID());
                    if(result != null){
                        System.out.println("이미 등록이 완료된 데이터입니다.");
                        continue;
                    }
                    bookDB.saveElement(book);
                    registerCount++;
                }
            }
            else if(file.getName().equals("Borrower.txt")){
                while((line = reader.readLine()) != null){
                    StringTokenizer st = new StringTokenizer(line, ",");
                    Borrower borrower = new Borrower(st.nextToken(),
                            st.nextToken());

                    Borrower result = borrowerDB.findElement(borrower.getID());
                    if(result != null){
                        System.out.println("이미 등록이 완료된 데이터입니다.");
                        continue;
                    }
                    borrowerDB.saveElement(borrower);
                    registerCount++;
                }
            }
            //6
            return registerCount + "개 객체 등록이 완료되었습니다.";
        }
        catch(IOException e){
            return "파일 등록 중 오류가 발생했습니다.";
        }
    }
    
    /**
     * displayBooksForLoan() : bookID 기준으로 오름차순 정렬된 대출 가능한 책을 출력하는 메소드 
     *
     */
    public ArrayList<Book> displayBooksForLoan()
    {
        ArrayList<Book> books = new ArrayList<Book>();
        // Iterator 생성 ! 
        Iterator<Book> iterator = bookDB.getIterator() ; 
        
        while(iterator.hasNext()){
            Book book = iterator.next() ; 

            if (book.isOnLoan() == false){     // 책이 대출 가능한 경우 
                books.add(book) ;      
                 
            }
        }     

        return books;
    }

    /**
     * displayBooksOnLoan() : bookID 기준으로 오름차순 정렬된 대출중인 책을 출력하는 메소드 
     *
     */
    public ArrayList<Book> displayBooksOnLoan()
    {
        ArrayList<Book> books = new ArrayList<Book>();
        // Iterator 생성 ! 
        Iterator<Book> iterator = bookDB.getIterator() ; 
        
        while(iterator.hasNext()){
            Book book = iterator.next() ; 

            if (book.isOnLoan() == true){     // 책이 대출 가능한 경우 
                books.add(book) ;      
                 
            }
        }     

        return books;
    }

}