/*FUNCTIONS 
	getAllData
	filterDescriptionBrands
	filterDescriptionProducts
	filterDescriptionLanguages
FILE: global.js
*/
	

$(document).ready(function() {
	$('#main-page-header').html('DESCRIPTION PAGE');
	filterDescriptionBrands();
	displayDescriptionFilter(2,9,0);
	$('#view-description-BrandID').on('change',addEvent);												//FILTERING : DROPDOWN BRANDS
	$('#view-description-ProductID').on('change',addEvent);												//FILTERING : DROPDOWN PRODUCT TYPE
	$('#view-description-LanguageID').on('change',addEvent);											//FILTERING : DROPDOWN LANGUAGE
	/*$('#add-description-BrandID').on('change',addEvent);												//ADD MODAL : DROPDOWN BRANDS
	*/$('#add-description-ProductID').on('change',addEvent);												//ADD MODAL : DROPDOWN PRODUCT TYPE
	$('#add-description-LanguageID').on('change',addEvent);											//ADD MODAL : DROPDOWN LANGUAGE
	$('#update-description-ProductID').on('change',addEvent);												//UPDATE MODAL : DROPDOWN PRODUCT TYPE
	$('#update-description-LanguageID').on('change',addEvent);											//UPDATE MODAL : DROPDOWN LANGUAGE
	$("#view-description-add-modal").on("click", addEvent);												//BUTTON THAT DISPLAY -- ADD NEW DESCRIPTION MODAL
	$("#update-new-description").on("click", addEvent);													//MODAL BUTTON : UPDATE DESCRIPTION
    $("#add-new-description").on("click", addEvent);													//MODAL BUTTON : ADD NEW DESCRIPTION
	CKEDITOR.instances['add-description-Description'].on('blur', function() {
		getAddDescription("add-description");
     });
	CKEDITOR.instances['update-description-Description'].on('blur', function() {
		getAddDescription("update-description");
     });
});

function addEvent(e) {
	var eventClass = e.currentTarget.className;
	var eventId = e.delegateTarget.id;
	
	if (eventId == 'view-description-add-modal') {
		displayAddDescriptionModal();																	//DISPLAY : ADD DESCRIPTION MODAL
	} else if (eventClass == 'update-group'){
		getUpdateDescriptionElem(e);
	} else if (eventId == 'add-new-description'){			
		addNewDescription();
	} else if (eventId == 'update-new-description'){
		updateDescriptionValidation();
	} else if ((eventId == 'view-description-BrandID') || (eventId == 'view-description-ProductID') || (eventId == 'view-description-LanguageID')){
		filterDescription(eventId);																		//DESCRIPTION FILTER : POPULATE DROPDOWN
	} else if ((eventId == 'add-description-LanguageID') || (eventId == 'add-description-ProductID')){
		getAddDescription("add-description");
	}
	else if ((eventId == 'update-description-LanguageID') || (eventId == 'update-description-ProductID')){
		getAddDescription("update-description");
	}
}

/*############################ DESCRIPTION FILTER #############################*/
/*description page filtering*/
function filterDescription(eventId, e){
	
		if (eventId == "view-description-BrandID"){
			var brandID = $('#view-description-BrandID').val();
			if(brandID == "0"){																			//if brandID = 0 : productID && languageID set disabled = true
				$('#view-description-ProductID')
					.find('option')
					.remove()
					.end()
					.append('<option value="0"> SELECT - Product Type</option>'
				);
				$('#view-description-ProductID').prop('disabled', true);
				clearLanguage();
				$('#display-description-filter').html('');
			}
			else{																						//if brandID != 0 : productID set disabled = false
				$('#view-description-ProductID').prop('disabled', false);
				filterDescriptionProducts(brandID);														//populate all products where brandID =  selected brandID
				$('#display-description-filter').html('');															
		}
		}else if(eventId == "view-description-ProductID"){
			var productID = $('#view-description-ProductID').val();
			if(productID == "0"){
				clearLanguage();
				$('#display-description-filter').html('');

			} else{
				var productID = $('#view-description-ProductID').val();
				var brandID = $('#view-description-BrandID').val();
				clearLanguage();
				filterDescriptionLanguages(brandID, productID);
				var languageID = $('#view-description-LanguageID').val();
				$('#view-description-LanguageID').prop('disabled', false);
				$('#display-description-filter').html('');
				displayDescriptionFilter(brandID, productID, languageID);
			}

		}else if(eventId == "view-description-LanguageID"){
			var productID = $('#view-description-ProductID').val();
			var brandID = $('#view-description-BrandID').val();
			var languageID = $('#view-description-LanguageID').val();
			$('#display-description-filter').html('');
			displayDescriptionFilter(brandID, productID, languageID)
		}	
}


/*FILTERING DISPLAY IN DESCRIPTION PAGE*/
function displayDescriptionFilter(brandID, productID, languageID){
	var method = "display-description-filter";	
	$.get('descriptionServlet', 
	{		
		method : method,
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
					$('#display-description-filter').append('<div class="row description-ID">'+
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

/*this function will disable the filtering for language
if no brand/product type selected*/
function clearLanguage(){
	$('#view-description-LanguageID')
		.find('option')
		.remove()
		.end()
		.append('<option value="0"> SELECT - Language</option>'
	);
	$('#view-description-LanguageID').prop('disabled', true);
}/*############################################################################*/


/*################# DISPLAY DESCRIPTION MODAL : ADD || UPDATE ################*/
function displayAddDescriptionModal() {
	clearAddDescriptionModal();
	
	var params = {
	   	'add-description-BrandID': 'get-all-brands',
	   	'add-description-ProductID': 'get-all-products',
	   	'add-description-LanguageID': 'get-all-languages'
	}   
	getAllData(params);
    $('#add-description-modal').modal({
    	show: true
    });
    readyDescription("add-description-Features", "add-description-Subtitle");
}


/*get descriptionID, subtitleID and languageID 
 	once update-group button clicked*/
function getUpdateDescriptionElem(e){
	var groupID = e.currentTarget.dataset.grp;
	$("#groupID span").text(groupID);
	var subtitleID = $("#subtitleID").val();
	var languageID = $("#languageID").val();
	readyDescription("update-description-Features", "update-description-Subtitle");
	displayUpdateDescriptionModal(groupID,subtitleID,languageID);
}

function displayUpdateDescriptionModal(descriptionID, subtitleID, languageID){
	var params = {
			'update-description-BrandID': 'get-all-brands',
		   	'update-description-ProductID': 'get-all-products',
		   	'update-description-LanguageID': 'get-all-languages'
		} 
	getAllData(params);
	var getData = "description-filter-by-language";
    $.get('descriptionServlet', 
    {
        
        method : getData,
        descriptionID : descriptionID,
        subtitleID : subtitleID,
        languageID : languageID
    },
    function(response) 
    {    
        $.each(response, function(index, value) 
        {  	
            var description = value.description;
            description = description.replace(/<\/p>%0d%0a%0d%0a<p><span class=\"emphasize\">/g,"<\/p><p><strong>");  
            description = description.replace(/<\/span>/g,"<\/strong>");   	
            description = description.replace(/%0d%0a/g,"");
            description = description.replace(/<span class=\"emphasize\">/g,"<strong>");
            description = description.replace(/<\/span>/g,"<\/strong>");
        	var supplied = value.supplied;
        	supplied = supplied.replace(/<\/p>%0d%0a<p>/g,'<br \/>');
        	supplied = supplied.replace("<\/p>%0d%0a%0d%0a<p class=\"note\">","<\/p><p><em>");
        	supplied = supplied.replace("<\/p>%0d%0a<p class=\"note\">","<\/p><p><em>");
        	supplied = supplied.replace(/%0d%0a/g,"");
        	var subtitle = value.subtitle;
        	if(subtitle == "Subtitle not available"){
    			$('#update-description-Subtitle').val('');
        	} else {
    			$('#update-description-Subtitle').val(value.subtitle);
        	}
        	$('#update-description-DescriptionID').val(value.descriptionID);
        	$('#update-description-BrandID').val(value.brandID);
			$('#update-description-ProductID').val(value.productID);
			$('#update-description-LanguageID').val(value.languageID);
			CKEDITOR.instances['update-description-Description'].setData(description);
        	$('#update-description-Features').val(value.features);
        	CKEDITOR.instances['update-description-Supplied'].setData(supplied);
        	$('#update-description-Save').val(value.save);			
        });
        
    });
    

}

/*this function will reset the Add Description modal
except for Brands, Products and Language*/
function clearAddDescriptionModal(){
	$('#add-description-Subtitle').val('');
	CKEDITOR.instances['add-description-Description'].setData('');
	$('#add-description-Features').val('');
	CKEDITOR.instances['add-description-Supplied'].setData('');
	$('#add-description-Save').val('');
	$('#add-description-BrandID').focus();	
}/*############################################################################*/

/*############################# ADD DESCRIPTION MODAL - VALIDATION #############################*/
function descriptionValidation(eventID) {
	var elem_brandID = null;
	var elem_productID = null;
	var elem_languageID = null;
	var elem_subtitle = null;
	var elem_description = null;
	var elem_features = null;
	var elem_supplied = null;
	var elem_save = null;
	if (eventID == "add-new-description"){
		elem_brandID = "add-description-BrandID";
		elem_productID = "add-description-ProductID";
		elem_languageID = "add-description-LanguageID";
		elem_subtitle = "add-description-Subtitle";
		elem_description = "add-description-Description";
		elem_features = "add-description-Features";
		elem_supplied = "add-description-Supplied";
		elem_save = "add-description-Save";
	} else if (eventID == "update-new-description"){
		elem_brandID = "update-description-BrandID";
		elem_productID = "update-description-ProductID";
		elem_languageID = "update-description-LanguageID";
		elem_subtitle = "update-description-Subtitle";
		elem_description = "update-description-Description";
		elem_features = "update-description-Features";
		elem_supplied = "update-description-Supplied";
		elem_save = "update-description-Save";
	}
	
	var brandID = $('#' + elem_brandID + '').val();
	var productID = $('#' + elem_productID + '').val();
	var languageID = $('#' + elem_languageID + '').val();
	var subtitle = $('#' + elem_subtitle + '').val();
	var description = CKEDITOR.instances['' + elem_description + ''].getData();
	var features = $('#' + elem_features + '').val();
	var supplied = CKEDITOR.instances['' + elem_supplied + ''].getData();
	var save = $('#' + elem_save + '').val();
	features = features.replace(/ ; /g, ';');
	features = features.replace(/; /g, ';');
	features = features.replace(/ ;/g, ';');
	
	description = format(description);	
	supplied = format(supplied);	
	features = format(features);
	save = format(save);
	subtitle = format(subtitle);
	var result;
	if (brandID == "0") {
		$('#' + elem_brandID + '').focus();
		result = { status : false, message : 'Please select brand.'	};
	} else if (productID == "0") {
		result = { status : false, message : 'Please select product.'};
		$('#' + elem_productID + '').focus();
	} else if (languageID == "0") {
		result = { status : false, message : 'Please select language.'};
		$('#' + elem_languageID + '').focus();
	} else if (subtitle.length < 1) {
		result = { status : false, message : 'Subtitle section should not be empty.'};
		$('#' + elem_subtitle + '').focus();
	} else if (description.length < 1) {
		result = { status : false, message : 'Description section should not be empty.'};
		CKEDITOR.instances['' + elem_description + ''].focus();
	} else if (features.length < 1) {
		result = { status : false, message : 'Features section should not be empty.'};
		$('#' + elem_features + '').focus();
	} else if (supplied.length < 1) {
		result = { status : false, message : 'Supplied section should not be empty.'};
		CKEDITOR.instances['' + elem_supplied + ''].focus();
	} else if (save.length < 1) {
		result = { status : false, message : 'Save section should not be empty.'};
		$('#' + elem_save + '').focus();
	} else if (subtitle.length > 100){
		result = { status : false, message : 'Please change Subtitle. Maximum number of characters for this field is 100.'};
		$('#' + elem_subtitle + '').focus();
	}
	else{
		result =  {
			status : true,
			values : {
				method : eventID,
				brandID : brandID,
				productID : productID,
				languageID : languageID,
				subtitle : subtitle,
				description : description,
				features : features,
				supplied : supplied,
				save : save
			}			
		};
	}
		return result;
}

function getAddDescription (param) {
	console.log(param);
	var productID = null;
	var languageID = null;
	var description = null;
	var description_value = null;
	var save = null;
	var desc = null;

	if (param == "add-description") {
		productID = $('#add-description-ProductID').val();
		languageID = $('#add-description-LanguageID').val();
		description = CKEDITOR.instances['add-description-Description'].getData();
		save = "add-description-Save";
		desc = "add-description-Description";
	} else {
		productID = $('#update-description-ProductID').val();
		languageID = $('#update-description-LanguageID').val();
		description = CKEDITOR.instances['update-description-Description'].getData();
		console.log(languageID);
		save = "update-description-Save";
		desc = "update-description-Description";
	}	
	var getData = "get-description-format";
	$.get('descriptionServlet',
	{
		method : getData,
		productID : productID,
		languageID : languageID,
	},	
		function(response){
			$.each(response, function(index, value){
			if (index == "Features") {
				//$('#add-description-Features').val(value);
			} else if (index == "Description") {
				var val= value.split("|");
				$.each(val, function(index,value) {
					description = description.replace("<\/p><p>"+value+"","<\/p><p><strong>"+value+"<\/strong>");
				});
			} else if (index == "Supplied") {
				//CKEDITOR.instances['add-description-Supplied'].setData(value);
			} else if (index == "Save") {
				$('#'+save+'').val(value);
			}
			CKEDITOR.instances[''+desc+''].setData(description);
		});	
	});	
	    
}
/*############################# /ADD DESCRIPTION MODAL - VALIDATION #############################

/*######################## DESCRIPTION MODAL #########################*/
function readyDescription(elem_features, elem_subtitle){	
	$('#' + elem_features + '').mouseout(function() {
		var str = $('#' + elem_features + '').val()
		str = str.replace(/(?:\r\n|\r|\n)/g, ';');
		str = str.replace(/;;/g, ';');
		str = str.replace(/""/g, '"');
	    str = str.replace(/ \• |^"\• |\•/g,"");
	    str = str.replace(/^"|^ |^[ ]*|"$/gm, "");
	    str = str.replace(/‘|’/g, "'");
	    str = str.replace(/ +(?= )/g,'');
		str = str.replace(/  /g, " ");
		str = str.replace("–", "-");
		var last_char = str.substring(str.length -1);
		if(last_char == ";"){
			str = str.substring(0, str.length -1);
		}
		$('#' + elem_features + '').val(str);
	});	
	
	$('#' + elem_subtitle + '').on('input',function() {
		var str = $('#' + elem_subtitle + '').val()
		str = str.toUpperCase();
		str = str.replace(/""/g, '"');
	    str = str.replace(/ \• |^"\• |\•/g,"");
	    str = str.replace(/^"|^ |^[ ]*|"$/gm, "");
	    str = str.replace(/‘|’/g, "'");
	    str = str.replace(/ +(?= )/g,'');
		str = str.replace(/  /g, " ");
		str = str.replace("–", "-");
		$('#' + elem_subtitle + '').val(str);
	});  
}/*#############################################################################*/

/*########################## ADDING NEW DESCRIPTION ###########################*/
/*add description to description_template_content table*/
function addNewDescription(){
	var params = null;
	var result = descriptionValidation("add-new-description");
	if (result.status){
		params = result.values;	
		$.post('descriptionServlet',{
	           method : params.method,
	           brandID : params.brandID,
	           productID : params.productID,
	           languageID : params.languageID,
	           subtitle : params.subtitle,
	           description : params.description,
	           features : params.features,
	           supplied : params.supplied,
	           save : params.save
	       },	       
	        function(response) {
	        	if(response){
	    			alert("Done adding Description template!");
	    			filterDescriptionBrands();
	    			clearAddDescriptionModal();	    			     			
	    		}
	    		else{
	    			alert("Duplicate entry '" + params.brandID + "-" + params.productID + "-" + params.languageID + "' for key 'unique_description.'");
	    		}
	        });
		
	} else {
		alert(result.message);
	}
	
}/*############################################################################*/

/*############################ UPDATE DESCRIPTION #############################*/
/*add description to description_template_content table*/
function updateDescriptionValidation(){
	var params = null;
	var result = descriptionValidation("update-new-description");
	var descriptionID = $('#update-description-DescriptionID').val();
	if (result.status){
		params = result.values;	
		checkDescriptionTable(descriptionID, params.method, params.brandID, params.productID, params.languageID, params.subtitle, params.description, params.features, params.supplied, params.save);	
	} else {
		alert(result.message);
	}
}


/*this function will check if you can update the description or not*/
function checkDescriptionTable(descriptionID, method, brandID, productID, languageID, subtitle, description, features, supplied, save){
	var getData = "update-description-validation";
	$.get('descriptionServlet',
	{
		method : getData,
		brandID : brandID,
		productID : productID,
		languageID : languageID,
		descriptionID : descriptionID
	},	
		function(response){
			if(response){
				alert("Description already exists.");
			} else {
				updateDescriptionTable(descriptionID, method, brandID, productID, languageID, subtitle, description, features, supplied, save);
			}
		});	
	
}

/*update description to description_template_content table*/
function updateDescriptionTable(descriptionID, method, brandID, productID, languageID, subtitle, description, features, supplied, save){
	$.post('descriptionServlet',{
		 method : method,
	     brandID : brandID,
	     productID : productID,
	     languageID : languageID,
	     subtitle : subtitle,
	     description : description,
	     features : features,
	     supplied : supplied,
	     save : save,
	     descriptionID : descriptionID
    },	       
     function(response) {
     	if(response){
 			alert("Done updating Description template.");
			$('#display-description-filter').html('');
 			$('#update-description-modal').modal('hide');
 			var brandID = $('#view-description-BrandID').val();
			var productID = $('#view-description-ProductID').val();
			var languageID = $('#view-description-LanguageID').val();
			if ((brandID == "0") && (productID == "0") && (languageID == "0")) {
				brandID = $('#update-description-BrandID').val();
				productID = $('#update-description-ProductID').val();
				languageID = $('#update-description-LanguageID').val();
			}
			displayDescriptionFilter(brandID,productID,languageID);
 		}
 		else{
 			alert("Description already exists.");
 		}
     });
}/*############################################################################*/