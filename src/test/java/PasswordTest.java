import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordTest {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        
        String password = "password123";
        String hashFromDB = "$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi";
        
        System.out.println("Проверяем пароль: " + password);
        System.out.println("Хеш из БД: " + hashFromDB);
        
        boolean matches = encoder.matches(password, hashFromDB);
        System.out.println("Пароль совпадает: " + matches);
        
        if (!matches) {
            System.out.println("Генерируем новый хеш для password123:");
            String newHash = encoder.encode(password);
            System.out.println("Новый хеш: " + newHash);
        }
    }
}
