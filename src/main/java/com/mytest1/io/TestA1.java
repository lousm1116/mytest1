package com.mytest1.io;

import org.apache.commons.io.IOUtils;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/**
 * @Description:
 * @Author: lousm
 * @Date: 2026/1/6
 */
public class TestA1 {
    public static void main(String[] args) throws IOException {
        System.out.println("mytest2");
        InputStream resourceAsStream = TestA1.class.getClassLoader().getResourceAsStream("1.txt");
        List<String> strings = IOUtils.readLines(resourceAsStream, "UTF-8");
        for (String string : strings) {
            System.out.println(string);
        }

        // 使用属性

        File file=new File("1.txt");
        System.out.println(file.getCanonicalPath()+"#"+file.exists());
    }
    String name="abc123";
    public String printName(){
        return name;
    }
}
