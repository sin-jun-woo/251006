// 이 파일이 속한 패키지를 정의합니다.
package exercise;

// Serializable 인터페이스를 구현하기 위해 import 합니다.
// Serializable은 객체를 파일에 저장하거나 네트워크로 전송할 수 있도록 '직렬화'가 가능함을 표시하는 마커 인터페이스입니다.
import java.io.Serializable;

// 'Customer'라는 이름의 public 클래스를 정의하며, Serializable 인터페이스를 구현합니다.
public class Customer implements Serializable {

    // 'static' 키워드가 붙은 클래스 변수입니다. 모든 Customer 객체가 이 변수를 공유합니다.
    // 고객 ID를 자동으로 생성할 때 사용될 수 있습니다.
    public static int serialNum = 1;
    // 'static final'은 클래스에 속하는 상수를 정의할 때 사용합니다.
    // 이 값은 프로그램 실행 중에 절대 변경되지 않습니다.
    public static final int FINAL_VALUE = 5;

    // 인스턴스 변수(필드)들을 선언합니다. 각 Customer 객체는 자신만의 값을 가집니다.
    public String customerID;
    // 고객 ID (public: 어디서든 접근 가능)
    protected String customerName;
    // 고객 이름 (protected: 같은 패키지 또는 상속받은 클래스에서 접근 가능)
    protected String customerGrade;
    // 고객 등급

    int bonusPoint;
    // 보너스 포인트 (접근 제어자 없음: 같은 패키지 내에서만 접근 가능, 'package-private')
    double bonusRatio;
    // 보너스 적립 비율

    // Object 클래스의 equals() 메서드를 재정의(Override)합니다.
    @Override
    // @MyAnnotation: 사용자가 직접 정의한 커스텀 어노테이션입니다.
    // 'name' 속성에 "Equal"이라는 값을 주어 이 메서드에 대한 추가 정보(메타데이터)를 제공합니다.
    @MyAnnotation(name = "Equal")
    public boolean equals(Object obj) {
        // 비교 대상 객체(obj)가 null이면 false를 반환합니다.
        if (obj == null) return false;
        // obj가 Customer 타입의 인스턴스인지 확인합니다.
        if (obj instanceof Customer){
            // 안전하게 Customer 타입으로 형변환합니다.
            Customer customer = (Customer) obj;
            // 두 객체의 customerID가 같으면 동일한 고객으로 간주하고 true를 반환합니다.
            return customer.customerID == this.customerID;
        }
        else {
            // Customer 타입이 아니면 false를 반환합니다.
            return false;
        }
    }

    // Object 클래스의 toString() 메서드를 재정의합니다.
    @Override
    public String toString() {
        // 객체를 System.out.println() 등으로 출력할 때, 이 형식에 맞는 문자열이 반환됩니다.
        return String.format("(ID: %s, 이름: %s) 님의 등급은 %s 이며, 보너스 포인트는 %d ", this.customerID, this.customerName, this.customerGrade, this.bonusPoint);
    }


    /**
     * Javadoc 주석입니다. 이 메서드의 기능, 매개변수, 반환값 등을 설명합니다.
     * @param price int 물건의 가격
     * @return int 마지막 계산된 가격
     */
    @MyAnnotation(name = "가격 계산하기")
    public int calculatePrice(int price){
        // 물건 가격과 보너스 비율을 곱하여 보너스 포인트를 계산하고 누적합니다.
        this.bonusPoint += price * bonusRatio;
        // 받은 가격을 그대로 반환합니다. (할인 로직은 하위 클래스에서 구현될 수 있습니다)
        return price;
    }

    // 고객 정보를 문자열로 반환하는 메서드입니다. (toString()과 내용이 동일합니다)
    public String showCustomerInfo(){
        return String.format("(ID: %s, 이름: %s) 님의 등급은 %s 이며, 보너스 포인트는 %d ", this.customerID, this.customerName, this.customerGrade, this.bonusPoint);
    }

    // 기본 생성자(Default Constructor)입니다. 매개변수가 없습니다.
    public Customer() {
    }

    // 커스텀 어노테이션을 생성자에도 적용할 수 있습니다.
    @MyAnnotation(name = "생성자")
    // 고객 ID와 이름을 받는 생성자입니다.
    public Customer(String customerID, String name){
        // 'this()'를 사용하여 다른 생성자를 호출합니다.
        // 여기서는 모든 필드를 초기화하는 생성자를 호출하여 코드 중복을 줄입니다.
        this(customerID, name, "SILVER", 0, 0.01);
    }

    // 이름만 받는 생성자입니다.
    public Customer(String name){
        // 고객 ID는 static 변수인 serialNum을 사용하여 자동으로 생성하고, 그 값을 1 증가시킵니다.
        this("Customer" + serialNum++, name, "SILVER", 0, 0.01);
    }

    // 모든 필드를 초기화하는 생성자입니다.
    public Customer(String customerID, String customerName,
                    String customerGrade, int bonusPoint, double bonusRatio) {
        // 'this.필드명'은 인스턴스 변수를, 그냥 '필드명'은 매개변수를 가리킵니다.
        this.customerID = customerID;
        this.customerName = customerName;
        this.customerGrade = customerGrade;
        this.bonusPoint = bonusPoint;
        this.bonusRatio = bonusRatio;
    }

    /**
     * 고객 이름을 설정하는 setter 메서드입니다.
     * @param customerName String 고객 이름
     */
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

}