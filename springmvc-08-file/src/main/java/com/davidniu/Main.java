package com.davidniu;
import org.apache.commons.io.IOUtils;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

                // 尝试使用 IOUtils
                System.out.println("IOUtils class: " + IOUtils.class.getName());
                System.out.println("IOUtils version: " + IOUtils.class.getPackage().getImplementationVersion());
            }
}

