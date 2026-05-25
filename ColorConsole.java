package com.mycompany.project;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;

class Admin extends Person {

    // Admin-specific login fields.
    private String username;
    private String password;

    // Constructor of Admin. It calls super() for Person data and then stores admin username/password.
    public Admin(String id, String name, String phone, String username, String password) {
        super(id, name, phone);
        this.username = username;
        this.password = password;
    }

    // Checks whether entered username and password match the admin login details.
    public boolean login(String enteredUsername, String enteredPassword) {
        // return sends the result back or stops the method here.
        return username.equals(enteredUsername) && password.equals(enteredPassword);
    }

    @Override
    public String getDisplayInfo() {
        // return sends the result back or stops the method here.
        return "Admin ID: " + getId()
                + "\nName: " + getName()
                + "\nPhone: " + getPhone()
                + "\nUsername: " + username;
    }
}

/* =========================================================
   4. ROOM CLASS
   ========================================================= */

/*
    EXPLANATION: This class represents one hostel room. It stores room number and capacity.
*/
