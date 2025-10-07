// 이 파일이 속한 패키지를 정의합니다.
package mission;

// 'Book'이라는 이름의 public 클래스를 정의합니다.
public class Book {
    // 'private' 접근 제어자를 사용하여 필드들이 클래스 외부에서 직접 접근되는 것을 막습니다. (캡슐화)
    private String title;
    // 책의 제목을 저장하는 문자열 필드
    private String author;
    // 책의 저자를 저장하는 문자열 필드

    // 기본 생성자(Default Constructor)입니다.
    // 매개변수 없이 'new Book()'과 같이 객체를 생성할 때 호출됩니다.
    public Book() {
    }

    // 제목(title)과 저자(author)를 매개변수로 받아 필드를 초기화하는 생성자입니다.
    public Book(String title, String author) {
        // 'this.title'은 이 클래스의 멤버 변수(필드)를 가리키고,
        // 오른쪽에 있는 'title'은 생성자의 매개변수를 가리킵니다.
        this.title = title;
        this.author = author;
    }

    // 책의 정보를 콘솔에 출력하는 메서드입니다.
    public void displayInfo() {
        System.out.println("책 제목: " + title + "이고, 작가는 " + author + "입니다.");
    }

// 추가적인 메서드들을 정의할 수 있습니다.
}