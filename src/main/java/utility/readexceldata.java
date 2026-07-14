package utility;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

import java.io.File;

public class readexceldata {
    public static void getParticularData(int rowno, int colno){
        String data=null;

            File file=new file (pathname:"C:\\Users\\LENOVO\\Downloads\\DataDriven_IPT (3).xlsx")
           Workbook book=new XSSworkbook(file);
            Sheet sheet=book.getsheet(name:"sheet 1");
            int lastRowNum= sheet.getLastRowNum();
        System.out.println("no of rows:"+lastcellNum);
        short lastCellNum= sheet.getRow()




            )
        }
    }
}
