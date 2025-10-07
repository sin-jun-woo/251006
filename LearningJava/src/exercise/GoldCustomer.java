// 이 파일이 속한 패키지를 정의합니다.
package exercise;

// 'Customer' 클래스를 상속받는 'GoldCustomer' 클래스를 정의합니다.
// 'extends' 키워드는 상속 관계를 나타내며, GoldCustomer는 Customer의 모든 필드와 메서드를 물려받습니다.
public class GoldCustomer extends Customer {

    // GOLD 등급 고객에게만 적용될 할인율을 저장하는 필드입니다.
    double discountRatio;

    // GoldCustomer 객체를 생성하고 초기화하는 생성자입니다. 고객 이름을 매개변수로 받습니다.
    public GoldCustomer(String name) {
        // 부모 클래스(Customer)의 static 변수인 serialNum을 사용하여 고객 ID를 자동으로 생성하고, serialNum 값을 1 증가시킵니다.
        this.customerID = "Customer" + Customer.serialNum++;
        // 매개변수로 받은 이름으로 고객 이름을 설정합니다.
        this.customerName = name;
        // 고객 등급을 "GOLD"로 고정합니다.
        this.customerGrade = "GOLD";
        // 초기 보너스 포인트를 0으로 설정합니다.
        this.bonusPoint = 0;
        // 보너스 적립 비율을 3%로 설정합니다. (부모 클래스의 bonusRatio 값을 덮어씁니다)
        this.bonusRatio = 0.03;
        // 할인율을 3%로 설정합니다.
        this.discountRatio = 0.03;
    }

    // @Override: 이 메서드가 부모 클래스인 Customer의 메서드를 재정의(Override)했음을 나타냅니다.
    @Override
    // @Deprecated: 이 메서드가 더 이상 사용되지 않거나 다른 방법으로 대체되어야 함을 나타내는 어노테이션입니다.
    // 컴파일 시 경고를 발생시켜 개발자에게 알려주는 역할을 합니다.
    @Deprecated
    public int calculatePrice(int price) {
        // 1. 원가(price)에서 할인율(discountRatio)만큼 할인된 금액을 계산하여 price 변수에 다시 할당합니다.
        price -= price * discountRatio;
        // 2. 할인된 가격을 기준으로 보너스 포인트를 계산하여 누적합니다.
        this.bonusPoint += price * bonusRatio;
        // 3. 최종 계산된 가격(할인 적용가)을 반환합니다.
        return price;
    }
}