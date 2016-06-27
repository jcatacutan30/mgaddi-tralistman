/**
 * 
 */

$(document).ready(function() {	
	
//populate brands
	var getdata = "Brand";
	$.get('updDescriptionServlet', 
			{
				data : getdata				
			},
			function(response) 
			{	
				var products = $("#cboBrands");
				$.each(response, function(index, value) 
				{
					$('<option>').val(index).text(value).appendTo(products);
				});
	
			});
	
	//populate Product types based on selected brand
	$('#cboBrands').change(function(event) 
			{		
				var brand = document.getElementById("cboBrands").value;
				if(brand == "0")
					{
					document.getElementById("cboProductTypes").disabled = true;
					}
				else
					{
					document.getElementById("cboProductTypes").disabled = false;
					}
				var getdata = "Product type";
				document.getElementById("cboLanguages").disabled = true;
				$.get('updDescriptionServlet', 
				{
					data : getdata,
					brandID : brand
				},
				function(response) 
				{	
					var products = $("#cboProductTypes");
					products.find('option').remove();
					var select = document.getElementById('cboProductTypes');
					select.options[select.options.length] = new Option('SELECT', '0');
					$.each(response, function(index, value) 
					{
						$('<option>').val(index).text(value).appendTo(products);
					});
		
					
				});

			});
	
//populate Product types based on selected product type

	$('#cboProductTypes').change(function(event) 
		{
		
			var prodType = document.getElementById("cboProductTypes").value;
			var brand = document.getElementById("cboBrands").value; 
			var getdata = "Language";
			document.getElementById("cboLanguages").disabled = false;
			$.get('updDescriptionServlet', 
			{
				data : getdata,
				brandID : brand,
				productType : prodType
				
			},
			function(response) 
			{
				var products = $("#cboLanguages");
				products.find('option').remove();
				var select = document.getElementById('cboLanguages');
				select.options[select.options.length] = new Option('SELECT', '0');
				$.each(response, function(index, value) 
				{
					$('<option>').val(index).text(value).appendTo(products);
				});	
			});

		});
	
	
	//get all data
	$('#cboLanguages').change(function(event) 
		{
		var prodType = document.getElementById("cboProductTypes").value;
		var brand = document.getElementById("cboBrands").value; 
		var language = document.getElementById("cboLanguages").value; 
		var getdata = "Get All";
		$.get('updDescriptionServlet', 
				{
					data : getdata,
					brandID : brand,
					productType : prodType,
					languageID : language					
				},
				function(response) 
				{	
					var subtitle = document.getElementById("txtSubtitle");
					var description = CKEDITOR.instances.txtDescription;
					var features = document.getElementById("txtFeatures");
					var supplied = CKEDITOR.instances.txtSupplied;
					var save = document.getElementById("txtSave");

					$.each(response, function(index, value) 
					{
						switch(index)
						{
						case "1":							
							description.setData(value);
						case "2":
							features.value = value;
						case "3":
							supplied.setData(value);
						case "4":
							save.value = value;
						case "5":
							subtitle.value = value;
						}					
						
					});
				});		
				
		});
	
});
