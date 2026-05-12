/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package validation;

import java.util.regex.Pattern;

/**
 *
 * @author admin
 */
public class Validate {

    public Validate() {
    }

    public boolean checkPass(String input) {
        try {
          
            if (input.isEmpty() || !checkRegexPass(input)) {
                return false;
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return true;

    }
     public boolean checkUserName(String input) {
        try {
           
            if (input.isEmpty() || !checkRegexUser(input)) {
                return false;
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return true;

    }
        public boolean checkPhone(String input) {
        try {
         
            if (input.isEmpty() || !checkRegexPhone(input)) {
                return false;
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
        return true;

    }

    public boolean checkRegexPass(String input) {
        Pattern p = Pattern.compile("^[0-9A-Za-z]{8,20}$");
        if (!p.matcher(input).find()) {
            return false;
        }
        return true;
    }
    public boolean checkRegexUser(String input) {
        Pattern p = Pattern.compile("^[0-9A-Za-z]{6,12}$");
        if (!p.matcher(input).find()) {
            return false;
        }
        return true;
    }
    
      public boolean checkRegexPhone(String input) {
        Pattern p = Pattern.compile("^[0-9]{10}$");
        if (!p.matcher(input).find()) {
            return false;
        }
        return true;
    }
}
