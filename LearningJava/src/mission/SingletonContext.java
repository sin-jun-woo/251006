package mission;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

// 싱글톤 객체들을 관리하는 컨텍스트(저장소 및 관리자) 클래스입니다.
public class SingletonContext {

    // 싱글톤 객체 생성 방법을 정의한 설정 클래스(SingletonConfig)의 인스턴스를 저장할 정적(static) 필드입니다.
    private static SingletonConfig config;
    // 싱글톤의 이름(String)과 해당 싱글톤 객체를 생성하는 메서드(Method)를 매핑하여 저장하는 맵입니다.
    // 이 맵은 초기화 시점에 채워집니다.
    private static Map<String, Method> singletonMap = new HashMap<>();
    // 실제 생성된 싱글톤 객체들을 저장하는 맵(캐시)입니다.
    // 싱글톤의 이름(String)과 생성된 객체(Object)를 매핑합니다.
    private static Map<String, Object> singletonObjectMap = new HashMap<>();

    // 외부에서 설정(config) 객체를 주입하기 위한 정적(static) 세터(setter) 메서드입니다.
    public static void setConfig(SingletonConfig config) {
        SingletonContext.config = config;
    }

    // 이름(name)으로 싱글톤 객체를 조회하는 메서드입니다.
    // 'synchronized' 키워드는 이 메서드가 여러 스레드에서 동시에 호출될 때 발생할 수 있는 문제를 방지합니다. (스레드 안전성 확보)
    static synchronized Object getSingleton(String name) throws InvocationTargetException, IllegalAccessException {
        // 1. 먼저 싱글톤 객체 캐시(singletonObjectMap)에서 해당 이름의 객체가 이미 생성되었는지 확인합니다.
        Object singletonObject = singletonObjectMap.get(name);

        // 2. 만약 객체가 캐시에 없다면 (null 이라면), 즉 처음으로 요청된 것이라면 객체를 생성합니다.
        if (singletonObject == null){
            // 2-1. singletonMap에서 이름에 해당하는 '생성 메서드'를 가져옵니다.
            // 2-2. 리플렉션의 invoke()를 사용하여 해당 메서드를 실행(호출)합니다. config 객체에 속한 메서드이므로 config를 인자로 전달합니다.
            // 2-3. 메서드 실행 결과로 반환된 객체(새로 생성된 싱글톤 인스턴스)를 singletonObject 변수에 저장합니다.
            singletonObject = singletonMap.get(name).invoke(config);
            // 2-4. 새로 생성된 객체를 캐시에 저장하여, 다음 요청부터는 이 객체를 재사용하도록 합니다.
            singletonObjectMap.put(name, singletonObject);
        }
        // 3. 캐시에서 찾았거나 새로 생성한 싱글톤 객체를 반환합니다.
        return singletonObject;
    }

    // 설정 객체(object)를 분석하여 @Singleton 어노테이션이 붙은 메서드들을 찾아 등록하는 메서드입니다.
    public static void executeMethodsBySingletonAnnotation(Object object) {
        // 1. 리플렉션을 사용하여 설정 객체의 클래스 정보를 가져옵니다.
        Class<?> clazz = object.getClass();
        // 2. 클래스에 선언된 모든 메서드 목록을 가져옵니다.
        Method[] methods = clazz.getDeclaredMethods();

        // 3. 모든 메서드를 순회합니다.
        for (Method method : methods) {
            // 4. 각 메서드에 적용된 모든 어노테이션 목록을 가져옵니다.
            Annotation[] annotations = method.getDeclaredAnnotations();

            // 5. 모든 어노테이션을 순회합니다.
            for (Annotation annotation : annotations) {
                // 6. 어노테이션이 @Singleton 타입인지 확인합니다.
                if (annotation instanceof Singleton) {
                    // 7. @Singleton 어노테이션으로 형변환합니다.
                    Singleton singletonAnnotation = (Singleton) annotation;
                    // 8. 어노테이션에 설정된 이름(name) 값을 가져옵니다. (예: "book")
                    String name = singletonAnnotation.name();
                    // 9. 싱글톤의 이름과 해당 객체를 생성하는 '메서드' 자체를 singletonMap에 등록합니다.
                    // (이 시점에서는 메서드를 실행하지 않고, 정보만 저장해 둡니다 - 지연 로딩 준비)
                    singletonMap.put(name, method);
                }
            }
        }
    }

}