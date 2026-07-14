package utility;

import org.junit.Assert;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class FileReaderManager{
    private static FileInputStream fileInputStream;
    private static Properties properties;
    // Property file load
    public static void setupProperty(){
        File file=new File(pathname:"C:\Users\LENOVO\IdeaProjects\Yuvashreenewipt\src\test\resources")
        try{
            fileInputStream= new FileInputStream(file);
            properties = new Properties();
properties.load(fileInputStream);
        } catch (FileNotFoundException e) {
            Assert.fail("ERROR:OCCURE DURING FILE LOAD");

        } catch (IOException e ){
            Assert.fail("ERROR:OCCURE DURING FILE LOAD")
        }
    }
}
public static String getproperty(String value){
    setupProperty();
    String property= properties.getproperty(value);
    return property;
}
public static void main (String [] args){
    System.out.println(getproperty("username "));
}
