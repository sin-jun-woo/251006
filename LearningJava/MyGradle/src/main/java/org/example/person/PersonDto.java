// 이 파일이 속한 패키지를 정의합니다. 클래스들을 관련 있는 것끼리 묶어 관리하는 역할을 합니다.
package org.example.person;

// 'PersonDto'라는 이름의 public 클래스를 정의합니다. DTO는 Data Transfer Object의 약자입니다.
// 이 클래스는 주로 계층 간 데이터 전송을 위해 사용되며, 데이터를 담는 컨테이너 역할을 합니다.
public class PersonDto {
    // 'private' 접근 제어자를 사용하여 외부에서 필드에 직접 접근하는 것을 막습니다. (캡슐화)
    // 각 필드는 사람에 대한 다양한 정보를 저장합니다.
    private String name;
    private int age;
    private String address;
    private String email;
    private String phone;
    private String gender;
    private String nationality;
    private String education;

    // 기본 생성자(Default Constructor)입니다.
    // 매개변수 없이 'new PersonDto()'와 같이 객체를 생성할 때 호출됩니다.
    public PersonDto() {
    }

    // 'name' 필드의 값을 반환하는 'getter' 메서드입니다.
    public String getName() {
        return name;
    }

    // 'name' 필드의 값을 설정하는 'setter' 메서드입니다.
    // 'this.name'은 클래스의 멤버 변수를, 'name'은 메서드의 매개변수를 가리킵니다.
    public void setName(String name) {
        this.name = name;
    }

    // 'age' 필드의 값을 반환하는 'getter' 메서드입니다.
    public int getAge() {
        return age;
    }

    // 'age' 필드의 값을 설정하는 'setter' 메서드입니다.
    public void setAge(int age) {
        this.age = age;
    }

    // 'address' 필드의 값을 반환하는 'getter' 메서드입니다.
    public String getAddress() {
        return address;
    }

    // 'address' 필드의 값을 설정하는 'setter' 메서드입니다.
    public void setAddress(String address) {
        this.address = address;
    }

    // 'email' 필드의 값을 반환하는 'getter' 메서드입니다.
    public String getEmail() {
        return email;
    }

    // 'email' 필드의 값을 설정하는 'setter' 메서드입니다.
    public void setEmail(String email) {
        this.email = email;
    }

    // 'phone' 필드의 값을 반환하는 'getter' 메서드입니다.
    public String getPhone() {
        return phone;
    }

    // 'phone' 필드의 값을 설정하는 'setter' 메서드입니다.
    public void setPhone(String phone) {
        this.phone = phone;
    }

    // 'gender' 필드의 값을 반환하는 'getter' 메서드입니다.
    public String getGender() {
        return gender;
    }

    // 'gender' 필드의 값을 설정하는 'setter' 메서드입니다.
    public void setGender(String gender) {
        this.gender = gender;
    }

    // 'nationality' 필드의 값을 반환하는 'getter' 메서드입니다.
    public String getNationality() {
        return nationality;
    }

    // 'nationality' 필드의 값을 설정하는 'setter' 메서드입니다.
    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    // 'education' 필드의 값을 반환하는 'getter' 메서드입니다.
    public String getEducation() {
        return education;
    }

    // 'education' 필드의 값을 설정하는 'setter' 메서드입니다.
    public void setEducation(String education) {
        this.education = education;
    }

    // Object 클래스의 toString() 메서드를 재정의(Override)합니다.
    // 이 메서드 덕분에 System.out.println(personDto)와 같이 객체를 출력할 때,
    // 객체가 가진 모든 필드의 값을 포함한 보기 좋은 문자열이 출력됩니다.
    @Override
    public String toString() {
        return "PersonDto{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", address='" + address + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", gender='" + gender + '\'' +
                ", nationality='" + nationality + '\'' +
                ", education='" + education + '\'' +
                '}';
    }
}