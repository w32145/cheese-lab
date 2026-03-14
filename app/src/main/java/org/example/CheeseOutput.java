package org.example;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class CheeseOutput {
    private String fileName;

    public CheeseOutput(String fileName) {
        this.fileName = fileName;
    }

    public void write(String data) {
    try {
    BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));
    writer.write(data);
     writer.close();
    }
    catch (IOException e) {
        e.printStackTrace();
    }
    }

}
