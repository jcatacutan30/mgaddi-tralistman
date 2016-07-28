/**
 * 
 */
$(document).ready(function() 
{	
	getBrandID();
	
	document.getElementById("txt-brand_directory").value = "templates_ebay/";
	$('#txt-brand_label').on('input',function() {
		
		var brand_label = document.getElementById("txt-brand_label").value;
		var brand_label = brand_label.toUpperCase();
		checkBrandLabel(brand_label);
		document.getElementById("txt-brand_label").value = brand_label;				
	});
	
$('#cbo-packaging').change('click',function() {
		
	var a = document.getElementById("cbo-packaging").checked;
	alert(a);
		
	});

});

function checkValue(evt)
{
   var charCode = (evt.which) ? evt.which : event.keyCode
   if (charCode > 31 && (charCode < 48 || charCode > 57))
      return false;

   return true;
}

function checkBrandLabel(label)
{
	var getdata = "check-BrandLabel";	
	$.get('addBrandServlet', 
	{
		brandLabel : label,
		data : getdata
	},	
		function(response) 
		{		
			if(response)
				{
					document.getElementById("status-brand_label").innerHTML = " Brand label already exist.";
					document.getElementById("txt-brand_directory").value = "templates_ebay/" + label.toLowerCase();
				}
			else
				{
				
					document.getElementById("status-brand_label").innerHTML = "";
					document.getElementById("txt-brand_directory").value = "templates_ebay/" + label.toLowerCase();
				}	
		});
}

function getBrandID()
{
	var getdata = "get-BrandID";	
	$.get('addBrandServlet', 
	{
		data : getdata
	},	
		function(response) 
		{		
			if(response)
				{
					document.getElementById("txt-brand_FPID").value = response;
				}
			else
				{
				document.getElementById("txt-brand_FPID").value = "";
				}	
		});
}


function BrandValidation()
{
	var brand_name = document.getElementById("txt-brand_name").value;
	var brand_label = document.getElementById("txt-brand_label").value;
	var brand_directory = document.getElementById("txt-brand_directory").value;
	var brand_FPID = document.getElementById("txt-brand_FPID").value;
	var brand_label_status = document.getElementById('status-brand_label').innerHTML;
	if(brand_name.length < 1)
		{
			window.alert("Brand name section should not be empty.");
			document.getElementById("txt-brand_name").focus();
			return false;
		}
	
	else if(brand_label.length < 1)
		{
			window.alert("Brand label section should not be empty.");
			document.getElementById("txt-brand_label").focus();
			return false;
		}
	
	else if((brand_directory.length < 1) ||(brand_directory == "templates_ebay/"))
		{
			window.alert("Brand directory section should not be empty.");
			document.getElementById("txt-brand_directory").focus();
			return false;
		}
	
	else if(brand_FPID.length < 1)
		{
			window.alert("Brand FPID section should not be empty.");
			document.getElementById("txt-brand_FPID").focus();
			return false;
		}
	
	else if (brand_label_status != "")
		{
			window.alert("Please change brand label.");
			document.getElementById("txt-brand_label").select();
			return false;		
		}
	else
		{
			return true;
		}
}