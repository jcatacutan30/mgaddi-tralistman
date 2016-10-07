/*this function will remove all unwanted characters
kasi po hindi ko pa alam pano sila icconvert ng maayos sorry :( */
function format(str){
	str = str.replace(/&nbsp;/g, ' ');
	str = str.replace(/(<br \/><br \/><em>)/g, "</p>%0d%0a%0d%0a<p class=\"note\">");
	str = str.replace(/(<\/p><p><em>)/g, "</p>%0d%0a%0d%0a<p class=\"note\">");
	str = str.replace(/(<br \/><br \/>)/g, "<\/p>%0d%0a%0d%0a<p>")
	str = str.replace(/<\/p><p><strong>/g, "<\/p>%0d%0a%0d%0a<p><span class=\"emphasize\">");
	str = str.replace(/<strong>/g, "<span class=\"emphasize\">");
	str = str.replace(/<\/strong>/g, "<\/span>");
	str = str.replace(/<br \/>/g, "<\/p>%0d%0a<p>");
	str = str.replace(/<\/em>/g, "");
	str = str.replace(/“/g, '"');
	str = str.replace(/”/g, '"');
	str = str.replace(/""/g, '"');
	str = str.replace(/œ/g, "oe");
    str = str.replace(/ \• |^"\• |\•/g,"");
    str = str.replace(/^"|^ |^[ ]*|"$/gm, ""); 							// remove " on the first and last chars of string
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


