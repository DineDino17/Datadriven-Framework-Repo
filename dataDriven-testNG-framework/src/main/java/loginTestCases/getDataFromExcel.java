package loginTestCases;

import java.io.IOException;
import java.util.Arrays;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

//HSSF - Microsoft Excel 2003
//XSSF - Microsoft Excel 2007 or later

//XSSFWorkbook	- To select Excel Workbook
//XSSFSheet		- To select Excel Sheet	( XSSFSheet sheetValue = srcExcelFile.getSheetAt(0) );
//XSSFRow		- To select Row in Excel Sheet
//XSSFCell		- To select Cell value of selected Row in Excel Sheet

public class getDataFromExcel {

	public static void main(String[] args) throws IOException {
		getDataFromExcel obj = new getDataFromExcel();
		//obj.getDataFromExcelHardcoded();
		//obj.getDataFromExcelDynamic();
		obj.getDataFromExcelTestNG();
	}

	public void getDataFromExcelHardcoded() throws IOException {
		String excelFileLocation = "./test-data/Test Data 1.xlsx";
		XSSFWorkbook srcExcelFile = new XSSFWorkbook(excelFileLocation);
		for(int i=1; i<4; i++) {
			XSSFRow rowValue = srcExcelFile.getSheetAt(0).getRow(i);
				for(int j=0; j<2 ;j++) {
					XSSFCell cellValue = rowValue.getCell(j);
					System.out.println("Value of cell "+j+" is: "+cellValue);
				}
				System.out.println("");
		
		}
		srcExcelFile.close();
	}
	
	public void getDataFromExcelDynamic() throws IOException {
		String excelFileLocation = "./test-data/Test Data 1.xlsx";
		XSSFWorkbook srcExcelFile = new XSSFWorkbook(excelFileLocation);
		//Usually size and length won't start with 0 like index position. Here also it same
		//But it ignores first row as it'll be header. This is the feature of Apache POI
		int rowSize = srcExcelFile.getSheetAt(0).getLastRowNum();
		//We can use below method getPhysicalNumberOfRows() to get the total no of rows including header
		//int rowSizeTotal = srcExcelFile.getSheetAt(0).getPhysicalNumberOfRows();
		
		//We are getting total number of columns from first row(Header). 
		int columnSize = srcExcelFile.getSheetAt(0).getRow(0).getLastCellNum();
		
		for(int i=1; i<=rowSize; i++) {
			XSSFRow rowValue = srcExcelFile.getSheetAt(0).getRow(i);
				for(int j=0; j<columnSize ;j++) {
					XSSFCell cellValue = rowValue.getCell(j);
					//Data Format is used to get any data from Excel and format it
					DataFormatter formatData = new DataFormatter();
					//formatCellValue method will format the received data into String
					String value = formatData.formatCellValue(cellValue);
					System.out.println("Value of cell "+j+" is: "+value);
				}
				System.out.println("");
		
		}
		srcExcelFile.close();
	}
	
	public void getDataFromExcelTestNG() throws IOException {
		String excelFileLocation = "./test-data/Test Data 1.xlsx";
		XSSFWorkbook srcExcelFile = new XSSFWorkbook(excelFileLocation);
		int rowSize = srcExcelFile.getSheetAt(0).getLastRowNum();
		int columnSize = srcExcelFile.getSheetAt(0).getRow(0).getLastCellNum();
		String [][] dataFromExcel = new String[rowSize][columnSize];
		
		for(int i=1; i<=rowSize; i++) {
			XSSFRow rowValue = srcExcelFile.getSheetAt(0).getRow(i);
				for(int j=0; j<columnSize ;j++) {
					XSSFCell cellValue = rowValue.getCell(j);
					DataFormatter formatData = new DataFormatter();
					String value = formatData.formatCellValue(cellValue);
					dataFromExcel[i-1][j] = value;
				}
		}
		srcExcelFile.close();
		
		System.out.println("Data from String Array: "+Arrays.deepToString(dataFromExcel));
	}
	
}
