// 이 파일이 속한 패키지를 정의합니다.
package exercise;

// @FunctionalInterface 어노테이션은 이 인터페이스가 '함수형 인터페이스'임을 명시적으로 나타냅니다.
// 함수형 인터페이스는 단 하나의 추상 메서드(abstract method)만을 가질 수 있습니다.
// 만약 두 개 이상의 추상 메서드를 선언하면 컴파일 오류가 발생하여 실수를 방지해줍니다.
// 이 인터페이스는 주로 람다(Lambda) 표현식이나 메서드 참조(Method Reference)를 위해 사용됩니다.
@FunctionalInterface
public interface StringNum {
    // 이 인터페이스가 가지는 유일한 추상 메서드입니다.
    // 문자열(String) 하나를 매개변수로 받아 특정 동작을 수행하며, 반환 값은 없습니다(void).
    // 이 메서드의 실제 구현은 이 인터페이스를 사용하는 람다식에서 정의됩니다.
    void printString(String s);
}