// 이 파일이 속한 패키지를 정의합니다. 클래스들을 관련 있는 것끼리 묶어 관리하는 역할을 합니다.
package org.example.person;

// 'Person'이라는 이름의 public 클래스를 정의합니다. 'public'이므로 다른 패키지에서도 이 클래스를 사용할 수 있습니다.
public class Person {
    // 'private' 접근 제어자는 이 필드들이 Person 클래스 내부에서만 접근 가능하도록 제한합니다.
    // 이는 객체의 데이터를 외부에서 직접 수정하는 것을 막아 데이터의 무결성을 지키는 '캡슐화(Encapsulation)' 원칙을 따르는 것입니다.
    private String fullName;
    private int years;

    // 기본 생성자(Default Constructor)입니다.
    // 매개변수가 없으며, 'new Person()'과 같이 객체를 생성할 때 호출됩니다.
    // 클래스에 다른 생성자가 없다면 컴파일러가 자동으로 추가해주지만, 명시적으로 작성하는 것이 좋은 습관입니다.
    public Person() {
    }

    // 'fullName' 필드의 값을 반환하는 'getter' 메서드입니다.
    // 외부에서 'fullName' 값을 읽을 수 있도록 해줍니다.
    public String getFullName() {
        return fullName;
    }

    // 'fullName' 필드의 값을 설정하는 'setter' 메서드입니다.
    // 외부로부터 'fullName' 값을 받아와서 객체의 'fullName' 필드에 할당합니다.
    // 'this.fullName'은 클래스의 멤버 변수를 가리키고, 'fullName'은 메서드의 매개변수를 가리킵니다.
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    // 'years' 필드의 값을 반환하는 'getter' 메서드입니다.
    public int getYears() {
        return years;
    }

    // 'years' 필드의 값을 설정하는 'setter' 메서드입니다.
    public void setYears(int years) {
        this.years = years;
    }

    // Object 클래스의 toString() 메서드를 재정의(Override)합니다.
    // '@Override' 어노테이션은 이 메서드가 상위 클래스의 메서드를 재정의한 것임을 컴파일러에게 알려주는 역할을 합니다.
    // 이 메서드 덕분에 System.out.println(person)과 같이 객체를 출력할 때,
    // 메모리 주소 대신 "Person{fullName='...', years=...}" 형태의 의미 있는 문자열이 출력됩니다.
    @Override
    public String toString() {
        return "Person{" +
                "fullName='" + fullName + '\'' +
                ", years=" + years +
                '}';
    }
}