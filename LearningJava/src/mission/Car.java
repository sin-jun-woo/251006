// 이 파일이 속한 패키지를 정의합니다.
package mission;

// 'Car'라는 이름의 public 클래스를 정의합니다.
public class Car {
    // 'private' 접근 제어자를 사용하여 필드들이 클래스 외부에서 직접 접근되는 것을 막습니다. (캡슐화)
    private int year;
    // 자동차의 연식을 저장하는 정수형 필드
    private String color;
    // 자동차의 색상을 저장하는 문자열 필드

    // 기본 생성자(Default Constructor)입니다.
    // 매개변수 없이 'new Car()'와 같이 객체를 생성할 때 호출됩니다.
    public Car() {
    }

    // 연식(year)과 색상(color)을 매개변수로 받아 필드를 초기화하는 생성자입니다.
    public Car(int year, String color) {
        // 'this.year'는 이 클래스의 멤버 변수(필드)를 가리키고,
        // 오른쪽에 있는 'year'는 생성자의 매개변수를 가리킵니다.
        this.year = year;
        this.color = color;
    }

    // 자동차를 주행하는 동작을 나타내는 메서드입니다.
    // 연식 정보를 포함한 메시지를 콘솔에 출력합니다.
    public void drive() {
        System.out.println(year + "년식 자동차를 주행합니다.");
    }

    // 자동차의 시동을 끄는 동작을 나타내는 메서드입니다.
    // 연식 정보를 포함한 메시지를 콘솔에 출력합니다.
    public void stopEngine() {
        System.out.println(year + "년식 자동차의 시동을 끕니다.");
    }

    // 자동차의 연식과 색상 정보를 콘솔에 출력하는 메서드입니다.
    public void showInfo() {
        System.out.println("이 차의 년식: " + year + "이고, 색상은 " + color + "입니다.");
    }

}