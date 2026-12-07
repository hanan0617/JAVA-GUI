package TeamProject.DataBase;
import TeamProject.DB_Elements.*;
import java.util.*;

/**
 * LibDB 추상클래스 Element를 상속상속 받는 클래스(Borrower와 Book)의 객체를 
 * 보관하는 DB를 만드는 클래스
 *
 * @author (2025320018 진시원)
 * @version (2026.11.23)
 */
public class LibDB<E extends Element>
{
    private TreeSet<E> db;

    /**
     * LibDB 클래스의 객체 생성자
     */
    public LibDB()
    {
        this.db = new TreeSet<E>();
    }

    /**
     * E findElement(String ID) - 고유번호로 객체를 찾아 반환하는 메소드
     *
     * @param  고유 번호(예시: 학번, 책 등록번호)
     * @return 고유번호를 가진 객체, 없다면 null
     */
    public E findElement(String ID)
    {
        for (E element : db){
            if(element.getID().equals(ID)){
                System.out.println("검색에 성공했습니다.");
                return element;
            }
        }
        System.out.println("존재하지 않는 아이디입니다.");
        return null;
    }

    /**
     * void saveElement(E element) - 데이터 베이스에 데이터를 저장하는 메소드
     *
     * @param  저장할 객체
     */
    public void saveElement(E element)
    {
        if (element != null){
            db.add(element);
            System.out.println(element + " 성공적으로 등록했습니다.") ;
        }
        else{
            System.out.println("해당 객체는 존재하지 않습니다.");
        }
    }

    /**
     * boolean checkLine(String ID) - 아이디 번호가 있는지 확인하는 메소드
     *
     * @param  String ID(등록할 책의 아이디, 예시: 학번, 책의 등록번호)
     * @return 해당 아이디가 존재하면 true, 미존재하면 false
     */
    public boolean checkLine(String ID)
    {
        for (E element : db){
            if (element.getID().equals(ID)){
                return true;
            }
        }
        return false;
    }

    /**
     * DB에 저장된 요소를 순회하는 iterator 반환하는 메소드 
     *
     * @return    Iterator<E> - 저장된 요소를 순회하는 반복자 
     */
    public Iterator<E> getIterator()
    {
        return db.iterator() ; 
    }


}