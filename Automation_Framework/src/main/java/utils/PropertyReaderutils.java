package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertyReaderutils {

    //This file is created to read the data from the config.properties file
    public static String getPropertyvalue(String key){
        FileInputStream fp = null;
        try{
            fp= new FileInputStream(System.getProperty("user.dir") + "/src/main/resources/config/config.properties");
        }catch (Exception e){
            e.printStackTrace();
        }
        Properties prop=new Properties();
        try{
            prop.load(fp);
        }catch(Exception e) {
            e.printStackTrace();
        }

        return prop.getProperty(key);
    }
}
