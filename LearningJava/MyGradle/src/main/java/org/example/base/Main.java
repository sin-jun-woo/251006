// 이 파일이 속한 패키지를 정의합니다. 패키지는 클래스들을 그룹화하고 관리하는 역할을 합니다.
package org.example.base;

// 다른 패키지에 있는 클래스를 사용하기 위해 'import' 키워드로 가져옵니다.
import org.example.person.Person;
import org.example.person.PersonDto;

// Main 클래스를 정의합니다. 'public'은 어디서든 이 클래스에 접근할 수 있다는 의미입니다.
public class Main {
    // Java 애플리케이션의 시작점(entry point)인 main 메서드입니다.
    // 프로그램이 실행되면 JVM(자바 가상 머신)이 이 메서드를 가장 먼저 호출합니다.
    public static void main(String[] args) {
        // PersonDto 객체를 Person 객체로 변환하는 과정을 보여줍니다.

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
        personDto.setEducation("Bachelor's Degree");

        // personDto 객체의 상태를 콘솔에 출력합니다.
        // System.out.println()에 객체를 전달하면 해당 객체의 toString() 메서드가 자동으로 호출됩니다.
        System.out.println(personDto);

        // 2. Person 객체 생성 및 데이터 매핑
        // Person은 애플리케이션의 핵심 도메인 객체일 수 있습니다.
        Person person = new Person();

        // personDto 객체에서 getter 메서드로 값을 가져와서 person 객체의 필드에 값을 설정합니다.
        // 이처럼 한 객체의 데이터를 다른 객체로 옮기는 것을 '매핑(mapping)'이라고 합니다.
        person.setFullName(personDto.getName());
        person.setYears(personDto.getAge());

        // 데이터가 매핑된 person 객체의 상태를 콘솔에 출력합니다.
        System.out.println(person);
    }
}
