package tralistman.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Map;

import tralistman.config.DbConnection;

public class createDescriptionService {
	public static PreparedStatement query = null;
	public static ResultSet rs = null;
	public static Connection conn = null;

	public boolean checkDescription(String brandID, String productType, String Language) {
		conn = DbConnection.PALServerCFXb2b();
		try {
			query = conn.prepareStatement("SELECT BrandDescriptionID FROM description_template_content WHERE BrandID ="
					+ brandID + " AND ProductColorID = " + productType + " AND LanguageID = " + Language + "");
			System.out.println(query);
			rs = query.executeQuery();

			if (rs.next()) {
				System.out.println(true);
				return true;
			}

		} catch (Exception e) {
			System.out.println(e);
		}

		finally {
			DbConnection.closeDB(conn, query, rs);
		}
		System.out.println(false);
		return false;

	}

	public boolean formatDescription(String BrandID, String ProductID, String LanguageID, String Description,
			String Features, String Supplied, String Save, String Subtitle) {
		boolean descStatus = false;
		System.out.println(BrandID);
		System.out.println(ProductID);
		System.out.println(LanguageID);
		System.out.println(Description);
		System.out.println(Features);
		System.out.println(Supplied);
		System.out.println(Save);

		String sup = "</p>%0d%0a%0d%0a<p class=&quot;note&quot;>";
		String emp = "</p>%0d%0a%0d%0a<p><span class=&quot;emphasize&quot;>";
		Description = Description.replaceAll("<br /><br /><strong>", emp);
		Description = Description.replaceAll("class=&quot;", "class=\"");
		Description = Description.replaceAll("emphasize&quot;>", "emphasize\">");
		Description = Description.replaceAll("</strong>", "</span>");
		Description = encodeTemplate(Description);

		Features = encodeTemplate(Features);

		Supplied = Supplied.replaceAll("<br /><br /><em>", sup);
		Supplied = Supplied.replaceAll("class=&quot;", "class=\"");
		Supplied = Supplied.replaceAll("note&quot;", "note\"");
		Supplied = Supplied.replaceAll("<br />", "</p>%0d%0a<p>");
		Supplied = Supplied.replaceAll("</em></p>", "</p>");
		Supplied = encodeTemplate(Supplied);
		Subtitle = encodeTemplate(Subtitle);
		Save = encodeTemplate(Save);
		Subtitle = Subtitle.toUpperCase();

		descStatus = addDescription(BrandID, ProductID, LanguageID, Description, Features, Supplied, Save, Subtitle);

		if (descStatus) {
			return true;
		}
		return false;
	}

	public boolean addDescription(String BrandID, String ProductID, String LanguageID, String Description,
			String Features, String Supplied, String Save, String Subtitle) {

		boolean descStatus = false;
		boolean subtitleStatus = false;
		boolean status = false;
		conn = DbConnection.PALServerCFXb2b();
		try {
			query = conn.prepareStatement("INSERT INTO description_template_content "
					+ "(BrandID,ProductColorID,LanguageID,Description,Features,Supplied,Save)" + "VALUES('" + BrandID
					+ "','" + ProductID + "','" + LanguageID + "','" + Description + "','" + Features + "','" + Supplied
					+ "','" + Save + "')");
			System.out.println(query);
			if (query.execute())
				;
			{
				System.out.println("Description added.");
				descStatus = true;
				subtitleStatus = addSubtitle(BrandID, LanguageID, ProductID, Subtitle);
			}

		} catch (Exception e) {
			System.out.println(e);
		}

		finally {
			DbConnection.closeDB(conn, query, rs);
		}

		System.out.println(false);
		if ((descStatus) && (subtitleStatus)) {
			status = true;
			System.out.println("Desc and Subtitle added.");
		}

		return status;
	}

	public boolean addSubtitle(String BrandID, String LanguageID, String ProductID, String Subtitle) {
		Boolean subtitleStatus = false;
		conn = DbConnection.PALServerCFXb2b();
		try {
			query = conn.prepareStatement("INSERT INTO Subtitles " + "(BrandID,LanguageID,ProductColorID, Subtitle)"
					+ "VALUES('" + BrandID + "','" + LanguageID + "','" + ProductID + "','" + Subtitle + "')");
			System.out.println(query);
			if (query.execute())
				;
			{
				subtitleStatus = true;
				System.out.println("Subtitle added.");
			}
			rs.close();
			query.close();
			conn.close();
		}

		catch (Exception e) {
			System.out.println(e);
		}
		return subtitleStatus;

	}

	public String encodeTemplate(String data) {
		data = data.replaceAll("&quot;", "");
		data = data.replaceAll("&#39;", "''");
		data = data.replaceAll("&rsquo;", "''");
		data = data.replaceAll("&ndash;", "-");
		data = data.replaceAll("&auml;", "�");
		data = data.replaceAll("&agrave;", "�");
		data = data.replaceAll("&aacute;", "�");
		data = data.replaceAll("&uuml;", "�");
		data = data.replaceAll("&ugrave;", "�");
		data = data.replaceAll("&uacute;", "�");
		data = data.replaceAll("&ouml;", "�");
		data = data.replaceAll("&oacute;", "�");
		data = data.replaceAll("&ntilde;", "�");
		data = data.replaceAll("&igrave;", "�");
		data = data.replaceAll("&iacute;", "�");
		data = data.replaceAll("&iexcl;", "�");
		data = data.replaceAll("&icirc;", "�");
		data = data.replaceAll("&eacute;", "�");
		data = data.replaceAll("&egrave;", "�");
		data = data.replaceAll("&Eacute;", "�");
		data = data.replaceAll("&ccedil;", "�");
		data = data.replaceAll("&iquest;", "�");
		data = data.replaceAll("&szlig;", "�");
		data = data.replaceAll("  ", " ");
		return data;
	}

	public Map<Integer, String> getBrands() {
		// TODO Auto-generated method stub
		return null;
	}

	public Map<Integer, String> getProductTypes() {
		// TODO Auto-generated method stub
		return null;
	}

	public Map<Integer, String> getLanguage() {
		// TODO Auto-generated method stub
		return null;
	}



}