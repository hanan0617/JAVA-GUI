import TeamProject.*;
import GraphicalUserInterface.*;
/**
 * MyApp 도서관 시스템의 GUI 프로그램을 실행 시키는 클래스 
 *
 * @author (2025320018 진시원)
 * @version (2026.12.10)
 */
public class MyApp
{
    public static void main(String[] args){
        NewLibMS library = new NewLibMS();
        new MyFrame(library);
    }
}