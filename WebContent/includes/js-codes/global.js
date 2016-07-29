function getBrands()
{
	var getdata = "Brand";
	$.get('addDescriptionServlet', 
	{
		data : getdata				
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
		data : getdata				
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
		data : getdata				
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