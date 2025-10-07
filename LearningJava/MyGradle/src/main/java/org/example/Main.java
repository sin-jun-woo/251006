// 이 파일이 속한 패키지를 정의합니다.
package org.example;

// 다른 패키지에 있는 클래스들을 사용하기 위해 'import' 키워드로 가져옵니다.
import org.example.person.Person;
import org.example.person.PersonDto;
import org.example.person.PersonMapStruct;

// 주석: PersonDto를 Person으로 변환하는 예제 (필드 이름이 다를 수 있음을 암시)
public class Main {
    // Java 애플리케이션의 시작점(entry point)인 main 메서드입니다.
    public static void main(String[] args) {
        // 1. PersonDto 객체 생성 및 데이터 설정
        // PersonDto는 데이터 전송 객체(Data Transfer Object)로, 계층 간 데이터 교환을 위해 사용됩니다.
        PersonDto personDto = new PersonDto();
        // setter 메서드를 사용해 personDto 객체의 각 필드(속성)에 값을 할당합니다.
        personDto.setName("John Doe");
        personDto.setAge(30);
        personDto.setAddress("123 Street, City");
        personDto.setEmail("john.doe@example.com");
        personDto.setPhone("123-456-7890");
        personDto.setGender("Male");
        personDto.setNationality("American");
        personDto.setEducation("Bachelor's Degree2");

        // personDto 객체의 상태를 콘솔에 출력합니다.
        // System.out.println()에 객체를 전달하면 해당 객체의 toString() 메서드가 자동으로 호출됩니다.
        System.out.println(personDto);

        // 2. 수동으로 PersonDto를 Person 객체로 변환하는 과정
        Person person = new Person();
        // personDto에서 getter로 값을 가져와 person 객체의 setter를 통해 값을 직접 설정합니다.
        // 이처럼 개발자가 직접 필드 하나하나를 옮겨주는 것을 '수동 매핑'이라고 합니다.
        person.setFullName(personDto.getName());
        person.setYears(personDto.getAge());
        // 수동으로 매핑된 person 객체의 상태를 콘솔에 출력합니다.
        System.out.println(person);

        // 3. MapStruct를 사용하여 PersonDto를 Person 객체로 자동 변환하는 과정
        // PersonMapStruct.INSTANCE는 MapStruct가 자동으로 생성해준 매퍼 구현체입니다.
        // personDtoToPerson 메서드를 호출하면, PersonMapStruct 인터페이스에 정의된 규칙에 따라
        // personDto의 필드 값이 Person 객체의 필드로 자동으로 복사됩니다.
        Person person2 = PersonMapStruct.INSTANCE.personDtoToPerson(personDto);
        // MapStruct를 통해 자동으로 매핑된 person2 객체의 상태를 콘솔에 출력합니다.
        System.out.println("person2: " + person2);
    }
}