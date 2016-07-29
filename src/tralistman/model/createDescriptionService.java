package tralistman.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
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
		String sup = "</p>%0d%0a%0d%0a<p class=\"note\">";
		String emp = "</p>%0d%0a%0d%0a<p><span class=\"emphasize\">";
		Description = Description.replaceAll("<br /><br /><strong>", emp);
		Description = Description.replaceAll("</p><p><strong>", emp);
		Description = Description.replaceAll("</strong>", "</span>");
		Supplied = Supplied.replaceAll("<br /><br /><em>", sup);
		Supplied = Supplied.replaceAll("</p><p><br /><em>", sup);
		Supplied = Supplied.replaceAll("</p><p><em>", sup);
		Supplied = Supplied.replaceAll("</p><p></p><p><em>", sup);
		Supplied = Supplied.replaceAll("<br />", "</p>%0d%0a<p>");
		Supplied = Supplied.replaceAll("</em></p>", "</p>");
		Description = decodeTemplate(Description);	
				
		Features = decodeTemplate(Features);
		Supplied = decodeTemplate(Supplied);
		Subtitle = decodeTemplate(Subtitle);
		Save = decodeTemplate(Save);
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

	public String decodeTemplate(String data) {

		data = data.replaceAll("&quot;", "");
		data = data.replaceAll("&#39;", "''");
		data = data.replaceAll("&rsquo;", "''");
		data = data.replaceAll("&ndash;", "-");
		data = data.replaceAll("  ", " ");
		data = data.replaceAll("&apos;","'");
		data = data.replaceAll("&amp;","&");
		data = data.replaceAll("&lt;","<");
		data = data.replaceAll("&gt;",">");
		data = data.replaceAll("&nbsp;","");
		data = data.replaceAll("&iexcl;","¡");
		data = data.replaceAll("&cent;","¢");
		data = data.replaceAll("&pound;","£");
		data = data.replaceAll("&curren;","¤");
		data = data.replaceAll("&yen;","¥");
		data = data.replaceAll("&brvbar;","¦");
		data = data.replaceAll("&sect;","§");
		data = data.replaceAll("&uml;","¨");
		data = data.replaceAll("&copy;","©");
		data = data.replaceAll("&ordf;","ª");
		data = data.replaceAll("&laquo;","«");
		data = data.replaceAll("&not;","¬");
		data = data.replaceAll("&shy;","");
		data = data.replaceAll("&reg;","®");
		data = data.replaceAll("&macr;","¯");
		data = data.replaceAll("&deg;","°");
		data = data.replaceAll("&plusmn;","±");
		data = data.replaceAll("&sup2;","²");
		data = data.replaceAll("&sup3;","³");
		data = data.replaceAll("&acute;","´");
		data = data.replaceAll("&micro;","µ");
		data = data.replaceAll("&para;","¶");
		data = data.replaceAll("&middot;","·");
		data = data.replaceAll("&cedil;","¸");
		data = data.replaceAll("&sup1;","¹");
		data = data.replaceAll("&ordm;","º");
		data = data.replaceAll("&raquo;","»");
		data = data.replaceAll("&frac14;","¼");
		data = data.replaceAll("&frac12;","½");
		data = data.replaceAll("&frac34;","¾");
		data = data.replaceAll("&iquest;","¿");
		data = data.replaceAll("&times;","×");
		data = data.replaceAll("&divide;","÷");
		data = data.replaceAll("&Agrave;","À");
		data = data.replaceAll("&Aacute;","Á");
		data = data.replaceAll("&Acirc;","Â");
		data = data.replaceAll("&Atilde;","Ã");
		data = data.replaceAll("&Auml;","Ä");
		data = data.replaceAll("&Aring;","Å");
		data = data.replaceAll("&AElig;","Æ");
		data = data.replaceAll("&Ccedil;","Ç");
		data = data.replaceAll("&Egrave;","È");
		data = data.replaceAll("&Eacute;","É");
		data = data.replaceAll("&Ecirc;","Ê");
		data = data.replaceAll("&Euml;","Ë");
		data = data.replaceAll("&Igrave;","Ì");
		data = data.replaceAll("&Iacute;","Í");
		data = data.replaceAll("&Icirc;","Î");
		data = data.replaceAll("&Iuml;","Ï");
		data = data.replaceAll("&ETH;","Ð");
		data = data.replaceAll("&Ntilde;","Ñ");
		data = data.replaceAll("&Ograve;","Ò");
		data = data.replaceAll("&Oacute;","Ó");
		data = data.replaceAll("&Ocirc;","Ô");
		data = data.replaceAll("&Otilde;","Õ");
		data = data.replaceAll("&Ouml;","Ö");
		data = data.replaceAll("&Oslash;","Ø");
		data = data.replaceAll("&Ugrave;","Ù");
		data = data.replaceAll("&Uacute;","Ú");
		data = data.replaceAll("&Ucirc;","Û");
		data = data.replaceAll("&Uuml;","Ü");
		data = data.replaceAll("&Yacute;","Ý");
		data = data.replaceAll("&THORN;","Þ");
		data = data.replaceAll("&szlig;","ß");
		data = data.replaceAll("&agrave;","à");
		data = data.replaceAll("&aacute;","á");
		data = data.replaceAll("&acirc;","â");
		data = data.replaceAll("&atilde;","ã");
		data = data.replaceAll("&auml;","ä");
		data = data.replaceAll("&aring;","å");
		data = data.replaceAll("&aelig;","æ");
		data = data.replaceAll("&ccedil;","ç");
		data = data.replaceAll("&egrave;","è");
		data = data.replaceAll("&eacute;","é");
		data = data.replaceAll("&ecirc;","ê");
		data = data.replaceAll("&euml;","ë");
		data = data.replaceAll("&igrave;","ì");
		data = data.replaceAll("&iacute;","í");
		data = data.replaceAll("&icirc;","î");
		data = data.replaceAll("&iuml;","ï");
		data = data.replaceAll("&eth;","ð");
		data = data.replaceAll("&ntilde;","ñ");
		data = data.replaceAll("&ograve;","ò");
		data = data.replaceAll("&oacute;","ó");
		data = data.replaceAll("&ocirc;","ô");
		data = data.replaceAll("&otilde;","õ");
		data = data.replaceAll("&ouml;","ö");
		data = data.replaceAll("&oslash;","ø");
		data = data.replaceAll("&ugrave;","ù");
		data = data.replaceAll("&uacute;","ú");
		data = data.replaceAll("&ucirc;","û");
		data = data.replaceAll("&uuml;","ü");
		data = data.replaceAll("&yacute;","ý");
		data = data.replaceAll("&thorn;","þ");
		data = data.replaceAll("&yuml;","ÿ");


		
		return data;
	}
}