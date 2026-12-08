package TeamProject;
import TeamProject.DB_Elements.*;
import TeamProject.DataBase.*;
import java.util.* ; 
import java.time.* ; 
import java.io.*;
import java.util.StringTokenizer;
import java.io.File;
import java.io.UnsupportedEncodingException;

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
    private final Scanner fileSelecter = new Scanner(System.in);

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
    public void borrowBook(String borrowerID , String bookID)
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
            System.out.println("등록되지 않은 이용자입니다. 대출이 불가능합니다. ") ;         
        } 

        else if(book == null) {   // 이용자가 없으면 이용자 메시지만 출력하고 마침
            System.out.println("등록되지 않은 책입니다. 대출이 불가능합니다.") ; 
        }

        if(borrower!=null && book!=null){
            System.out.println("[확인] 책과 이용자가 등록되어 있음. ") ;

            // 책의 대출 가능 여부 확인 
            boolean onLoan = book.isOnLoan() ; 

            if (onLoan == false) {
                System.out.println("[확인] 책이 대출중이 아님") ; 

                // 이용자의 대출 가능 여부 확인
                boolean result = borrower.isUnderLoanLimit() ; 

                if (result == false){
                    System.out.println("대출 불가 : 이용자의 대출 가능 권수가 0권입니다. ") ; 
                } 
                if (result == true) {
                    System.out.println("[확인] 이용자의 대출 가능 권수가 1권 이상임.") ; 

                    // 대출 객체 생성 (대출 ---> 이용자, 책)
                    Loan loan = new Loan(borrower,book) ; 

                    // 양방향 연결 ! (이용자,책 ----> 대출)
                    borrower.attachLoan(loan) ; 
                    book.attachLoan(loan) ; 

                    // 대출 DB에 저장
                    loanDB.saveLoan(loan) ; 

                    System.out.println("대출이 성공적으로 완료되었습니다 ! 반납 기한 : " + loan.getDueDate()) ; 
                } 
            }

            if(onLoan==true) {
                System.out.println("대출 불가 : 책이 이미 대출중입니다.") ;
            }
        }
    }

    /**
     * registerBook() : 신규 책 등록 후 그 내용을 고지하는 메소드.  
     *
     * @param     책 제목(title), 저자(author), 책 등록번호(bookId)
     */
    public void registerBook(String title , String author, String bookID)
    {
        if (title == null || author == null || bookID == null
        || title.trim().isEmpty() || author.trim().isEmpty() || bookID.trim().isEmpty()) {
            System.out.println("입력되지 않은 정보가 있어 신규 등록이 불가합니다") ; 
            return ; 
        }

        // 입력값 앞뒤 공백 제거
        title = title.trim() ; 
        author = author.trim() ; 
        bookID = bookID.trim() ; 

        Book registeredBook = bookDB.findElement(bookID) ;   // 향후 getID() 추가 예정 

        if (registeredBook != null) { // 이미 등록된 책일 경우 
            System.out.println("이미 등록된 책이어서 신규 등록이 불가합니다") ;   //  seq dgm과 동일하게 작성
        }
        else{
            Book book = new Book(title,author,bookID) ; 
            bookDB.saveElement(book) ;   // 책DB에 저장 
            System.out.println("신규 책 등록이 완료됨 !") ; 
        }
    }

    /**
     * registerBorrower() : 신규 이용자 등록 후 그 내용을 고지하는 메소드 . 
     *
     * @param    이용자 이름 (name), 학번 (borrowerID)
     */
    public void registerBorrower(String name, String borrowerID) 
    {
        if (name == null || borrowerID == null
        || name.trim().isEmpty() || borrowerID.trim().isEmpty()) {
            System.out.println("입력되지 않은 정보가 있어 신규 등록이 불가합니다") ; 
            return ; 
        }

        // 입력값 앞뒤 공백 제거
        name = name.trim() ; 
        borrowerID = borrowerID.trim() ; 

        Borrower registeredBorrower = borrowerDB.findElement(borrowerID) ;  // 향후 getID() 추가 예정 

        if (registeredBorrower != null) { // 이미 등록된 이용자일 경우 오류 메시지 
            System.out.println("이미 등록된 이용자여서 신규 등록이 불가합니다") ;  // seq dgm과 동일하게 작성
        }
        else{
            System.out.println("신규 이용자 등록이 가능합니다 ! "); 
            Borrower borrower = new Borrower(name, borrowerID) ; 
            borrowerDB.saveElement(borrower) ;
        }

    }

    /**
     * returnBook() : 대출한 책 1권을 반납하는 메소드 . 
     *
     * @param     책의 등록 번호
     */
    public void returnBook(String bookID)
    {
        // 입력값 앞뒤 공백 제거
        if (bookID != null) {
            bookID = bookID.trim() ; 
        }

        Book book = bookDB.findElement(bookID) ; 

        if (book == null){
            System.out.println("등록되지 않은 책입니다. 책 반납이 불가능합니다.") ; 
        } else {
            System.out.println("등록된 책입니다. 책 반납이 가능합니다.") ;

            boolean onLoan = book.isOnLoan() ; 

            if (onLoan == false) {
                System.out.println("대출중인 책이 아닙니다. 책 반납이 불가능합니다.") ; 
            } else  {
                System.out.println("대출중인 책입니다. 책 반납이 가능합니다.") ; 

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

                System.out.println("[반납 완료] 반납이 성공적으로 완료되었습니다 ! ") ; 
            }
        }
    }

    /**
     * void registerByFile(String folderPath) - 사용자가 파일을 이용해서 등록하는 
     * 메소드
     *
     * @param  String folderPath(폴더의 경로)
     */
    public void registerByFile(String folderPath)
    {
        File folder = new File(folderPath);
        File[] files = folder.listFiles(file -> file.isFile());

        if(files == null || files.length == 0){
            System.out.println("등록할 파일이 없습니다. 파일 등록을 마칩니다.");
            return ;
        }
        
        display(files);

        System.out.print("등록할 파일 번호(-1일 경우 종료) : ");
        int fileNumber = readSelection(files.length);

        if(fileNumber == -1){
            System.out.println("파일 등록을 종료합니다.");
            return;
        }

        File file = files[fileNumber - 1];

        try(BufferedReader reader = new BufferedReader(new InputStreamReader(
                                    new FileInputStream(file.getPath())));){
            System.out.print("등록할 파일의 종류 번호(1 : 이용자, 2 : 책, -1 : 종료) : ");
            int type = readSelection(2);
            
            if(type == 1) {
                registerEliments(reader, borrowerDB, Borrower.class);
            }
            else if(type == 2){
                registerEliments(reader, bookDB, Book.class);
            }
            else{
                System.out.println("파일 등록을 종료합니다.");
                return;
            }
            
        }catch(FileNotFoundException e){
            System.out.println("파일을 열 수 없습니다. 파일 등록을 마칩니다.");
            return;
        }  
        catch(IOException e){ 
            System.out.println("파일 처리 중 오류가 발생했습니다. 파일 등록을 마칩니다.");
            return;
        }
    }

    /**
     * File[] disPlay(String folderPath) - 폴더 안의 파일 목록을 이름순으로 
     * 번호를 붙여 출력하는 메소드
     *
     * @param  File[] files(파일 배열객체 : 폴더)
     */
    public void display(File[] files)
    {
        Arrays.sort(files);
        for (int i = 0;i < files.length;i++){
            System.out.println((i + 1) + ". " + files[i].getName());
        }
    }

    /**
     * void registerEliments(BufferedReader reader, LibDB<T> db, Class<T> type) - 
     * 파일을 한 줄씩 읽어 객체를 생성한 뒤, 그 과정에서 발생하는 오류를 검사하고 
     * 객체 저장하고 등록된 수를 출력하는 메소드
     *
     * @param  BufferedReader reader(열린 파일), LibDB<T> db(저장할 DB), 
     *         Class<T> type(Borrower.class 또는 Book.class)
     */
    public <E extends Element> void registerEliments(BufferedReader reader,
    LibDB<E> db, Class<E> type) throws IOException
    {
        int counts = 0;
        int lineNumber = 0;

        String line;

        while((line = reader.readLine()) != null){
            lineNumber++;

            String[] columns = line.split(",",-1);

            E element;

            try{
                element = createElement(columns, type);
            }
            catch(IllegalArgumentException e){
                System.out.println(lineNumber + "번째줄 오류: " + e.getMessage());
                continue;
            }

            String id = element.getID();
            E result = db.findElement(id);
            if(result != null){
                System.out.println(lineNumber + "번째 줄 이미 존재하는 객체입니다.");
                System.out.println(result);
                continue;
            }

            db.saveElement(element);
            counts++;
        }

        String typeName = (type == Borrower.class) ? "Borrower" : "Book";
        System.out.println("등록된 " + typeName + "의 수 : " + counts + ", 등록이 완료되었습니다.");
    }

    /**
     * E createElement(String[] columns, Class<T> type) - 파일 한 줄의 정보로 
     * Borrower 또는 Book 객체를 생성하는 메소드
     *
     * @param  String[] columns(한 줄의 정보), Class<T> type(Borrower.class 또는 Book.class)
     * @return 생성된 객체, 해당하는 타입이 없으면 null
     */
    public <E extends Element> E createElement(String[] columns, Class<E> type)
    {
        int expectedColumns = (type == Borrower.class) ? 2 : 3;
        
        if(columns.length != expectedColumns){
            throw new IllegalArgumentException("데이터 형식오류기 발생했습니다.");
        }

        for(int i = 0; i < columns.length; i++){
            columns[i] = columns[i].trim();

            if(columns[i].isEmpty()){
                throw new IllegalArgumentException("빈 데이터가 존재합니다.");
            }
        }
        
        if(type == Borrower.class){
            return (E) new Borrower(columns[0], columns[1]);
        }

        if(type == Book.class){
            return (E) new Book(columns[0], columns[1], columns[2]);
        }

        throw new IllegalArgumentException("잘못된 객체 타입입니다.");
    }

    /**
     * int readSelection(int maxValue) - 사용자가 입력한 번호를 읽어 
     * 1부터 maxValue 사이이면 반환하는 메소드
     *
     * @param  int maxValue(선택할 수 있는 가장 큰 번호)
     * @return 선택한 번호, -1을 입력하거나 잘못 입력하면 -1
     */
    public int readSelection(int maxValue)
    {
        if(fileSelecter.hasNextLine()){
            try{
                int number = Integer.parseInt(fileSelecter.nextLine().trim());

                if (number == -1){ // -1은 종료 선택
                    return -1;
                }

                if (number >= 1 && number <= maxValue){
                    return number;
                }
            }
            catch(NumberFormatException e){ // 숫자가 아닌 값이나 빈 줄이 입력된 경우
                System.out.println("숫자가 아닌 값이 입력되었습니다.");
            }
        }

        System.out.println("잘못된 선택입니다. 파일등록 종료");
        return -1;
    }

    /**
     * displayBooksForLoan() : bookID 기준으로 오름차순 정렬된 대출 가능한 책을 출력하는 메소드 
     *
     */
    public void displayBooksForLoan()
    {
        System.out.println("===== 대출가능 책 목록 =====") ; 
        // Iterator 생성 ! 
        Iterator<Book> iterator = bookDB.getIterator() ; 
        int displayCount = 0 ; 
        while(iterator.hasNext()){
            Book book = iterator.next() ; 

            if (book.isOnLoan() == false){     // 책이 대출 가능한 경우 
                book.display() ;      
                displayCount ++ ; 
            }
        }     

        if (displayCount== 0){
            System.out.println("대출 가능한 책이 존재하지 않습니다") ; 
        }
        if(displayCount>0) {
            System.out.println("대출 가능한 책에 대한 모든 출력을 완료했습니다.") ; 
        }
    }

    /**
     * displayBooksOnLoan() : bookID 기준으로 오름차순 정렬된 대출중인 책을 출력하는 메소드 
     *
     */
    public void displayBooksOnLoan()
    {
        System.out.println("=====대출중인 책 목록=====") ; 
        // Iterator 생성 ! 
        Iterator<Book> iterator = bookDB.getIterator() ; 
        int displayCount = 0 ; 
        while(iterator.hasNext()){
            Book book = iterator.next() ; 

            if (book.isOnLoan() == true){     // 책이 대출중인 경우 
                book.display() ;      
                displayCount ++ ; 
            }
        }     

        if (displayCount== 0){
            System.out.println("대출중인 책이 존재하지 않습니다") ; 
        }
        if(displayCount>0) {
            System.out.println("대출중인 책에 대한 모든 출력을 완료했습니다.") ; 
        }    
    }

}