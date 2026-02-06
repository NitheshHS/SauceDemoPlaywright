package org.saucedemo.fileUtil;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class Properties {

    private final java.util.Properties properties;
    private final FileInputStream file;
    private final String path;

    public Properties(String path){
        this.path=path;
        try {
            file = new FileInputStream(path);
            properties=new java.util.Properties();
            properties.load(file);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(String.format("Properties file didn't found in locations %s", path));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String getProperty(String key){
        if(properties == null){
            throw new RuntimeException("Properties file not loaded");
        }
        return properties.getProperty(key);
    }

    public void setProperty(String key, String value) throws IOException {
        FileOutputStream outputStream=null;
        try {
            outputStream=new FileOutputStream(path);
            if(properties == null){
                throw new RuntimeException("Properties file not loaded");
            }
            properties.setProperty(key, value);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        properties.store(outputStream, "Writing data to properties file");
    }

    public void close(){
        try {
            file.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
