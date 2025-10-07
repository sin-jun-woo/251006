// 이 파일이 속한 패키지를 정의합니다.
package exercise.meta;

// AnnotationUtils에 의해 처리될 대상 클래스입니다.
// 이 클래스의 메서드들에는 커스텀 어노테이션인 @Repeat가 사용되었습니다.
public class MyClass {

    // @Repeat 어노테이션을 printMessage() 메서드에 적용합니다.
    // 'value = 20'은 이 메서드를 20번 반복 실행하라는 의미의 메타데이터입니다.
    // AnnotationUtils 클래스가 리플렉션을 통해 이 값을 읽어서 실제 반복 실행을 처리합니다.
    @Repeat(value = 20)
    public void printMessage() {
        // 콘솔에 "Hello, world!" 메시지를 출력하는 간단한 메서드입니다.
        System.out.println("Hello, world!");
    }

    // @Repeat 어노테이션을 foo() 메서드에 적용합니다.
    // 'value = 10'은 이 메서드를 10번 반복 실행하라는 의미입니다.
    @Repeat(value = 10)
    public void foo() {
        // 콘솔에 "This is another method." 메시지를 출력하는 메서드입니다.
        System.out.println("This is another method.");
    }

}