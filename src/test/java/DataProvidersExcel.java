import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class DataProvidersExcel {
    //public static void main(String[] args) throws IOException {
    @DataProvider(name = "loginData")
    public String[][] main()  throws Exception{
        File excelfile = new File("src/test/resources/testdata.xlsx");
        System.out.println(excelfile.exists());
        FileInputStream fis = new FileInputStream(excelfile);
        XSSFWorkbook workbook = new XSSFWorkbook(fis);
        XSSFSheet sheet = workbook.getSheet("sheet1");
        System.out.println(sheet.getPhysicalNumberOfRows());
        System.out.println(sheet.getLastRowNum());
        //storing the no.of rows in a variable
        int noofRows = sheet.getPhysicalNumberOfRows();
        //storing the no.of columns
        int noofColumns = sheet.getRow(0).getLastCellNum();
        //creation of two dimensional array
        String[][] data = new String[noofRows-1][noofColumns];

        //iteration
        for(int i = 0;i<noofRows-1;i++){
            for(int j = 0;j<noofColumns;j++){
                data[i][j]=(sheet.getRow(i+1).getCell(j).getStringCellValue());
            }
        }
        workbook.close();
        fis.close();
        return data;

    }
}
