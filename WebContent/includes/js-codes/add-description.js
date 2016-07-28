
$(document).ready(function() 
{	

	getBrands();
	getProductType();
	getLanguage();
	
		$("#txtSubtitle").on('input',function() {
			var str = document.getElementById("txtSubtitle").value;
			var str = strDescription(str);
			var str = str.toUpperCase();
			document.getElementById("txtSubtitle").value = str;
		});	
		
		$("#txtFeatures").mouseout(function() {
			var str = document.getElementById("txtFeatures").value;
			var str = str.replace(/(?:\r\n|\r|\n)/g, ';');	
			var str = strDescription(str);
			document.getElementById("txtFeatures").value = str;

		});	 
		

	
}); 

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
 
function strDescription(str) 
{		
	var str = str.replace(/""/g, '"');
    var str = str.replace(/ \• |^"\• |\•|\"/g,"");
    var str = str.replace(/^"|^ |^[ ]*|"$/gm, "");
    var str = str.replace(/‘|’/g, "'");
	var str = str.replace("–", "-");
	var str = str.replace(/“/g, '"');
	var str = str.replace(/”/g, '"');
	var i = 0, strLength = str.length;
		for(i; i < strLength; i++) 
		{
			str = str.replace("  ", " ");
		}
	return str;
}
function DescriptionValidation() 
{
	var result;
	var brand = document.getElementById("cboBrands").value;
	var prodType = document.getElementById("cboProductTypes").value;
	var language = document.getElementById("cboLanguages").value;
	var subtitle = document.getElementById("txtSubtitle").value;
	var description = CKEDITOR.instances.txtDescription.getData();
	var features = document.getElementById("txtFeatures").value;
	var supplied = CKEDITOR.instances.txtSupplied.getData();
	var save = document.getElementById("txtSave").value;

	if (brand == "0") 
	{
		window.alert("Please select brand");
		document.getElementById("cboBrands").focus();
		return false;
	}

	else if (prodType == "0") 
	{
		window.alert("Please select product type.");
		document.getElementById("cboProductTypes").focus();
		return false;
	}

	else if (language == "0") 
	{
		window.alert("Please select language.");
		document.getElementById("cboLanguages").focus();
		return false;
	}

	else if (subtitle.length < 1) 
	{
		window.alert("Subtitle section should not be empty.");
		document.getElementById("txtSubtitle").focus();
		return false;
	}

	else if (description.length < 1) 
	{
		window.alert("Description section should not be empty.");
		CKEDITOR.instances.txtDescription.focus();
		return false;
	}

	else if (features.length < 1) 
	{
		window.alert("Features section should not be empty.");
		features = document.getElementById("txtFeatures").focus();
		return false;
	}

	else if (supplied.length < 1) 
	{
		window.alert("Supplied section should not be empty.");
		CKEDITOR.instances.txtSupplied.focus();
		return false;
	}
	
	else if (save.length < 1) 
	{
		window.alert("Save section should not be empty.");
		document.getElementById("txtSave").focus();
		return false;
	}
	
	else 
	{
		return true;
	}

}
