package tralistman.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import jxl.read.biff.BiffException;
import tralistman.config.DbConnection;
import tralistman.model.LineupTitleModel;

public class LineupTitleService {
	public List<LineupTitleModel> readFile(File path) throws IOException, BiffException {
		List<LineupTitleModel> duplicateTitle = new ArrayList<LineupTitleModel>();
		FileInputStream input = new FileInputStream(path);
		XSSFWorkbook wb = new XSSFWorkbook(input);
		Sheet sheet = wb.getSheetAt(0);
		String lineupLabel = null;
		String languageID = null;
		String title = null;
		int i = 0;
		Iterator<Row> iterator = sheet.iterator();
		while (iterator.hasNext()) {
			Row nextRow = iterator.next();

			if (nextRow.getRowNum() == 0)
				continue;

			LineupTitleModel lineupObj = new LineupTitleModel();
			Iterator<Cell> cellIterator = nextRow.cellIterator();

			while (cellIterator.hasNext()) {
				Cell cell = cellIterator.next();
				int columnIndex = cell.getColumnIndex();
				switch (columnIndex + 1) {
				case 1:
					lineupLabel = cell.getStringCellValue();;
					break;
				case 2:
					int a = (int) cell.getNumericCellValue();
					languageID = Integer.toString(a);
					break;
				case 3:
					title = cell.getStringCellValue();
					break;
				}
			}
			String ID = getID(lineupLabel);
			String [] parts = ID.split("-");
			int brandID = Integer.parseInt(parts[0]);
			int lineupID = Integer.parseInt(parts[1]);

			boolean titleStatus = checkTitle(brandID, title, languageID);
			if (titleStatus) {
				if (i == 0){
					lineupObj.setLanguageID("LanguageID");
					lineupObj.setLineupLabel("LineupLabel");
					lineupObj.setLineupTitle("Title");
				} else {
					lineupObj.setLanguageID(languageID);
					lineupObj.setLineupLabel(lineupLabel);
					lineupObj.setLineupTitle(title);
				}				
				duplicateTitle.add(i, lineupObj);
				i++;
			} else {
				addLineupTitle(title, languageID, lineupID);
			}
		}
		wb.close();
		input.close();
		return duplicateTitle;
	}

	public String getID(String lineupLabel) {
		String brandID = null;
		Connection conn = DbConnection.PALServerEbayRevision();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String query = null;
		try {
			query = ("SELECT CONCAT(BrandID,'-',LineupID) AS 'ID' FROM lineups_brand WHERE LineupID IN (SELECT LineupID FROM headcase.tblLineups WHERE LineupLabel IN ('"+lineupLabel+"'))");
			//query = ("SELECT BrandID FROM lineups_brand WHERE LineupID IN (" + lineupID + ")");
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				brandID = rs.getString("ID");
			}
			rs.close();
			pstmt.close();
			conn.close();
		} catch (Exception e) {
			System.out.println(e);
		}

		return brandID;
	}

	public boolean checkTitle(int brandID, String title, String languageID) {
		Connection conn = DbConnection.PALServerEbayRevision();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String query = null;
		try {
			query = ("SELECT * FROM lineup_titles WHERE LineupID IN "
					+ " (SELECT LineupID FROM lineups_brand WHERE BrandID IN (" + brandID + ")) " + "AND LanguageID = "
					+ languageID + " AND title = '" + title + "'");
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				return true;
			}
			rs.close();
			pstmt.close();
			conn.close();
		} catch (Exception e) {
			System.out.println(e);
		}
		return false;
	}

	public void addLineupTitle(String title, String languageID, int lineupID) {
		Connection conn = DbConnection.PALServerEbayRevision();
		PreparedStatement pstmt = null;
		int rs;
		String query = null;
		title = title.replaceAll("'", "''");
		title = title.toUpperCase();
		try {
			query = ("INSERT INTO lineup_titles (LineupID,LanguageID,Title) VALUES(" + lineupID + "," + languageID
					+ ",'" + title + "')");
			/*query = ("INSERT INTO design_titles (DesignID,LanguageID,Title) VALUES(" + lineupID + "," + languageID
					+ ",'" + title + "')");*/
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeUpdate();
			if (rs > 0) {
				System.out.println("Succcceeeessss");
			}
			pstmt.close();
			conn.close();
		} catch (Exception e) {
			System.out.println(e);
		}
	}
	
	
	
	public void exportDuplicateTitle(List<LineupTitleModel> duplicateTitle){
		String FILE_PATH = "C:/Users/m.gaddi/Downloads/testWriteStudents.xlsx";
		 // Using XSSF for xlsx format, for xls use HSSF
        Workbook workbook = new XSSFWorkbook();
        Sheet studentsSheet = workbook.createSheet("Students");

        int rowIndex = 0;
        for(LineupTitleModel title : duplicateTitle){
            Row row = studentsSheet.createRow(rowIndex++);
            int cellIndex = 0;
            row.createCell(cellIndex++).setCellValue(title.getLineupLabel());
            row.createCell(cellIndex++).setCellValue(title.getLanguageID());
            row.createCell(cellIndex++).setCellValue(title.getLineupTitle());

        }

        //write this workbook in excel file.
        try {
            FileOutputStream fos = new FileOutputStream(FILE_PATH);
            workbook.write(fos);
            fos.close();

/*            System.out.println(file+ " is successfully written");
*/        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
	}

}
