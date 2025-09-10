package practice.practice1;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;


public class Excel {
    public static  void main(String[] args) throws IOException {
        FileInputStream fis = new FileInputStream("/Users/vijayshankar/Desktop/MyFirst/Selenium/src/main/java/practice/practice1/book1.xlsx");
        Workbook w = new XSSFWorkbook(fis);
        Sheet sh = w.getSheetAt(0);
        int rowcount = sh.getPhysicalNumberOfRows();
        for (int i=0;i<rowcount;i++){
            Row r1 = sh.getRow(i);
            int column1 = r1.getPhysicalNumberOfCells();
            for (int j=0;j<column1;j++){
                Cell c1 = r1.getCell(j);
                if(c1 ==null || c1.getCellType()==CellType.BLANK)
                {
                    System.out.print("NULL\t");
                }
                else if (c1.getCellType()== CellType.STRING || c1.getCellType() ==CellType.BOOLEAN) {
                    {
                        System.out.print(c1.toString() + "  "+"\t");

                    }

                }

                else if (
                    c1.getCellType()==CellType.NUMERIC)
                {
                    SimpleDateFormat date = new SimpleDateFormat("MM/dd/yyyy");
                    if (DateUtil.isCellDateFormatted(c1))
                    {
                        System.out.println(c1.getDateCellValue());

                    }
                    System.out.print(c1.getNumericCellValue()+" ");



                }

            }
            System.out.println();

        }










    }
}
