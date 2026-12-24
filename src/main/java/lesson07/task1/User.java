package lesson07.task1;

class Main {
    void main() {

        System.out.println("Данные пользователя: ");
    }
}

public class User {
    String login;
    String email;
    private String password;

    User(String log, String em){
        this.login = log;
        this.email = em;
    }

    void userPrint(){

    }


    public String getEmail() {
        return email;
    }

    String email;


}
