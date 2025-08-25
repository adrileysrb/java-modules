package com.company;

import com.company.model.User;
import com.company.service.UserService;
import com.company.util.StringUtils;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Demonstração do -sourcepath ===");
        
        // Usando StringUtils diretamente
        String name = "joão silva";
        System.out.println("Capitalizado: " + StringUtils.capitalize(name));
        System.out.println("Reverso: " + StringUtils.reverse(name));
        
        // Usando UserService
        UserService service = new UserService();
        User user = service.createUser("maria santos", "maria@email.com");
        service.displayUserInfo(user);
        
        System.out.println("=== Fim do programa ===");
    }
}