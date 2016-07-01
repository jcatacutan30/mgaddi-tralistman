/**
 * 
 */

$(document).ready(function() {	
	
//populate brands
	var getdata = "Brand";
	$.get('updateDescriptionServlet', 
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
						clearDesccriptionData();
						var lang = $("#cboProductTypes");
						lang.find('option').remove();		
						var select = document.getElementById('cboProductTypes');
						select.options[select.options.length] = new Option('SELECT', '0');	
						document.getElementById("cboProductTypes").disabled = true;	
						clearLanguage();
					}
				else
					{
						clearDesccriptionData();	
						clearLanguage();
						document.getElementById("cboProductTypes").disabled = false;	
							var getdata = "Product type";
							$.get('updateDescriptionServlet', 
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
					}
			
			});
	
//populate Product types based on selected product type

	$('#cboProductTypes').change(function(event) 
		{		
			var prodType = document.getElementById("cboProductTypes").value;
			if(prodType == "0")
				{
				clearDesccriptionData();
				clearLanguage();
				}
			else
				{
				clearDesccriptionData();
					var brand = document.getElementById("cboBrands").value; 
					var getdata = "Language";
					document.getElementById("cboLanguages").disabled = false;
					$.get('updateDescriptionServlet', 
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
				}
			

		});
	
	
	//get all data
	$('#cboLanguages').change(function(event) 
		{		
		var language = document.getElementById("cboLanguages").value; 
		if(language == "0")
			{
			clearDesccriptionData();			
			}
		else
			{
			var prodType = document.getElementById("cboProductTypes").value;
			var brand = document.getElementById("cboBrands").value; 
			var getdata = "Get All";
			$.get('updateDescriptionServlet', 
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
							if(index == 1)
							{
								
								var i = 0, strLength = value.length;
								
								for (i; i < strLength; i++) 
								{
									value = value.replace("</p>%0d%0a%0d%0a<p><span class=\"emphasize\">","<br /><br /><strong>");
									value = value.replace("</span>","</strong>");
								}												
								description.setData(value);
							}
							else if(index == 2)
							{
								features.value = value;
							}
							else if(index == 3)
							{
								value = value.replace('</p>%0d%0a%0d%0a<p class="note">','</p><p><em>');
								value = value.replace('</p>%0d%0a<p>','<br />');
								value = value.replace('</em></p>','</p>');
								supplied.setData(value);
							}
							else if(index == 4)
							{
								save.value = value;
							}
							else if(index == 5)
							{
								subtitle.value = value;
							}									
							
						});
					});	
			}
		alert(value);
				
		});
	
});
function clearDesccriptionData()
{
	document.getElementById("txtSubtitle").value ="";
	CKEDITOR.instances.txtDescription.setData("");
	document.getElementById("txtFeatures").value = "";
	CKEDITOR.instances.txtSupplied.setData("");
	document.getElementById("txtSave").value = "";
};

function clearLanguage()
{
	var lang = $("#cboLanguages");
	lang.find('option').remove();		
	var select = document.getElementById('cboLanguages');
	select.options[select.options.length] = new Option('SELECT', '0');	
	document.getElementById("cboLanguages").disabled = true;	
};