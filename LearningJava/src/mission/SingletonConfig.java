// 이 파일이 속한 패키지를 정의합니다.
package mission;

// 싱글톤 객체들의 생성 방법을 정의하는 설정 클래스입니다.
public class SingletonConfig {

    // @Singleton 어노테이션은 이 메서드가 싱글톤 객체를 생성하는 팩토리(Factory) 메서드임을 나타냅니다.
    // name = "book"은 생성된 Book 객체를 "book"이라는 이름(키)으로 싱글톤 컨테이너에 등록하라는 의미입니다.
    @Singleton(name = "book")
    public Book makeBook(){
        // "title", "author"를 가진 새로운 Book 객체를 생성하여 반환합니다.
        // 이 객체는 컨테이너에 의해 단 하나만 유지됩니다.
        return new Book("title", "author");
    }

    // "book2"라는 이름으로 또 다른 Book 싱글톤 객체를 등록합니다.
    @Singleton(name = "book2")
    public Book makeBook2(){
        // "title2", "author2"를 가진 새로운 Book 객체를 생성하여 반환합니다.
        return new Book("title2", "author2");
    }

    // "car"라는 이름으로 Car 싱글톤 객체를 등록합니다.
    @Singleton(name = "car")
    public Car makeCar(){
        // 2022년식 빨간색 Car 객체를 생성하여 반환합니다.
        return new Car(2022, "red");
    }

    // "car3"라는 이름으로 또 다른 Car 싱글톤 객체를 등록합니다.
    @Singleton(name = "car3")
    public Car makeYellowCar(){
        // 2021년식 노란색 Car 객체를 생성하여 반환합니다.
        return new Car(2021, "yellow");
    }

}