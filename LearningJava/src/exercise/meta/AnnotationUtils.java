// 이 파일이 속한 패키지를 정의합니다.
package exercise.meta;

// 자바 리플렉션과 어노테이션 관련 API를 가져옵니다.
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

// 어노테이션 관련 유틸리티 기능을 제공하는 클래스입니다.
public class AnnotationUtils {
    // @Repeat 어노테이션이 붙은 메서드를 찾아서 실행하는 정적(static) 메서드입니다.
    // 매개변수로 받은 객체(object) 내부를 검사합니다.
    public static void executeMethodsByRepeatAnnotation(Object object) {
        // 1. 리플렉션을 사용하여 객체의 클래스 정보를 가져옵니다.
        // Class 객체는 클래스의 모든 메타데이터(필드, 메서드, 생성자, 어노테이션 등)에 접근할 수 있는 통로입니다.
        Class<?> clazz = object.getClass();

        // 2. 클래스에 선언된 모든 메서드(public, protected, private 등)의 목록을 가져옵니다.
        Method[] methods = clazz.getDeclaredMethods();

        // 3. 가져온 모든 메서드를 하나씩 순회합니다.
        for (Method method : methods) {
            // 4. 현재 메서드에 직접 적용된 모든 어노테이션의 목록을 가져옵니다.
            Annotation[] annotations = method.getDeclaredAnnotations();

            // 5. 가져온 모든 어노테이션을 하나씩 순회합니다.
            for (Annotation annotation : annotations) {
                // 6. 현재 어노테이션이 우리가 찾고 있는 'Repeat' 타입의 어노테이션인지 확인합니다.
                if (annotation instanceof Repeat) {
                    // 7. 'Repeat' 어노테이션이 맞다면, 해당 타입으로 형변환합니다.
                    Repeat repeatAnnotation = (Repeat) annotation;

                    // 8. 어노테이션에 설정된 'value' 값을 가져옵니다. (예: @Repeat(3) 이라면 3을 가져옴)
                    int repeatCount = repeatAnnotation.value();

                    // 9. 어노테이션의 'value' 값만큼 반복문을 실행합니다.
                    for (int i = 0; i < repeatCount; i++) {
                        try {
                            // 10. 리플렉션의 invoke() 메서드를 사용하여 현재 메서드를 동적으로 실행합니다.
                            // method.invoke(object)는 'object.method()'를 코드로 직접 호출하는 것과 같은 효과를 냅니다.
                            method.invoke(object);
                        } catch (Exception e) {
                            // 메서드 실행 중 예외가 발생하면 스택 트레이스를 출력합니다.
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
    }

}