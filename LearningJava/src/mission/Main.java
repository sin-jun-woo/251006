// 이 파일이 속한 패키지를 정의합니다.
package mission;

// 자바 리플렉션(Reflection) 관련 예외 클래스를 가져옵니다.
// main 메서드에서 throws 키워드를 사용한 것으로 보아, 내부적으로 리플렉션을 사용하는
// SingletonContext에서 예외가 발생할 수 있음을 암시합니다.
import java.lang.reflect.InvocationTargetException;

// 메인 클래스입니다.
public class Main {

    // Java 애플리케이션의 시작점(entry point)인 main 메서드입니다.
    // 'throws' 키워드는 메서드 내에서 발생하는 특정 예외들을 직접 처리하지 않고,
    // 이 메서드를 호출한 쪽(여기서는 JVM)으로 처리를 위임하겠다는 의미입니다.
    public static void main(String[] args) throws InvocationTargetException, IllegalAccessException {
        // 1. 싱글톤 객체들을 어떻게 생성할지 정의한 설정 클래스의 인스턴스를 만듭니다.
        SingletonConfig singletonConfig = new SingletonConfig();

        // 2. SingletonContext의 정적(static) 메서드를 호출하여 싱글톤 객체들을 생성하고 컨테이너에 등록합니다.
        // 이 메서드는 singletonConfig 객체 내부를 분석하여, 특정 어노테이션(@Singleton)이 붙은 메서드를 찾아 실행할 것으로 예상됩니다.
        SingletonContext.executeMethodsBySingletonAnnotation(singletonConfig);
        // 3. 설정 객체를 컨텍스트에 전달합니다. (현재 코드에서는 이 라인의 명확한 역할은 보이지 않습니다.)
        SingletonContext.setConfig(singletonConfig);

        // 4. SingletonContext에서 이름("book")으로 등록된 싱글톤 객체를 가져옵니다.
        Book book = (Book) SingletonContext.getSingleton("book");
        // 5. 같은 이름으로 객체를 다시 요청합니다. 싱글톤이므로 'book'과 동일한 객체가 반환되어야 합니다.
        Book bookCopy1 = (Book) SingletonContext.getSingleton("book");
        Book bookCopy2 = (Book) SingletonContext.getSingleton("book");

        // 6. 다른 이름("book2")으로 등록된 싱글톤 객체를 가져옵니다.
        Book book2 = (Book) SingletonContext.getSingleton("book2");

        // 7. 이름으로 등록된 다른 종류의 싱글톤 객체(Car)들을 가져옵니다.
        Car redCar = (Car) SingletonContext.getSingleton("car");
        Car yellowCar = (Car) SingletonContext.getSingleton("car3");
        Car yellowCar2 = (Car) SingletonContext.getSingleton("car3");

        // 8. 가져온 객체들의 메서드를 호출하여 상태를 확인합니다.
        book.displayInfo();
        bookCopy1.displayInfo();
        bookCopy2.displayInfo();

        // 9. 'book'과 'bookCopy1'이 같은 메모리 주소를 가리키는 동일한 객체인지 확인합니다.
        // 싱글톤 패턴이므로 true가 출력되어야 합니다.
        System.out.println("두 객체는 같나요? " + ( book == bookCopy1 ) );

        // 10. 다른 책 객체의 정보를 출력합니다.
        book2.displayInfo();

        // 11. 자동차 객체들의 정보를 출력합니다.
        redCar.showInfo();
        yellowCar.showInfo();
        yellowCar2.showInfo();

        // 12. 'redCar'와 'yellowCar'가 다른 객체인지 확인합니다. (false가 예상됨)
        System.out.println("두 객체는 같나요? " + ( redCar == yellowCar ) );
        // 13. 'yellowCar'와 'yellowCar2'가 동일한 객체인지 확인합니다. (true가 예상됨)
        System.out.println("두 객체는 같나요? " + ( yellowCar == yellowCar2 ) );
    }

}