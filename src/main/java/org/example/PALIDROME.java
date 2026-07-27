package org.example;

public class PALIDROME {

    public static void main(String[] args) {
        String s ="jana";
        StringBuilder st = new StringBuilder(s);
        st.reverse();
        if(s.equals(st)) {
            System.out.println(st+ "palidome");
        }else{
            System.out.println("not palidrome");
        }
    }

}
