package com.mytest1.iotest;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;

/**
 * @Description:
 * @Author: lousm
 * @Date: 2026/1/6
 */
public class TestMain2 {

    @Test
    public void printSomething() throws IOException {
        System.out.println("TestMain211");
        System.out.println("ttta1");
        File file=new File("2.txt");
        System.out.println(file.getCanonicalPath()+"#"+file.exists());
    }
}
