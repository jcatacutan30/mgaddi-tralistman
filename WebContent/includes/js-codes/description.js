$(document).ready(function(){
	load_cboReady();
	viewAllDescription(2,9,0);
	$("#btn-update-description").on("click", addEvent);
	$("#btn-add-description").on("click", addEvent);
	$("#btn-save-description").on("click", addEvent);
	
	$("#add-txtFeatures").mouseout(function() {
		var str = document.getElementById("add-txtFeatures").value;
		str = str.replace(/(?:\r\n|\r|\n)/g, ';');	
		str = strDescription(str);
		document.getElementById("add-txtFeatures").value = str;
	});	
	
	$("#add-txtSubtitle").on('input',function() {
		var str = document.getElementById("add-txtSubtitle").value;
		str = strDescription(str);
		str = str.toUpperCase();
		document.getElementById("add-txtSubtitle").value = str;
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

function load_cboReady(){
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
														'<div class="col-lg-2 descript-language" id = "view-description">'+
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
																	'<div class="update-group" data-grp="'+value.descriptionID+'" data-toggle="modal" href="#update-description-modal">'+
																		'<i class="fa fa-pencil fa-3x "></i>'+
																		'<input type= "text" id = "subtitleID" value = "'+value.subtitleID+'" style="display:none;"/>'+
																		'<input type= "text" id = "languageID" value = "'+value.languageID+'" style="display:none;"/>'+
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

function description_update_modal(e){
	var groupID = e.currentTarget.dataset.grp;
	$("#groupID span").text(groupID);
	var subtitleID = $("#subtitleID").val();
	var languageID = $("#languageID").val();
	viewDescriptionModal(groupID,subtitleID,languageID);
    
}

function viewDescriptionModal(descriptionID,subtitleID,languageID)
{
	var brands =  ("cboBrands");
	var product = ("cboProductTypes");
	var language = ("cboLanguages");
	getBrands(brands);
	getProductType(product);
	getLanguage(language);
	
	var getdata = "View Description";
    
    $.get('descriptionServlet', 
    {
        
        method : getdata,
        descriptionID : descriptionID,
        subtitleID : subtitleID,
        languageID : languageID
    },
    function(response) 
    {    
        $.each(response, function(index, value) 
        { 	
        	var brand = document.getElementById("cboBrands");
        	var productType = document.getElementById("cboProductTypes");
        	var language = document.getElementById("cboLanguages");
        	var subtitle = document.getElementById("txtSubtitle");
			var description = CKEDITOR.instances.txtDescription;
			var features = document.getElementById("txtFeatures");
			var supplied = CKEDITOR.instances.txtSupplied;
			var save = document.getElementById("txtSave");
			var descriptionID  = document.getElementById("updateDescriptionID");
			console.log(value.descriptionID);
        	var descriptionVal = value.description;
        	descriptionVal =  descriptionVal.replace(/%0d%0a/g,'');
        	descriptionVal = descriptionVal.replace(/<\/p> <p><span class=\"emphasize\">/g,"</p><p><strong>");  
        	descriptionVal = descriptionVal.replace(/<\/p><p><span class=\"emphasize\">/g,"</p><p><strong>");        		
        	descriptionVal = descriptionVal.replace(/<\/span>/g,"</strong>");
    		
        	var suppliedVal = value.supplied;
        	suppliedVal = suppliedVal.replace(/%0d%0a/g,'');
        	suppliedVal = suppliedVal.replace("</p><p>","<br>");
        	suppliedVal = suppliedVal.replace(/<\/p><p class=\"note\">/g,"</p><p><em>");
    		suppliedVal = suppliedVal.replace(/<\/p><p class=note>/g,"</p><p><em>");
    		suppliedVal = suppliedVal.replace(/<\/p><p class=note>/g,"</p><p><em>");
    		
			console.log("asdasd " + value.brandID);
			$('#cboBrands').val(value.brandID);
/*			brand.selectedIndex = document.getElementById("view-cboBrands").value;
*/			productType.selectedIndex = value.productID;
			language.selectedIndex = value.languageID;
			subtitle.value = value.subtitle;
			description.setData(descriptionVal);
			features.value = value.features;
			supplied.setData(suppliedVal);
			save.value = value.save;  
			descriptionID.value = value.descriptionID;
            
        });
        
    });
}

function updateDescription()
{
	var status = updateDescriptionValidation();
	
	var brandID = document.getElementById("cboBrands").value;
	var productID = document.getElementById("cboProductTypes").value;
	var languageID = document.getElementById("cboLanguages").value;
	var subtitle = document.getElementById("txtSubtitle").value;
	var description = CKEDITOR.instances.txtDescription.getData();
	var features = document.getElementById("txtFeatures").value;
	var supplied = CKEDITOR.instances.txtSupplied.getData();
	var save = document.getElementById("txtSave").value;
	var descriptionID = document.getElementById("updateDescriptionID").value;
	console.log(descriptionID);
	
	if (status)
	{
		var response = checkDescription(brandID,productID,languageID,descriptionID);
		if(response)
		{
			updateDescriptionTable(descriptionID, brandID, productID, languageID, subtitle, description, features, supplied, save);
			
		}
		else
		{
			alert("description already exist.");	
			
			

		}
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

function updateDescriptionValidation(){
	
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
function addEvent(e){
	var eventClass = e.currentTarget.className;
		if(eventClass == 'update-group'){			
			description_update_modal(e);
		}
		
		else if(eventClass == 'btn-add-description'){
			description_add_modal();
		}
		
		else if(eventClass == 'btn-description-save'){
			var status = descriptionValidation();
		}
		
		else if(e.delegateTarget.id == 'btn-update-description'){
			updateDescription();
		}
		else if(e.delegateTarget.id == 'btn-save-description'){
			addDescription();
		}
			
}
/*ADD DESCRIPTION*/
function description_add_modal(){
	var brands =  ("add-cboBrands");
	var product = ("add-cboProductTypes");
	var language = ("add-cboLanguages");
	getBrands(brands);
	getProductType(product);
	getLanguage(language);
	$('#add-description-modal').modal({show:true})
}
function addDescription(){
	var status = addDescriptionValidation();
	var brandID = document.getElementById("add-cboBrands").value;
	var productID = document.getElementById("add-cboProductTypes").value;
	var languageID = document.getElementById("add-cboLanguages").value;
	var subtitle = document.getElementById("add-txtSubtitle").value;
	var description = CKEDITOR.instances.addtxtDescription.getData();
	var features = document.getElementById("add-txtFeatures").value;
	var supplied = CKEDITOR.instances.addtxtSupplied.getData();
	var save = document.getElementById("add-txtSave").value;
	
	if(status){
		checkDescriptionIDs(brandID,productID,languageID,subtitle,description,features,supplied,save);
			
	}	
}

function addDescriptionTable(brandID,productID,languageID,subtitle,description,features,supplied,save){
	var data = "Add Description";	
	$.post('descriptionServlet',
	{
		method : data,
		brandID : brandID,
		productID : productID,
		languageID : languageID,
		subtitle : subtitle,
		description : description,
		features : features,
		supplied : supplied,
		save : save
		
	},	
		function(response) 
		{	
		console.log("If descriptio added" + response);
		if(response){
			alert("Done adding Description template!");
			$('#add-description-modal').modal('hide');
		}
		else{
			alert("OMG! may error :(!");
			
		}
		
		
	});
	
}
function checkDescriptionIDs(brandID,productID,languageID,subtitle,description,features,supplied,save){
	var data = "Add Check Description";
	$.get('descriptionServlet',
	{
		method : data,
		brandID : brandID,
		productID : productID,
		languageID : languageID,
	},	
		function(response){
			if(response){
				alert("Description already exist.");
			}
			else{
				addDescriptionTable(brandID,productID,languageID,subtitle,description,features,supplied,save)	
			}						
		});	
}

function addDescriptionValidation(){
	
	var result;
	var brand = document.getElementById("add-cboBrands").value;
	var prodType = document.getElementById("add-cboProductTypes").value;
	var language = document.getElementById("add-cboLanguages").value;
	var subtitle = document.getElementById("add-txtSubtitle").value;
	var description = CKEDITOR.instances.addtxtDescription.getData();
	var features = document.getElementById("add-txtFeatures").value;
	var supplied = CKEDITOR.instances.addtxtSupplied.getData();
	var save = document.getElementById("add-txtSave").value;

	if (brand == "0"){
		window.alert("Please select brand");
		document.getElementById("add-cboBrands").focus();
		return false;
	}
	else if (prodType == "0"){
		window.alert("Please select product type.");
		document.getElementById("add-cboProductTypes").focus();
		return false;
	}
	else if (language == "0"){
		window.alert("Please select language.");
		document.getElementById("add-cboLanguages").focus();
		return false;
	}
	else if (subtitle.length < 1){
		window.alert("Subtitle section should not be empty.");
		document.getElementById("add-txtSubtitle").focus();
		return false;
	}
	else if (description.length < 1){
		window.alert("Description section should not be empty.");
		CKEDITOR.instances.addtxtDescription.focus();
		return false;
	}
	else if (features.length < 1){
		window.alert("Features section should not be empty.");
		features = document.getElementById("add-txtFeatures").focus();
		return false;
	}
	else if (supplied.length < 1){
		window.alert("Supplied section should not be empty.");
		CKEDITOR.instances.addtxtSupplied.focus();
		return false;
	}	
	else if (save.length < 1){
		window.alert("Save section should not be empty.");
		document.getElementById("add-txtSave").focus();
		return false;
	}	
	else{
		return true;
	}	
}


/*UPDATE DESCRIPTION*/
function checkDescription(brandID,productID,languageID,descriptionID)
{
	var data = "Check Description";
	$.get('descriptionServlet',
	{
		method : data,
		brandID : brandID,
		productID : productID,
		languageID : languageID,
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
		brandID : brandID,
		productID : productID,
		languageID : languageID,
		subtitle : subtitle,
		description : description,
		features : features,
		supplied : supplied,
		save : save
		
	},	
		function(response) 
		{	
		if(response){
			alert("DONE UPDATING DESCRIPTION");	
			/*var brands =  ("view-cboBrands");
			var product = ("view-cboProductTypes");
			var language = ("view-cboLanguages");*/
		    $('#update-description-modal').modal('hide');
			location.reload();
		}
		else{
			alert("existing description");
		}

		    
			
			/*getBrands(brands);
			getProductType(product);
			getLanguage(language);
			brand = document.getElementById("view-cboBrands");
			product = document.getElementById("view-cboProductTypes");
			language = document.getElementById("view-cboLanguages");
			brand.selectedIndex = brandID;
			product.selectedIndex = productID;
			language.selectedIndex = languageID*/

		});	
}
/*END UPDATE DESCRIPTION*/