$(document).ready(function() {
	$('#main-page-header').html('BRAND TITLES PAGE');
	$('#view-brandTitles-add-modal').on('click',addEvent);
	$("#add-brandTitles-BrandName").on("input", addEvent);
	$('#add-new-brandTitles').on("click", addEvent);
	var params = {'add-brandTitles-BrandID': 'get-all-brands'};
	getAllData(params);
	filterBrandTitles(" ", "0");																				//LOAD BRANDS TO TABLE


});

function addEvent(e) {
	var eventClass = e.currentTarget.className;
	var eventId = e.delegateTarget.id;

	if (eventId == 'view-brandTitles-add-modal') {
		displayAddBrandTitlesModal();	
	} else if (eventId == 'add-brandTitles-BrandName') {
		changeBrandname();
	} else if (eventId == 'add-new-brandTitles') {
			console.log($('#myFile').val());
		}
}


/*#################### DISPLAY BRAND MODAL : ADD || UPDATE ###################*/
function displayAddBrandTitlesModal() {
	clearAddBrandTitleModal();

	 $('#add-brandTitles-modal').modal({
	    	show: true
	 });	
	 readTemplate("0");	 
	 $('#brandTitles-add-table td').each(function ()
			 {
			     var $cell = $(this);
			     console.log($cell);
			 });
}

function clearAddBrandTitleModal(){
	$('#add-brandTitles-BrandID').val('');
	$('#add-brandTitles-BrandName').val('');
}

function changeBrandname() {
	var brandname = $('#add-brandTitles-BrandName').val();
	brandname = brandname.toUpperCase();
	$('#add-brandTitles-BrandName').val(brandname)
	if (brandname == ""){
		readTemplate("0");
	} else {
		readTemplate(brandname);
	}	
}
/*############################################################################*/



/******************************** GET/POST ********************************/

function readTemplate(val){
	$("#brandTitles-add-table").find("tr:not(:first)").remove();
	var getData = "read-brandTitles";
	$.get('brandTitleServlet',
	{
		method: getData
	},
		function(response) {
		$.each(response, function(index, value) 
		{	
			var language = value.languageID;
			var brandTitle = value.brandTitle;
			if(val != "0"){
				brandTitle = brandTitle.replace("[BRANDNAME]",val);
			}
			$('#brandTitles-add-table tbody').append(						
				'<tr>'+
					'<td class="col-xs-1" ><span id="language" >'+language+'</span></td>'+
					'<td class="col-xs-3" ><span id="brandTitle">'+brandTitle+'</span></td>'+
				'</tr>');
			});
	});
}

function filterBrandTitles(keyword,filter){
	var getdata = "filter-brandTitles";	
	$('#brandTitles-table tbody tr').remove();
	$.get('brandTitleServlet', 
	{
		method : getdata,
		keyword : keyword,
		filter : filter
	},	
		function(response) 
		{
			$.each(response, function(index, value) 
			{		
				$('#brandTitles-table').append(						
					'<tr data-id = '+value.brandID+'>'+
						'<td class="col-xs-1" ><span class = "brandID">' + value.brandTitleID + '</span></td>'+
						'<td class="col-xs-1" ><span class = "brandLabel">' + value.brandLabel + '</span></td>'+
						'<td class="col-xs-3" ><span class = "templateDirectory">' + value.brandName + '</span></td>'+
						'<td class="col-xs-1" ><span class = "brandFPID">' + value.language + '</span></td>'+
						'<td class="col-xs-4" ><span class = "brandFPID">' + value.brandTitle + '</span></td>'+
						'<td class="col-xs-1" ><div class="update-group" data-grp="'+value.brandTitleID+'" data-toggle="modal" href="#update-brandTitles-modal">'+
						'<button type="button" class = "edit-brand" id="'+ value.brandTitleID +'">Edit</button></div</td>'+
					'</tr>');
			});
			$(".update-group").on("click", addEvent);
			var count = ($('#brandTitles-table').children().children().length) - (1);
		    $('p').html("Total rows : " + count +"" );
		});	
	
}