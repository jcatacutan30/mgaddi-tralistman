$(document).ready(function() 
{
	updateDescriptionReady();
	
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

function updateDescriptionReady(){
	getBrandsDescriptionView();
	$('#view-cboBrands').change(function(event){
		var brandID = document.getElementById('view-cboBrands').value;
			if(brandID == "0"){		
				var productTypes = $("#view-cboProductTypes");
				productTypes.find('option').remove();		
				var select = document.getElementById('view-cboProductTypes');
				select.options[select.options.length] = new Option('Product Type', '0');	
				document.getElementById("view-cboProductTypes").disabled = true;	
				clearLanguageView();
				$('#display-record').html('');
			}
			else{
				document.getElementById("view-cboProductTypes").disabled = false;	
				getProductTypesDescriptionView(brandID);
				clearLanguageView();	
				$('#display-record').html('');
			}			
		});
	
	$('#view-cboProductTypes').change(function(event){	
		var brandID = document.getElementById("view-cboBrands").value;
		var productID = document.getElementById("view-cboProductTypes").value;
		var languageID = document.getElementById("view-cboLanguages").value;
			if(productID == "0"){
				var productTypes = $("#view-cboProductTypes");
				clearLanguageView();
				$('#display-record').html('');
				
			}
			else{
				var brandID = document.getElementById("view-cboBrands").value; 
				document.getElementById("view-cboLanguages").disabled = false;
				getLanguageDescriptionView(brandID,productID);
				$('#display-record').html('');
				viewAllDescription(brandID, productID, languageID);
				
				
			}
	});
	
	$('#view-cboLanguages').change(function(event){	
		var brandID = document.getElementById("view-cboBrands").value;
		var productID = document.getElementById("view-cboProductTypes").value;
		var languageID = document.getElementById("view-cboLanguages").value;
		$('#display-record').html('');
		viewAllDescription(brandID, productID, languageID);
	});
}
function clearLanguageView()
{
	var language = $("#view-cboLanguages");
	language.find('option').remove();		
	var select = document.getElementById('view-cboLanguages');
	select.options[select.options.length] = new Option('Language', '0');	
	document.getElementById("view-cboLanguages").disabled = true;	
};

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
		function(response){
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

function viewAllDescription(brandID, productID, languageID){
	var getdata = "View All Description";
	
	$.get('descriptionServlet', 
	{		
		method : getdata,
		brandID : brandID,
		productID: productID,
		languageID : languageID
	},
	function(response) 
	{	
		$.each(response, function(index, value) 
		{
			var producttype_Code = "H"+value.productType;
			if(producttype_Code == "HHCCR") producttype_Code= "HC";
			var description_content = value.description;
			var feat = value.features;
			var supplied = value.supplied;
			var brand = value.brand;
			if((brand == '') || (brand == ' '))
				brand = 'HCD';
			
			var language = value.language;
			var bgColor = "";
			var header_style = "";
			//console.log(language);
			if((language == 'English (UK)') ||(language == 'English(UK)')){
				language = 'UK';
				bgColor= 'bgColor-UK';
				header_style ='header-descript-UK';
			}
				
			else if((language == 'English (US)') ||(language == 'English(US)')){
				language = 'US';
				bgColor= 'bgColor-US';
			}
			else if(language == 'French'){
				language = 'FR';
				bgColor= 'bgColor-FR';
			}
			else if(language == 'German'){
				language = 'DE';
				bgColor= 'bgColor-DE';
			}
			else if(language == 'Italian'){
				language = 'IT';
				bgColor= 'bgColor-IT';
			}
			else if(language == 'Spanish'){
				language = 'ES';
				bgColor= 'bgColor-ES';
			}
			else{
				language = 'JP';
				bgColor= 'bgColor-JP';
			}
			feat = feat.replace(/;/g,'</li><li>');
			
			supplied = supplied.replace(/%0d%0a/g,'');
			//console.log(supplied);
			description_content = description_content.replace("</p>%0d%0a %0d%0a<p>", "</p><p>");
			description_content = description_content.replace(/%0d%0a/g,'');
			description_content = description_content.replace("</p>%0d%0a<p>", "</p><p>");
			description_content = description_content.replace("</p>%0d%0a<p>", "</p><p>");
			description_content = description_content.replace("</p>%0d%0a<p>", "</p><p>");
			description_content = description_content.replace("</p>%0d%0a", "</p><p>");
			description_content = description_content.replace("</p>%0d%0a%0d%0a<p>", "</p><p>");
			description_content = description_content.replace("</p>%0d%0a%0d%0a<p>", "</p><p>");
			$('#display-record').append('<div class="row description-ID">'+
											'<div id="'+value.descriptionID+'" class="description-container">'+
												'<div class="row-eq-height">'+
													'<div class="col-lg-3 description-information '+bgColor+'">'+
														'<div class="col-lg-6 descript-product">'+
															'<span>'+producttype_Code+'</span>'+
														'</div>'+
														'<div class="col-lg-4 descript-brand">'+
															'<span>'+brand+'</span>'+
														'</div>'+
														'<div class="col-lg-2 descript-language">'+
															'<span>'+language+'</span>'+
														'</div>'+
														'<div class="col-lg-12 subtitle-text">'+
															'<h3>'+value.subtitle+'</h3>'+
														'</div>'+
													'</div>'+
													'<div class="col-lg-9 description-content">'+
														'<div class="description-data col-lg-6">'+
															'<h5>Description: </h5>'+
															description_content+
														'</div>'+
														'<div class="col-lg-6 description-feature-supplied-part">'+
															'<div class="row feature-supplied-group">'+
																'<div class="col-lg-6 col-md-6 col-sm-12 col-xs-12 feature-group">'+
																	'<h5>Features</h5>'+
																	'<ul style="padding-left: 6%;">'+
																		'<li>'+feat+'</li>'+
																	'</ul>'+
																'</div>'+
																'<div class="col-lg-6 col-md-6 col-sm-6 col-xs-6 supplied-group" >'+
																	'<h5>Supplied</h5>'+
																	supplied+
																'</div>'+
															'</div>'+
															'<div class="row description-save-update-group">'+
																'<div class="col-lg-9 col-md-8 save-group">'+
																	'<h5>Save:</h5>'+
																	value.save+
																'</div>'+
																'<div class="col-lg-3">'+
																	'<div class="update-group" data-grp="'+value.descriptionID+'" data-toggle="modal" href="#myModal">'+
																		'<i class="fa fa-pencil fa-3x "></i>'+
																	'</div'+
																'</div>'+
															'</div>'+
														'</div>'+
													'</div>'+
												'</div>'+
											'</div>'+
										'</div>');
		
			
		});
		
		
		$(".update-group").on("click", addEvent);
	});
}

function addEvent(e){
	var eventClass = e.currentTarget.className;
		if(eventClass == 'update-group'){
			
			description_update_modal(e);
		}
}

function description_update_modal(e){
	var groupID = e.currentTarget.dataset.grp;
	$("#groupID span").text(groupID);
	viewDescriptionModal(groupID);
    
}


/*UPDATE DESCRIPTION MODAL*/
function viewDescriptionModal(descriptionID)
{
	console.log(descriptionID);
	var getdata = "View Description";
    
    $.get('descriptionServlet', 
    {
        
        method : getdata,
        descriptionID : descriptionID        
    },
    function(response) 
    {    
        $.each(response, function(index, value) 
        {    
        	value = value.replace(/%0d%0a/g,'');
        	console.log(index + " " + value);
        	var subtitle = document.getElementById("txtSubtitle");
			var description = CKEDITOR.instances.txtDescription;
			var features = document.getElementById("txtFeatures");
			var supplied = CKEDITOR.instances.txtSupplied;
			var save = document.getElementById("txtSave");
			subtitle.value = value.subtitle;
        	/*else if(index == "Description")
        	{
        		value = value.replace(/<\/p> <p><span class=\"emphasize\">/g,"</p><p><strong>");  
        		value = value.replace(/<\/p><p><span class=\"emphasize\">/g,"</p><p><strong>");        		
        		value = value.replace(/<\/span>/g,"</strong>");
        		description.setData(value);
        		console.log("DESCRITION " + value )

        	}
        	else if(index == "Supplied")
        	{
        		value = value.replace("</p><p>","<br>");
        		value = value.replace(/<\/p><p class=\"note\">/g,"</p><p><em>")
        		value = value.replace(/<\/p><p class=note>/g,"</p><p><em>")
        		value = value.replace(/<\/p><p class=note>/g,"</p><p><em>")

        		var lastString = value.substr(0,value.length -4);
        		var newValue =  lastString + "</em></p>";
        		supplied.setData(newValue);
        		console.log("DESCRITION " + newValue )


        	}
        	else if(index == "Features")
        	{
        		features.value = value;
        		console.log("DESCRITION " + value )


        	}
        	else if(index == "Save")
        	{
        		save.value = value;

        	}
        	
        	else if (index == "BrandID")
        	{
        		
        		document.getElementById("cboBrands").selectedIndex = value;
        		
        	}
        	else if (index == "ProductID")
        	{
        		document.getElementById("cboProductTypes").selectedIndex = value;

        	}
        	else if (index == "LanguageID")
        	{
        		document.getElementById("cboLanguages").selectedIndex = value;      	
        		
        	}
        	else if (index == "ID")
        	{
        		document.getElementById("descriptionID").innerHTML = value;      	
        		
        	}*/
            
            
        });
        
    });
}

/*END - - UPDATE DESCRIPTION MODAL*/






