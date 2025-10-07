// 이 파일이 속한 패키지를 정의합니다.
package exercise;

// 자바의 어노테이션을 정의하는 데 필요한 클래스들을 모두 가져옵니다.
import java.lang.annotation.*;

// @Retention: 이 어노테이션의 정보가 언제까지 유지될지를 설정하는 메타-어노테이션입니다.
// RetentionPolicy.RUNTIME은 이 어노테이션 정보가 컴파일된 클래스 파일에 포함되며,
// 실행 시간(Runtime)에도 JVM에 의해 읽힐 수 있음을 의미합니다.
// 리플렉션을 사용해 런타임에 어노테이션 정보를 읽으려면 이 설정이 필수적입니다.
@Retention(RetentionPolicy.RUNTIME)
// @Target: 이 어노테이션을 어디에 붙일 수 있는지를 지정하는 메타-어노테이션입니다.
// {ElementType.METHOD, ElementType.CONSTRUCTOR}는 이 어노테이션이 '메서드'와 '생성자'에만
// 적용될 수 있음을 의미합니다.
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
// @Documented: 이 어노테이션을 사용한 요소의 Javadoc 문서에 어노테이션 정보가 포함되도록 합니다.
@Documented
// '@interface' 키워드를 사용하여 'MyAnnotation'이라는 이름의 커스텀 어노테이션을 정의합니다.
public @interface MyAnnotation {

    // 이 어노테이션이 가질 수 있는 속성(element) 'name'을 정의합니다.
    // 타입은 String이며, 기본값이 없으므로 이 어노테이션을 사용할 때 반드시 값을 지정해야 합니다.
    // 사용 예: @MyAnnotation(name = "someName")
    String name();

    // 'count'라는 이름의 속성을 정의합니다. 타입은 int입니다.
    // 'default 0'은 이 속성의 기본값을 0으로 설정한다는 의미입니다.
    // 따라서 이 어노테이션을 사용할 때 'count' 값을 생략하면 자동으로 0이 사용됩니다.
    int count() default 0;
}
