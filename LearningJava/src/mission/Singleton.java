// 이 파일이 속한 패키지를 정의합니다.
package mission;

// 자바의 어노테이션을 정의하는 데 필요한 클래스들을 가져옵니다.
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// @Target: 이 어노테이션을 어디에 붙일 수 있는지를 지정하는 메타-어노테이션입니다.
// {ElementType.METHOD, ElementType.TYPE}은 이 어노테이션이 '메서드'와 '타입(클래스, 인터페이스 등)'에
// 적용될 수 있음을 의미합니다.
@Target({ElementType.METHOD, ElementType.TYPE})
// @Retention: 이 어노테이션의 정보가 언제까지 유지될지를 설정하는 메타-어노테이션입니다.
// RetentionPolicy.RUNTIME은 이 어노테이션 정보가 컴파일된 클래스 파일에 포함되며,
// 실행 시간(Runtime)에도 JVM에 의해 읽힐 수 있음을 의미합니다.
// 리플렉션을 사용해 런타임에 어노테이션 정보를 읽으려면 이 설정이 필수적입니다.
@Retention(RetentionPolicy.RUNTIME)
// '@interface' 키워드를 사용하여 'Singleton'이라는 이름의 커스텀 어노테이션을 정의합니다.
public @interface Singleton {
    // 이 어노테이션이 가져야 할 속성(element)으로 'name'을 정의합니다.
    // 타입은 String이며, 이 어노테이션을 사용할 때는 반드시 name 값을 지정해야 합니다.
    // 이 name은 생성된 싱글톤 객체를 식별하는 고유한 키(key)로 사용될 것입니다.
    // 사용 예: @Singleton(name = "book")
    String name();
}