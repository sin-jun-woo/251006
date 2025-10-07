// 이 파일이 속한 패키지를 정의합니다.
package exercise.meta;

// 어노테이션을 테스트하기 위한 메인 클래스입니다.
public class AnnotationTest {

    // Java 애플리케이션의 시작점(entry point)인 main 메서드입니다.
    public static void main(String[] args) {
        // 1. MyClass의 인스턴스(객체)를 생성합니다.
        // 이 객체는 내부에 특정 어노테이션이 적용된 메서드를 가지고 있을 것으로 예상됩니다.
        MyClass myObj = new MyClass();

        // 2. AnnotationUtils 클래스의 정적(static) 메서드를 호출합니다.
        // 메서드 이름(executeMethodsByRepeatAnnotation)으로 보아,
        // 전달된 myObj 객체에서 @Repeat 어노테이션이 붙은 메서드들을 찾아서 실행하는 역할을 할 것으로 보입니다.
        // 이처럼 런타임에 클래스의 구조(메서드, 필드, 어노테이션 등)를 분석하고 조작하는 기술을 '리플렉션'이라고 합니다.
        AnnotationUtils.executeMethodsByRepeatAnnotation(myObj);
    }
}