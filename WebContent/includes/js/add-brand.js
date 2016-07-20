$(document).ready(function() {
	
	$('#txt-brand_label').on("blur",function() {
		
		var brand_label = document.getElementById("txt-brand_label").value;
		var brand_label = brand_label.toUpperCase();
		checkBrandLabel(brand_label);	

		document.getElementById("txt-brand_label").value = brand_label;		
		
	})
	;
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
	$.get('addBrandServlet', 
	{
		brandLabel : label
	},	
		function(response) 
		{		
			if(response)
				{
					document.getElementById("lbl-brand_label").innerHTML = " Brand label already exist.";
				}
			else
				{
					document.getElementById("lbl-brand_label").innerHTML = "";
				}	
		});
}


function BrandValidation()
{
	var brand_name = document.getElementById("txt-brand_name").value;
	var brand_label = document.getElementById("txt-brand_label").value;
	var brand_directory = document.getElementById("txt-brand_directory").value;
	var brand_FPID = document.getElementById("txt-brand_FPID").value;
	var brand_packaging = document.getElementById("cbo-brand_packaging").value;
	var brand_label_status = document.getElementById('lbl-brand_label').innerHTML;
	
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
	
	else if(brand_directory.length < 1)
		{
			window.alert("Brand directory section should not be empty.");
			document.getElementById("txt-brand_directory").focus();
			return false;
		}
	
	else if(brand_FPID.length < 1)
		{
			window.alert("Brand directory section should not be empty.");
			document.getElementById("txt-brand_FPID").focus();
			return false;
		}
	
	else if(brand_packaging == "0")
		{
			window.alert("Please select brand packaging.");
			document.getElementById("cbo-brand_packaging").focus();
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