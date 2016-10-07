package tralistman.controller;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import tralistman.model.brandTitleModel;

public class readTemplate {
	
	public List<brandTitleModel> brandTitlesReader(){
		List<brandTitleModel> values = new ArrayList<brandTitleModel>();
		String csvFileToRead = "C:/Users/m.gaddi/workspace/CMS/template/brand_titles.csv";
		BufferedReader br = null;
		String line = "";
		String splitBy = ",";

		try {

			br = new BufferedReader(new FileReader(csvFileToRead));
			br.readLine();
			while ((line = br.readLine()) != null) {
				String[] col = line.split(splitBy);				
				brandTitleModel data = new brandTitleModel();
				data.setBrandID(col[0]);
				data.setLanguageID(col[1]);
				data.setBrandTitle(col[2]);
				values.add(data);
			}
			/*printCarList(values);*/
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			if (br != null) {
				try {
					br.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}	
		return values;
	}

	/*public void printCarList(List<brandTitleModel> carListToPrint) {
		for (int i = 0; i < carListToPrint.size(); i++) {
			System.out.println("CARS [year= " + carListToPrint.get(i).getBrandID()
					+ " , make=" + carListToPrint.get(i).getLanguageID()
					+ " , model=" + carListToPrint.get(i).getBrandTitle());
		}
	}*/
	
}
