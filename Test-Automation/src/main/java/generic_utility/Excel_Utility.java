package generic_utility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
/**
 * @author Tejas G C
 */
public class Excel_Utility {

	/**
	 * This method is used to read data from Excel file
	 * @param SheetName
	 * @param rowIndex
	 * @param columnIndex
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public String getStringDataFromExcel(String SheetName,int rowIndex,int columnIndex) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream("./src/main/java/src/test/resources/TestData/TestData.xlsx");
		//we can't create object for workbook so that using wbf creating object using create mtd reading the workbook
		Workbook wb = WorkbookFactory.create(fis);
		
	return	wb.getSheet(SheetName).getRow(rowIndex).getCell(columnIndex).getStringCellValue();
	}
	/**
	 * to fetch boolean data from excel
	 * @param SheetName
	 * @param rowIndex
	 * @param columnIndex
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public boolean getBooleanDataFromExcel(String SheetName,int rowIndex,int columnIndex) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream("./src/main/java/src/test/resources/TestData/TestData.xlsx");
		//we can't create object for workbook so that using wbf creating object using create mtd reading the workbook
		Workbook wb = WorkbookFactory.create(fis);
	return wb.getSheet(SheetName).getRow(rowIndex).getCell(columnIndex).getBooleanCellValue();
	}
	/**
	 * to fetch numeric data from excel
	 * @param SheetName
	 * @param rowIndex
	 * @param columnIndex
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public double getNumericDataFromExcel(String SheetName,int rowIndex,int columnIndex) throws EncryptedDocumentException, IOException
	{
		FileInputStream fis=new FileInputStream("./src/main/java/src/test/resources/TestData/TestData.xlsx");
		//we can't create object for workbook so that using wbf creating object using create mtd reading the workbook
		Workbook wb = WorkbookFactory.create(fis);
		return wb.getSheet(SheetName).getRow(rowIndex).getCell(columnIndex).getNumericCellValue();
}
}
