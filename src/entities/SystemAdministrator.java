/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import java.util.List;
import patterns.delegation.Report;

/**
 *
 * @author Omayr
 */
public class SystemAdministrator extends User {

    private int accessLevel;

    SystemAdministrator(String name, String email, String password, int accessLevel) {
        super(name, email, password);
        this.accessLevel = accessLevel;
    }

    int getAccessLevel() {
        return this.accessLevel = accessLevel;
    }

    void setAccessLevel(int accessLevel) {
        this.accessLevel = accessLevel;
    }

    /* TODO
    List viewAuditLog() {

    }
     */
    void manageAccessPolicy() {
        // TODO
    }

    void manageRole(int userId, String role) {
        // TODO
    }
    
    void manageUsers(){
        // TODO
    }
}
