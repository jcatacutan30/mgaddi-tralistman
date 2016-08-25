/*this function will remove all unwanted characters
kasi po hindi ko pa alam pano sila icconvert ng maayos sorry :( */
function format(str){
	/*str = str.replace(/&Agrave;/g, 'À');
	str = str.replace(/&Aacute;/g, 'Á');
	str = str.replace(/&Acirc;/g, 'Â');
	str = str.replace(/&Atilde;/g, 'Ã');
	str = str.replace(/&Auml;/g, 'Ä');
	str = str.replace(/&Aring;/g, 'Å');
	str = str.replace(/&AElig;/g, 'Æ');
	str = str.replace(/&Ccedil;/g, 'Ç');
	str = str.replace(/&Egrave;/g, 'È');
	str = str.replace(/&Eacute;/g, 'É');
	str = str.replace(/&Ecirc;/g, 'Ê');
	str = str.replace(/&Euml;/g, 'Ë');
	str = str.replace(/&Igrave;/g, 'Ì');
	str = str.replace(/&Iacute;/g, 'Í');
	str = str.replace(/&Icirc;/g, 'Î');
	str = str.replace(/&Iuml;/g, 'Ï');
	str = str.replace(/&ETH;/g, 'Ð');
	str = str.replace(/&Ntilde;/g, 'Ñ');
	str = str.replace(/&Ograve;/g, 'Ò');
	str = str.replace(/&Oacute;/g, 'Ó');
	str = str.replace(/&Ocirc;/g, 'Ô');
	str = str.replace(/&Otilde;/g, 'Õ');
	str = str.replace(/&Ouml;/g, 'Ö');
	str = str.replace(/&Oslash;/g, 'Ø');
	str = str.replace(/&OElig;/g, 'Œ');
	str = str.replace(/&Scaron;/g, 'Š');
	str = str.replace(/&Ugrave;/g, 'Ù');
	str = str.replace(/&Uacute;/g, 'Ú');
	str = str.replace(/&Ucirc;/g, 'Û');
	str = str.replace(/&Uuml;/g, 'Ü');
	str = str.replace(/&Yacute;/g, 'Ý');
	str = str.replace(/&THORN;/g, 'Þ');
	str = str.replace(/&szlig;/g, 'ß');
	str = str.replace(/&agrave;/g, 'à');
	str = str.replace(/&aacute;/g, 'á');
	str = str.replace(/&acirc;/g, 'â');
	str = str.replace(/&atilde;/g, 'ã');
	str = str.replace(/&auml;/g, 'ä');
	str = str.replace(/&aring;/g, 'å');
	str = str.replace(/&aelig;/g, 'æ');
	str = str.replace(/&ccedil;/g, 'ç');
	str = str.replace(/&egrave;/g, 'è');
	str = str.replace(/&eacute;/g, 'é');
	str = str.replace(/&ecirc;/g, 'ê');
	str = str.replace(/&euml;/g, 'ë');
	str = str.replace(/&igrave;/g, 'ì');
	str = str.replace(/&iacute;/g, 'í');
	str = str.replace(/&icirc;/g, 'î');
	str = str.replace(/&iuml;/g, 'ï');
	str = str.replace(/&eth;/g, 'ð');
	str = str.replace(/&ntilde;/g, 'ñ');
	str = str.replace(/&ograve;/g, 'ò');
	str = str.replace(/&oacute;/g, 'ó');
	str = str.replace(/&ocirc;/g, 'ô');
	str = str.replace(/&otilde;/g, 'õ');
	str = str.replace(/&ouml;/g, 'ö');
	str = str.replace(/&oslash;/g, 'ø');
	str = str.replace(/&oelig;/g, 'œ');
	str = str.replace(/&scaron;/g, 'š');
	str = str.replace(/&ugrave;/g, 'ù');
	str = str.replace(/&uacute;/g, 'ú');
	str = str.replace(/&ucirc;/g, 'û');
	str = str.replace(/&uuml;/g, 'ü');
	str = str.replace(/&yacute;/g, 'ý');
	str = str.replace(/&yuml;/g, 'ÿ');
	str = str.replace(/&thorn;/g, 'þ');
	str = str.replace(/&#32;/g, '');
	str = str.replace(/&#33;/g, '!');
	str = str.replace(/&#34;/g, '"');
	str = str.replace(/&#35;/g, '#');
	str = str.replace(/&#36;/g, '$');
	str = str.replace(/&#37;/g, '%');
	str = str.replace(/&#38;/g, '&');
	str = str.replace(/&#39;/g, "'");
	str = str.replace(/&#40;/g, '(');
	str = str.replace(/&#41;/g, ')');
	str = str.replace(/&#42;/g, '*');
	str = str.replace(/&#43;/g, '+');
	str = str.replace(/&#44;/g, ',');
	str = str.replace(/&#45;/g, '-');
	str = str.replace(/&#46;/g, '.');
	str = str.replace(/&#47;/g, "/");
	str = str.replace(/&#48;/g, '0');
	str = str.replace(/&#49;/g, '1');
	str = str.replace(/&#50;/g, '2');
	str = str.replace(/&#51;/g, '3');
	str = str.replace(/&#52;/g, '4');
	str = str.replace(/&#53;/g, '5');
	str = str.replace(/&#54;/g, '6');
	str = str.replace(/&#55;/g, '7');
	str = str.replace(/&#56;/g, '8');
	str = str.replace(/&#57;/g, '9');
	str = str.replace(/&#58;/g, ':');
	str = str.replace(/&#59;/g, ';');
	str = str.replace(/&#60;/g, '<');
	str = str.replace(/&#61;/g, '=');
	str = str.replace(/&#62;/g, '>');
	str = str.replace(/&#63;/g, '?');
	str = str.replace(/&#64;/g, '@');
	str = str.replace(/&#91;/g, '[');
	str = str.replace(/&#92;/g, "\\");
	str = str.replace(/&#93;/g, ']');
	str = str.replace(/&#94;/g, '^');
	str = str.replace(/&#95;/g, '_');
	str = str.replace(/&#96;/g, '`');*/
	str = str.replace(/&nbsp;/g, ' ');
	str = str.replace(/["]+/g, '');
	str = str.replace(/(<br \/><br \/><em>)/g, "</p>%0d%0a%0d%0a<p class=\"note\">");
	str = str.replace(/(<\/p><p><em>)/g, "</p>%0d%0a%0d%0a<p class=\"note\">");
	str = str.replace(/(<br \/><br \/>)/g, "<\/p>%0d%0a%0d%0a<p>")
	str = str.replace(/<\/p><p><strong>/g, "<\/p>%0d%0a%0d%0a<p><span class=\"emphasize\">");
	str = str.replace(/<strong>/g, "<span class=\"emphasize\">");
	str = str.replace(/<\/strong>/g, "<\/span>");
	str = str.replace(/<br \/>/g, "<\/p>%0d%0a<p>");
	str = str.replace(/<\/em>/g, "");

	str = str.replace(/""/g, '"');
    str = str.replace(/ \• |^"\• |\•/g,"");
    str = str.replace(/^"|^ |^[ ]*|"$/gm, "");
    str = str.replace(/‘|’/g, "'");
    str = str.replace(/ +(?= )/g,'');
	str = str.replace(/  /g, " ");
	str = str.replace("–", "-");
	str = str.replace(/'/g, "''");

	return str;
}


/*############################# GLOBAL FUNCTIONS #############################*/
/*get all data from tables : brands, products and languages
and load automatically to description modal: ADD && UPDATE*/
function getAllData(params) { 	
	var data = null;
	$.each(params, function (index, value) {
	    $.get('globalServlet', {
	            method : value
	        },
	        function(response) {
	        	if(index.includes("Brand")){
	        		data = "Brand";
	        	} else if (index.includes("Product")){
	        		data = "Product Type";
	        	} else if (index.includes("Language")){
	        		data = "Language";
	        	}
	        	$('#' + index + '')
		        	.find('option')
		        	.remove()
		        	.end()
		        	.append('<option value="0"> SELECT - '+ data + '</option>'
	        	);
	            var select = $('#' + index + '');
	            $.each(response, function(index, value) {
	                $('<option>').val(index).text(value).appendTo(select);
	            });
	        });
	});
}

/*get all brands from description_template_content*/
function filterDescriptionBrands(){
	var getdata = "get-description-brands";
	$.get('descriptionServlet', 
	{
		method : getdata
		},
		function(response){	
			$('#view-description-BrandID')
				.find('option')
				.remove()
				.end()
				.append('<option value="0"> SELECT - Brand</option>'
			);
			var brandID = $('#view-description-BrandID');
			$.each(response, function(index, value){
				$('<option>').val(index).text(value).appendTo(brandID);
			});								
		});
}

/*get all product types from description_template_content
WHERE brandID = selected brand*/
function filterDescriptionProducts(brandID){
	var getdata = "get-description-products";
	$.get('descriptionServlet', 
	{
		method : getdata,
		brandID : brandID
	},
		function(response){	
			$('#view-description-ProductID')
				.find('option')
				.remove()
				.end()
				.append('<option value="0"> SELECT - Product Type</option>'
			);
			var productID = $('#view-description-ProductID');
			$.each(response, function(index, value){
				$('<option>').val(index).text(value).appendTo(productID);
			});								
		});
}

/*get all languages from description_template_content
WHERE brandID = selected brand AND productID = selected product*/
function filterDescriptionLanguages(brandID,productID){
	var getdata = "get-description-languages";
	$.get('descriptionServlet', 
	{
		method : getdata,
		brandID : brandID,
		productID : productID
	},
		function(response){	
			$('#view-description-LanguageID')
				.find('option')
				.remove()
				.end()
				.append('<option value="0"> SELECT - Language</option>'
			);
			var LanguageID = $('#view-description-LanguageID');
			$.each(response, function(index, value){
				$('<option>').val(index).text(value).appendTo(LanguageID);
			});								
		});
}

/*############################ /GLOBAL FUNCTIONS #############################*/


