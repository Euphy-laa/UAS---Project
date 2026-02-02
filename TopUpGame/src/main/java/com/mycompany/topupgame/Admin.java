
package com.mycompany.topupgame;
// Abstract class Admin
// Konsep OOP: Abstraction + Inheritance + Interface
public abstract class Admin implements KelolaUser {
    public String username;

    // Abstract method wajib di override
    public abstract void tampilMenu();
}
