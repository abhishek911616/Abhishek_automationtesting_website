package utility;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excel_utlility
{
	public String getreaddata(String excelpath, int sheetnum, int row, int column)
    {
        String value = "";
        
        String path1 = System.getProperty("user.dir");
        System.setProperty("path1", "C:\\Users\\AbhishekSharma\\eclipse-workspace\\Automation_Script_Project\\testdata");

       try 
       {
            FileInputStream fis = new FileInputStream(excelpath);
            XSSFWorkbook wb = new XSSFWorkbook(fis);
            XSSFSheet sheet = wb.getSheetAt(sheetnum);
            value = sheet.getRow(row).getCell(column).getStringCellValue();
}
        catch(Exception e)
        {
            System.out.println("Issue in getreaddata: " + e);
        }

        return value;
    }

}
