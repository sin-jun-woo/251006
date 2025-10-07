// 이 파일이 속한 패키지를 정의합니다.
package org.example.person;

// MapStruct 라이브러리의 어노테이션들을 가져옵니다.
import org.mapstruct.Mapper;      // 이 인터페이스가 MapStruct 매퍼임을 선언합니다.
import org.mapstruct.Mapping;     // 필드 간의 매핑 규칙을 정의합니다.
import org.mapstruct.factory.Mappers; // 매퍼 구현체의 인스턴스를 얻기 위해 사용됩니다.

// @Mapper 어노테이션은 MapStruct 라이브러리에게 이 인터페이스에 대한 구현체를 자동으로 생성하도록 지시합니다.
// 이 구현체는 객체 간의 데이터 매핑을 처리합니다.
@Mapper
public interface PersonMapStruct {

    // Mappers.getMapper()를 사용하여 MapStruct가 생성한 매퍼 구현체의 싱글톤 인스턴스를 가져옵니다.
    // 이 INSTANCE를 통해 어디서든 매핑 메서드를 쉽게 호출할 수 있습니다.
    PersonMapStruct INSTANCE = Mappers.getMapper(PersonMapStruct.class);

    // @Mapping 어노테이션은 소스(source) 객체의 필드와 타겟(target) 객체의 필드 이름이 다를 때 매핑 규칙을 명시적으로 지정합니다.
    // source = "name"은 입력 객체(PersonDto)의 'name' 필드를 의미합니다.
    // target = "fullName"은 결과 객체(Person)의 'fullName' 필드를 의미합니다.
    @Mapping(source = "name", target = "fullName")
    // PersonDto의 'age' 필드를 Person의 'years' 필드로 매핑합니다.
    @Mapping(source = "age", target = "years")
    // PersonDto 객체를 Person 객체로 변환하는 메서드를 선언합니다.
    // MapStruct가 이 메서드의 실제 구현 코드를 컴파일 시점에 자동으로 생성해줍니다.
    // (필드 이름이 같은 다른 필드들은 자동으로 매핑됩니다. 이 경우엔 해당 사항 없음)
    Person personDtoToPerson(PersonDto personDto);
}