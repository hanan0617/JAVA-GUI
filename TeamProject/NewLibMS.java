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
 * @author (2025957072 강서윤, 2025320018 진시원)
 * @version (2026-11-23)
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
        this.borrowerDB = new LibDB() ;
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
     * 생성하는 메소드 
     *
     * @param     학번 (studentId) , 책 등록 번호 (bookID)
     * @return    대출 객체 (Loan)
     */
    public void borrowBook(String borrowerID , String bookID)
    {
        // 이용자, 책이 시스템에 존재하는지 찾기 
        Borrower borrower = borrowerDB.findElement(borrowerID) ; 
        Book book = bookDB.findElement(bookID) ;

        if (borrower == null) {
            System.out.println("등록되지 않은 이용자입니다. 대출이 불가능합니다. ") ;         
        } 

        if(book == null) {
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

                    System.out.println("대출이 성공적으로 완료되었습니다 ! ") ; 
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
     * @return    책 객체(Book)
     */
    public void registerBook(String title , String author, String bookID)
    {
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
     * @param    책 등록 번호 (bookID)
     * @return   책 객체 (Book)
     */
    public void registerBorrower(String name, String borrowerID) 
    {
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

                // 이용자, 대출일 찾기 
                Borrower borrower = loan.getBorrower() ; 
                LocalDate loanDate = loan.getLoanDate() ; 

                // 반납 객체 생성 
                ReturnObject returnObject = new ReturnObject(borrower.getID(), bookID,loanDate) ; 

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
        File[] files = disPlay(folderPath);
        if(files.length == 0){
            System.out.println("선택하신 폴더가 비어있습니다.");
            return ;
        }

        System.out.print("등록할 파일 번호(-1일 경우 종료) : ");
        int fileNumber = readSelection(files.length);

        if(fileNumber == -1){
            System.out.println("파일 등록을 종료합니다.");
            return;
        }

        File file = files[fileNumber - 1];

        BufferedReader reader = openFile(file.getPath());

        if(reader == null){
            System.out.println("파일 등록 오류.");
            return;
        }

        System.out.print("등록할 파일의 종류 번호(1 : 이용자, 2 : 책, -1 : 종료) : ");
        int type = readSelection(2);
        try{
            if(type == 1) {
                registerEliments(reader, borrowerDB, Borrower.class);
            }
            else if(type == 2){
                registerEliments(reader, bookDB, Book.class);
            }
        }
        catch(IOException e){

        }
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public File[] disPlay(String folderPath)
    {
        File folder =new File(folderPath);
        File[] files = folder.listFiles(file -> file.isFile());

        Arrays.sort(files);
        for (int i = 0;i < files.length;i++){
            System.out.println((i + 1) + ". " + files[i].getName());
        }
        return files;
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public BufferedReader openFile(String filePath)
    {
        try{
            return new BufferedReader(new InputStreamReader(new FileInputStream(filePath)));
        }catch(FileNotFoundException e){
            return null;
        }        
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public <T extends Element> void registerEliments(BufferedReader reader,
    LibDB<T> db, Class<T> type) throws IOException
    {
        int counts = 0;
        int lineNumber = 0;

        int expectedColumns = (type == Borrower.class) ? 2 : 3;

        String line;
        while((line = reader.readLine()) != null){
            lineNumber++;
            if(lineNumber  == 1 && line.startsWith("\uFEFF")){
                line = line.substring(1);
            }
            String[] columns = line.split(",",-1);

            if (!isValidLine(columns, expectedColumns)){
                System.out.println(lineNumber + "번째 줄 형식오류");
                continue;
            }

            String id = columns[expectedColumns - 1];

            if(db.checkLine(id)){
                System.out.println(lineNumber + "번째 줄 이미 존재하는 객체입니다. (" 
                    + id + ")");
                continue;
            }

            T element = createElement(columns, type);

            db.saveElement(element);
        }
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public boolean isValidLine(String[] columns, int expectedColumns)
    {
        if(columns.length != expectedColumns){
            return false;
        }

        for(int i = 0; i < columns.length; i++){
            columns[i] = columns[i].trim();

            if(columns[i].isEmpty()){
                return false;
            }
        }

        return true;
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public <T extends Element> T createElement(String[] columns, Class<T> type)
    {
        if(type == Borrower.class){
            return type.cast(new Borrower(columns[0], columns[1]));
        }
        if(type == Book.class){
            return type.cast(new Book(columns[0], columns[1], columns[2]));
        }
        return null;
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public int readSelection(int maxValue)
    {
        if(fileSelecter.hasNextLine()){
            int number = Integer.parseInt(fileSelecter.nextLine().trim());

            if (number >= 1 && number <= maxValue){
                return number;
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
     * displayBooksForLoan() : bookID 기준으로 오름차순 정렬된 대출중인 책을 출력하는 메소드 
     *
     */
    public void displayBooksOnLoan()
    {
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