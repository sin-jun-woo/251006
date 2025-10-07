// 이 파일이 속한 패키지를 정의합니다.
package exercise.meta;

// 자바의 내장 어노테이션 관련 클래스들을 가져옵니다.
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// @Retention: 이 어노테이션의 정보가 언제까지 유지될지를 설정하는 메타-어노테이션입니다.
// RetentionPolicy.RUNTIME은 이 어노테이션 정보가 컴파일된 클래스 파일에 포함되며,
// 실행 시간(Runtime)에도 JVM에 의해 읽힐 수 있음을 의미합니다.
// 리플렉션(Reflection)을 사용해 런타임에 어노테이션 정보를 읽으려면 이 설정이 필수적입니다.
@Retention(RetentionPolicy.RUNTIME)
// @Target: 이 어노테이션을 어디에 붙일 수 있는지를 지정하는 메타-어노테이션입니다.
// ElementType.METHOD는 이 어노테이션이 '메서드'에만 적용될 수 있음을 의미합니다.
// 클래스나 필드 등 다른 곳에는 붙일 수 없습니다.
@Target(ElementType.METHOD)
// '@interface' 키워드를 사용하여 'Repeat'라는 이름의 커스텀 어노테이션을 정의합니다.
public @interface Repeat {
    // 이 어노테이션이 가질 수 있는 속성(element)을 'value'라는 이름으로 정의합니다.
    // 타입은 정수(int)입니다.
    // 사용 예: @Repeat(value = 3)
    // 속성 이름이 'value'인 경우, 값을 할당할 때 이름을 생략하고 @Repeat(3)과 같이 축약해서 사용할 수 있습니다.
    int value();
}
