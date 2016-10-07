package tralistman.model;

import tralistman.controller.readTemplate;

public class app {
	public static void main(String[] args) {


		// reading data from a csv file and convert to java object
		System.out.println("Reading data from csv and convert to java object:");
		readTemplate csvToJavaObject = new readTemplate();
		csvToJavaObject.brandTitlesReader();
	}
}
