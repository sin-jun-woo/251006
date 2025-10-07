// 이 파일이 속한 패키지를 정의합니다.
package exercise;

// Customer 클래스들의 기능을 테스트하기 위한 클래스입니다.
public class CustomerTest {

    // Java 애플리케이션의 시작점(entry point)인 main 메서드입니다.
    public static void main(String[] args) {

        // 'GoldCustomer' 클래스의 인스턴스(객체)를 생성합니다.
        // 생성자에 "이순신"이라는 이름을 전달하여 고객 객체를 초기화합니다.
        // 'GoldCustomer'는 'Customer'를 상속받은 하위 클래스일 것으로 추정됩니다.
        GoldCustomer customer = new GoldCustomer("이순신");

        // 생성된 customer 객체의 calculatePrice 메서드를 호출하여 가격을 계산합니다.
        // 인자로 100을 전달하여, 원가가 100일 때의 최종 가격을 계산하도록 요청합니다.
        // 'GoldCustomer' 클래스에 재정의된(overridden) 할인 로직이 적용될 것입니다.
        long price = customer.calculatePrice(100);

        // 계산된 최종 가격(price)을 콘솔에 출력합니다.
        System.out.println("price : " + price);
    }
}
