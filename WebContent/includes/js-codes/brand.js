/*Template directory = templates_ebay/ + brandlabel
BrandFPID = brandID*/


$(document).ready(function() {
	$('#main-page-header').html('BRAND PAGE');
	$("#view-brand-add-modal").on("click", addEvent);
	$("#add-new-brand").on("click", addEvent);
	$("#update-new-brand").on("click", addEvent);
	$("#brand-filter-dropdown").on("change", addEvent);
	$('#brand-search').on('input',function() {															//Brand Search function
		var keyword = $('#brand-search').val();
		var filter =  $('#brand-filter-dropdown').val();
		filterBrand(keyword, filter);		
	});
	filterBrand(" ", "0");																				//LOAD BRANDS TO TABLE
	var params = {'update-brand-BrandFPID': 'get-all-brands'} ;
	getAllData(params);
});

function addEvent(e) {
	var eventClass = e.currentTarget.className;
	var eventId = e.delegateTarget.id;
	if (eventId == 'view-brand-add-modal') {
		displayAddBrandModal();
		
	} else if(eventId == 'add-new-brand'){
		addNewBrand();
		
	} else if(eventClass == "update-group"){
		getUpdateBrandElem(e);
	} else if(eventId == 'update-new-brand'){
		updateBrandValidation();
	} else if(eventId == 'brand-filter-dropdown'){
		var keyword = $('#brand-search').val();
		var filter =  $('#brand-filter-dropdown').val();
		filterBrand(keyword, filter);	
	}
}

/*#################### DISPLAY BRAND MODAL : ADD || UPDATE ###################*/
function displayAddBrandModal(){
	var params = {'add-brand-BrandFPID': 'get-all-brands'} ;
	getAllData(params);
	clearAddBrandModal();	
    $('#add-brand-modal').modal({
    	show: true
    });	
	$('#add-brand-HasOwnBrandFPID').attr('checked', true);
	$('#add-brand-BrandFPID').prop('disabled', true);
    readyBrand("0","add-brand-BrandLabel","add-brand-BrandFPID", "add-brand-HasOwnBrandFPID","add-brand-BrandLabelStatus","add-brand-BrandDirectory");
}

function getUpdateBrandElem(e){
	var brandID = e.currentTarget.dataset.grp;
	readyBrand(brandID, "update-brand-BrandLabel","update-brand-BrandFPID", "update-brand-HasOwnBrandFPID","update-brand-BrandLabelStatus","update-brand-BrandDirectory");
	displayUpdateBrandModal(brandID);
}

function displayUpdateBrandModal (brandID){
	var getData = "brand-filter-by-brandID";
    $.get('brandServlet', 
    {
        method : getData,
        brandID : brandID
    },
    function(response) 
    {    
        $.each(response, function(index, value) 
        {    	
        	var hasPackaging = value.hasPackaging;
        	var hasMaxSizePackaging = value.hasMaxSizePackaging;
        	var isCustom = value.isCustom;
        	var enOnly = value.enOnly;
        	$('#update-brand-BrandName').val(value.brandName);
        	$('#update-brand-BrandLabel').val(value.brandLabel);
        	$('#update-brand-BrandDirectory').val(value.templateDirectory); 	
        	$('#update-brand-BrandFPID').val(value.brandFPID);
        	if (hasPackaging == "0"){
        		$('#update-brand-HasPackaging').attr('checked', false);
        	} else {
        		$('#update-brand-HasPackaging').attr('checked', true);
        	}
        	if (hasMaxSizePackaging == "0"){
        		$('#update-brand-HasMaxSizePackaging').attr('checked', false);
        	} else {
        		$('#update-brand-HasMaxSizePackaging').attr('checked', true);
        	}
        	if (isCustom == "0"){
        		$('#update-brand-IsCustom').attr('checked', false);
        	} else {
        		$('#update-brand-IsCustom').attr('checked', true);
        	}
        	if (enOnly == "0"){
        		$('#update-brand-ENOnly').attr('checked', false);
        	} else {
        		$('#update-brand-ENOnly').attr('checked', true);
        	}
        	$('#update-brand-BrandID').val(value.brandID);
        });
        
    });
	
}

function clearAddBrandModal(){
	$('#add-brand-BrandName').val('');
	$('#add-brand-BrandLabel').val('');
	$('#add-brand-BrandLabelStatus').val('');
	$('#add-brand-BrandDirectory').val('templates_ebay/');
	$('#add-brand-BrandFPID').val('');
	$('#add-brand-HasPackaging').attr('checked', false);
	$('#add-brand-HasMaxSizePackaging').attr('checked', false);
	$('#add-brand-IsCustom').attr('checked', false);
	$('#add-brand-ENOnly').attr('checked', false);	
	$('#add-brand-BrandLabelStatus').html('');
}

function readyBrand(brandID, elemBrandLabel,elemBrandFPID, elemHasOwnBrandFPID,elemBrandLabelStatus,elemBrandDirectory){
    $('#' + elemBrandLabel + '').on('input',function() {		
		var brandLabel = $('#' + elemBrandLabel + '').val();
		brandLabel = brandLabel.toUpperCase();
		$('#' + elemBrandLabel + '').val(brandLabel);
		checkBrandLabel(brandID, elemBrandLabelStatus,elemBrandDirectory, brandLabel);
	});
    
    $('#' + elemHasOwnBrandFPID + '').click(function() {
        if($(this).is(":checked")) {
        	$('#' + elemBrandFPID + '').val('0');
        	$('#' + elemBrandFPID + '').prop('disabled', true);
        	
        } else {
        	$('#' + elemBrandFPID + '').prop('disabled', false);
        }
    });
}/*############################################################################*/

/*################################# ADD BRAND ################################*/
// add new brand to brands table
function addNewBrand(){
	var params = null;
	var result = validation("add-new-brand");
	if(result.status){
		params = result.values;
		$.post('brandServlet',
		{
			method : params.method,
			brandName : params.brandName,
			brandLabel : params.brandLabel,
			brandDirectory : params.brandDirectory,
			brandFPID : params.brandFPID,
			hasPackaging : params.hasPackaging,
			hasMaxSizePackaging : params.hasMaxSizePackaging,
			isCustom : params.isCustom,
			enOnly : params.enOnly			
		},
		function (response){
			if(response){
				alert("Done adding new brand.");	
				location.reload();
			}
			else {
				alert ("Adding brand  ERROR!");
			}
		});
		
	} else {
		alert(result.message);
	}
}
/*############################################################################*/

/*################################# UPDATE BRAND ################################*/
function updateBrandValidation(){
	var params = null;
	var result = validation("update-new-brand");
	var brandID = $('#update-brand-BrandID').val();
	if (result.status){
		params = result.values;
		updateBrandTable(brandID,params.method, params.brandName, params.brandLabel, params.brandDirectory, params.brandFPID, params.hasPackaging, params.hasMaxSizePackaging, params.isCustom, params.enOnly);
	} else {
		alert(result.message);
	}
}

function updateBrandTable(brandID, method, brandName, brandLabel, brandDirectory, brandFPID, hasPackaging, hasMaxSizePackaging, isCustom, enOnly){
	$.post('brandServlet',{
		method : method,
		brandID : brandID,
		brandName : brandName,
		brandLabel : brandLabel,
		brandDirectory : brandDirectory,
		brandFPID : brandFPID,
		hasPackaging : hasPackaging,
		hasMaxSizePackaging : hasMaxSizePackaging,
		isCustom : isCustom,
		enOnly : enOnly
	},
		function(response) {
     	if(response){
 			alert("Done updating " + brandName);
 			$('#update-brand-modal').modal('hide');
 		}
	});	
}
/*############################################################################*/

/*############################# BRAND VALIDATION #############################*/
function validation (eventID){
	var elem_brandName = null;
	var elem_brandLabel = null;
	var elem_brandLabelStatus = null;
	var elem_brandDirectory = null;
	var elem_hasOwnBrandFPID = null;
	var elem_brandFPID = null;
	var elem_hasPackaging = null;
	var elem_hasMaxSizePackaging = null;
	var elem_isCustom = null;
	var elem_enOnly = null;
	var elem_brandID = null
	var result;
	if (eventID == "add-new-brand"){
		elem_brandName = "add-brand-BrandName";
		elem_brandLabel = "add-brand-BrandLabel";
		elem_brandLabelStatus = "add-brand-BrandLabelStatus";
		elem_brandDirectory = "add-brand-BrandDirectory";
		elem_hasOwnBrandFPID = "add-brand-HasOwnBrandFPID";
		elem_brandFPID = "add-brand-BrandFPID";
		elem_hasPackaging = "add-brand-HasPackaging";
		elem_hasMaxSizePackaging = "add-brand-HasMaxSizePackaging";
		elem_isCustom = "add-brand-IsCustom";
		elem_enOnly = "add-brand-ENOnly";
	}
	else if (eventID == "update-new-brand"){
		elem_brandName = "update-brand-BrandName";
		elem_brandLabel = "update-brand-BrandLabel";
		elem_brandLabelStatus = "update-brand-BrandLabelStatus";
		elem_brandDirectory = "update-brand-BrandDirectory";
		elem_hasOwnBrandFPID = "update-brand-HasOwnBrandFPID";
		elem_brandFPID = "update-brand-BrandFPID";
		elem_hasPackaging = "update-brand-HasPackaging";
		elem_hasMaxSizePackaging = "update-brand-HasMaxSizePackaging";
		elem_isCustom = "update-brand-IsCustom";
		elem_enOnly = "update-brand-ENOnly";
	}
	var brandName = $('#' + elem_brandName + '').val();
	var brandLabel = $('#' + elem_brandLabel + '').val();
	var brandLabelStatus = $('#' + elem_brandLabelStatus + '').text();
	var brandDirectory = $('#' + elem_brandDirectory + '').val();
	var brandFPID = $('#' + elem_brandFPID + '').val();
	var hasOwnBrandFPID = 0;
	var hasPackaging = 0;
	var hasMaxSizePackaging = 0;
	var isCustom = 0;
	var enOnly = 0;
	
//CHECK BOX VALIDATION
	if ($('#' + elem_hasPackaging + '').is(":checked")){
		hasPackaging = 1;
	}
	if ($('#' + elem_hasMaxSizePackaging + '').is(":checked")){
		hasMaxSizePackaging = 1;
	}
	if ($('#' + elem_isCustom + '').is(":checked")){
		isCustom = 1;
	}
	if ($('#' + elem_enOnly + '').is(":checked")){
		enOnly = 1;
	}
	if ($('#' + elem_hasOwnBrandFPID + '').is(":checked")){
		hasOwnBrandFPID = "BrandID";
	} else {
		hasOwnBrandFPID = brandFPID;
	}
//end CHECK BOX VALIDATION
	
	if (brandName.length < 1){
		result = { status : false, message : 'Brand name section should not be empty.'};
		$('#' + elem_brandName + '').focus();
	}
	else if (brandLabel.length < 1){
		result = { status : false, message : 'Brand label section should not be empty.'};
		$('#' + elem_brandLabel + '').focus();
	}
	else if (brandLabelStatus.length != ""){
		result = { status : false, message : 'Please change brand label.'};
	}
	else if (brandDirectory.length < 1){
		result = { status : false, message : 'Brand directory section should not be empty.'};
		$('#' + elem_brandDirectory + '').focus();
	}
	else if (hasOwnBrandFPID == "0"){
		result = { status : false, message : 'Please select brand FPID.'};
		$('#' + elem_brandFPID + '').focus();
	}
	else{
		result = {
			status : true,
			values : {
				method : eventID,
				brandName : brandName,
				brandLabel : brandLabel,
				brandDirectory : brandDirectory,
				brandFPID : hasOwnBrandFPID,
				hasPackaging : hasPackaging,
				hasMaxSizePackaging : hasMaxSizePackaging,
				isCustom : isCustom,
				enOnly : enOnly
			}
		};
	}
	return result;
}/*############################################################################*/

/******************************** GET/POST ********************************/
//this function will check if brand label is existing to database.
function checkBrandLabel(brandID, elemBrandLabelStatus,elemBrandDirectory, brandLabel){
	var getdata = "check-brand-label";	
	$.get('brandServlet', 
	{
		brandLabel : brandLabel,
		method : getdata,
		brandID : brandID
	},	
		function(response) 
		{		
			if(response) {
				$('#'+ elemBrandLabelStatus +'').html("Brand label already exist.");
			}
			else {
				$('#'+ elemBrandLabelStatus +'').html("");
			}	
			$('#add-brand-BrandDirectory').val("templates_ebay/" + brandLabel.toLowerCase());

		});
}

function filterBrand(keyword, filter){
	var getdata = "filter-brand";	
	$('#brands-table tbody tr').remove();
	$.get('brandServlet', 
	{
		method : getdata,
		keyword : keyword,
		filter : filter
	},	
		function(response) 
		{
			$.each(response, function(index, value) 
			{			
				var hasPackaging = value.hasPackaging;
				var hasMaxSizePackaging = value.hasMaxSizePackaging;
				var isCustom = value.isCustom;
				var enOnly = value.enOnly;
				
				if (hasPackaging == "1") {
					hasPackaging = '<span style="color:green" class = "hasPackaging">✔</span>';
				} else {
					hasPackaging = '<span style="color:red" class = "hasPackaging">✖</span>';
				}
				if (hasMaxSizePackaging == "1") {
					hasMaxSizePackaging = '<span style="color:green" class = "hasMaxSizePackaging">✔</span>';
				} else {
					hasMaxSizePackaging = '<span style="color:red" class = "hasMaxSizePackaging">✖</span>';
				}
				if (isCustom == "1") {
					isCustom = '<span style="color:green" class = "isCustom">✔</span>';
				} else {
					isCustom = '<span style="color:red" class = "isCustom">✖</span>';
				}
				if (enOnly == "1") {
					enOnly = '<span style="color:green" class = "enOnly">✔</span>';
				} else {
					enOnly = '<span style="color:red" class = "enOnly">✖</span>';
				}
				
				$('#brands-table tbody').append(						
					'<tr data-id = '+value.brandID+'>'+
						'<td class="col-xs-1"><span class = "brandID">' + value.brandID + '</span></td>'+
						'<td class="col-xs-3" ><span class = "brandName">' + value.brandName + '</span></td>'+
						'<td class="col-xs-1" ><span class = "brandLabel">' + value.brandLabel + '</span></td>'+
						'<td class="col-xs-2" ><span class = "templateDirectory">' + value.templateDirectory + '</span></td>'+
						'<td class="col-xs-1" ><span class = "brandFPID">' + value.brandFPID + '</span></td>'+
						'<td class="col-xs-1" >' + hasPackaging + '</td>'+
						'<td class="col-xs-1" >' + hasMaxSizePackaging + '</td>'+
						'<td class="col-xs-1" >' + isCustom + '</td>'+
						'<td class="col-xs-1" >' + enOnly + '</td>'+
						'<td class="col-xs-1" ><div class="update-group" data-grp="'+value.brandID+'" data-toggle="modal" href="#update-brand-modal">'+
						'<button type="button" class = "edit-brand" id="'+ value.brandID +'">Edit</button></div</td>'+
					'</tr>');
			});
			$(".update-group").on("click", addEvent);
			var count = ($('#brands-table').children().children().length) - (1);
		    $('p').html("Total rows : " + count +"" );
		});	
}