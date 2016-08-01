function getBrands()
{
	var getdata = "Brand";
	$.get('addDescriptionServlet', 
	{
		method : getdata				
	},
		function(response) 
		{		
			var cboBrands = $("#cboBrands");
			$.each(response, function(index, value) 
			{
				$('<option>').val(index).text(value).appendTo(cboBrands);
			});	
		});		
}

function getProductType()
{
	var getdata = "Product type";
	$.get('addDescriptionServlet', 
	{
		method : getdata				
	},
		function(response) 
		{	
			var productType = $("#cboProductTypes");
			$.each(response, function(index, value) 
			{
				$('<option>').val(index).text(value).appendTo(productType);
			});
		});	
}

function getLanguage()
{
	var getdata = "Language";
	$.get('addDescriptionServlet', 
	{
		method : getdata				
	},
		function(response) 
		{	
			var language = $("#cboLanguages");
			$.each(response, function(index, value) 
			{
				$('<option>').val(index).text(value).appendTo(language);
			});
	
		});	
}

//Get Brands from description_template table
function getBrandsDescriptionView()
{
	var getdata = "View Brands";
	$.get('descriptionServlet', 
	{
		method : getdata				
	},
		function(response){		
			var cboBrands = $("#view-cboBrands");
			$.each(response, function(index, value) 
			{
				$('<option>').val(index).text(value).appendTo(cboBrands);
			});	
		});		
}

//Get Product types from description_template table
function getProductTypesDescriptionView(brandID){
	var getdata = "View Product type";
	$.get('descriptionServlet', 
	{
		method : getdata,
		brandID : brandID
	},
		function(response){	
			var product_type = $("#view-cboProductTypes");
			product_type.find('option').remove();
			var select = document.getElementById('view-cboProductTypes');
			select.options[select.options.length] = new Option('Product Type', '0');
				$.each(response, function(index, value){
					$('<option>').val(index).text(value).appendTo(product_type);
				});								
		});
}

function getLanguageDescriptionView(brandID,productID){
	var getdata = "View Language";
	$.get('descriptionServlet', 
	{
		method : getdata,
		brandID : brandID,
		productID : productID
	},
		function(response){
			var language = $("#view-cboLanguages");
			language.find('option').remove();
			var select = document.getElementById('view-cboLanguages');
			select.options[select.options.length] = new Option('Language', '0');
				$.each(response, function(index, value) 
				{
					$('<option>').val(index).text(value).appendTo(language);
				});	
		});
}