// 이 파일이 속한 패키지를 정의합니다.
package exercise;

// 파일을 읽기 위한 FileReader와 입출력 예외 처리를 위한 IOException 클래스를 가져옵니다.
import java.io.FileReader;
import java.io.IOException;

// 파일 관련 유틸리티 기능을 제공하는 클래스입니다.
public class FileUtil {

    /**
     * Javadoc 주석: 이 메서드의 기능, 매개변수, 반환값, 발생 가능한 예외를 설명합니다.
     * @param fileName 읽을 파일 이름
     * @return String 파일을 읽은 결과값
     * @throws IOException 파일을 찾을 수 없거나 읽는 중 오류가 발생할 경우
     */
    // 'static' 메서드로, 클래스 인스턴스 생성 없이 'FileUtil.readFile()' 형태로 호출할 수 있습니다.
    // 'throws IOException'은 이 메서드 내부에서 발생할 수 있는 IOException을 직접 처리하지 않고,
    // 이 메서드를 호출한 쪽으로 예외 처리를 위임(던지기)하겠다는 의미입니다.
    public static String readFile(String fileName) throws IOException {
        // 파일 내용을 담을 StringBuilder 객체를 생성합니다.
        // String을 직접 더하는 것보다 문자열 변경이 잦을 때 성능상 이점이 있습니다.
        StringBuilder sb = new StringBuilder();

        // try-with-resources 구문입니다.
        // try() 괄호 안에서 생성된 리소스(여기서는 FileReader)는 try 블록이 끝나면 자동으로 close() 메서드가 호출되어 리소스가 해제됩니다.
        // [주의] 현재 코드에서는 new FileReader("")와 같이 파일 이름을 빈 문자열로 고정해두었기 때문에,
        // 실제로는 파일을 읽지 못하고 항상 FileNotFoundException이 발생합니다.
        try(FileReader fis = new FileReader(fileName)) {
            int data;
            // fis.read()는 파일에서 한 문자(char)를 읽어 그 값(int)을 반환합니다.
            // 파일의 끝에 도달하면 -1을 반환하므로, -1이 아닐 동안 루프를 계속합니다.
            while ((data = fis.read()) != -1) {
                // 읽어온 정수(data)를 다시 문자(char)로 형변환하여 StringBuilder에 추가합니다.
                sb.append((char) data);
            }
        }
        // StringBuilder에 쌓인 모든 문자들을 하나의 String 객체로 만들어 반환합니다.
        return sb.toString();
    }
}
