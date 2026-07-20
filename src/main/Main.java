/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import controller.Controller;
import repository.Repository;
import service.Service;
import view.View;

/**
 *
 * @author DELL
 */
public class Main {

    public static void main(String[] args) {
        Repository repository = new Repository();
        View view = new View();
        Service service = new Service(repository);
        Controller controller = new Controller(view, service);
        controller.run();
    }
}
