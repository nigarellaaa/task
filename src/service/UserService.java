package service;

import db.UserDb;
import entiti.UserEntiti;

import java.util.Scanner;

public class UserService {
    public void createUser(){
        //userin create edilmesi
        Scanner scanner = new Scanner(System.in);
        String username = scanner.nextLine();
        String password = scanner.nextLine();
        UserEntiti userEntiti = new UserEntiti(username, password);
        UserDb.users.add(userEntiti);
        System.out.println(UserDb.users);

    }
    public void checkLogin(UserEntiti userEntiti){
        //userin deyerlerine uygun yoxlama aparilmalidir
    }
}
