$(document).ready(function() 
{
	getBrands();
	getProductType();
	getLanguage();	
	
	$('#btn-update-description').click(function(){
		var status = descriptionValidation();		
		validateDescriptionUpdate(status); 
	});	
	
	$("#txtFeatures").mouseout(function() {
		var str = document.getElementById("txtFeatures").value;
		str = str.replace(/(?:\r\n|\r|\n)/g, ';');	
		str = strDescription(str);
		document.getElementById("txtFeatures").value = str;
	});	
	
	$("#txtSubtitle").on('input',function() {
		var str = document.getElementById("txtSubtitle").value;
		str = strDescription(str);
		str = str.toUpperCase();
		document.getElementById("txtSubtitle").value = str;
	});	
	
	
});

function descriptionValidation(){
	
	var result;
	var brand = document.getElementById("cboBrands").value;
	var prodType = document.getElementById("cboProductTypes").value;
	var language = document.getElementById("cboLanguages").value;
	var subtitle = document.getElementById("txtSubtitle").value;
	var description = CKEDITOR.instances.txtDescription.getData();
	var features = document.getElementById("txtFeatures").value;
	var supplied = CKEDITOR.instances.txtSupplied.getData();
	var save = document.getElementById("txtSave").value;

	if (brand == "0"){
		window.alert("Please select brand");
		document.getElementById("cboBrands").focus();
		return false;
	}
	else if (prodType == "0"){
		window.alert("Please select product type.");
		document.getElementById("cboProductTypes").focus();
		return false;
	}
	else if (language == "0"){
		window.alert("Please select language.");
		document.getElementById("cboLanguages").focus();
		return false;
	}
	else if (subtitle.length < 1){
		window.alert("Subtitle section should not be empty.");
		document.getElementById("txtSubtitle").focus();
		return false;
	}
	else if (description.length < 1){
		window.alert("Description section should not be empty.");
		CKEDITOR.instances.txtDescription.focus();
		return false;
	}
	else if (features.length < 1){
		window.alert("Features section should not be empty.");
		features = document.getElementById("txtFeatures").focus();
		return false;
	}
	else if (supplied.length < 1){
		window.alert("Supplied section should not be empty.");
		CKEDITOR.instances.txtSupplied.focus();
		return false;
	}	
	else if (save.length < 1){
		window.alert("Save section should not be empty.");
		document.getElementById("txtSave").focus();
		return false;
	}	
	else{
		return true;
	}	
}


function strDescription(str){		
	str = str.replace(/""/g, '"');
    str = str.replace(/ \• |^"\• |\•|\"/g,"");
    str = str.replace(/^"|^ |^[ ]*|"$/gm, "");
    str = str.replace(/‘|’/g, "'");
	str = str.replace("–", "-");
	str = str.replace(/“/g, '"');
	str = str.replace(/”/g, '"');
	i = 0, strLength = str.length;
	str = str.replace(/  /g, " ");
	return str;
}

function validateDescriptionUpdate(status)
{
	var brand = document.getElementById("cboBrands").value;
	var prodType = document.getElementById("cboProductTypes").value;
	var language = document.getElementById("cboLanguages").value;
	var subtitle = document.getElementById("txtSubtitle").value;
	var description = CKEDITOR.instances.txtDescription.getData();
	var features = document.getElementById("txtFeatures").value;
	var supplied = CKEDITOR.instances.txtSupplied.getData();
	var save = document.getElementById("txtSave").value;
	var descriptionID = document.getElementById("descriptionID").innerHTML;
	
	if (status)
	{
		var response = checkDescription(brand,prodType,language,descriptionID);
		if(response)
		{
			alert("description already exist.");
		}
		else
		{
			updateDescriptionTable(descriptionID, brandID, productID, languageID, subtitle, description, features, supplied, save);
		}
		
		
		
	}
	
}
function checkDescription(brand,prodType,language,descriptionID)
{
	var data = "Check Description";
	$.get('descriptionServlet',
			{
				method : data,
				brandID : brand,
				productID : prodType,
				languageID : language,
				descriptionID : descriptionID
			},	
				function(response) 
				{
					return response;					
				});	
	
}

function updateDescriptionTable(descriptionID, brandID, productID, languageID, subtitle, description, features, supplied, save){	
	var data = "Update Description";	
	$.post('descriptionServlet',
	{
		method : data,
		descriptionID : descriptionID,
		brandID : brand,
		productID : prodType,
		languageID : language,
		subtitle : subtitle,
		description : description,
		features : features,
		supplied : supplied,
		save : save
		
	},	
		function(response) 
		{	
			alert(response + "tadaaa");			
			
		});
}
