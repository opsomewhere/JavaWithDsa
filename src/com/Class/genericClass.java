package com.Class;

public class genericClass {

    // Object -- parent of all class
    public static class Print{
        Object value;

        public Object getPrintValue(){
            return value;
        }
        public void setPrintValue(Object value){
            this.value = value;
        }
    }

    static void main(String[] args) {
        Print printObj01 = new Print();
        printObj01.setPrintValue(1);
         

    }
}
