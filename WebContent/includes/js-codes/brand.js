/**
 * 
 */
$(document).ready(function(){
	getAllBrands(0);
	
	$("#btn-add-brand").on("click", addEvent);
	$("#btn-update-description").on("click", addEvent);

	
	
	document.getElementById("add-txt-brand_directory").value = "templates_ebay/";
	$('#add-txt-brand_label').on('input',function() {		
		var brand_label = document.getElementById("add-txt-brand_label").value;
		brand_label = brand_label.toUpperCase();
		checkBrandLabel(brand_label);
		document.getElementById("add-txt-brand_label").value = brand_label;				
	});
	
});
function getAllBrands(id){
	var getdata = "Get All";
	$.get('brandServlet',
		{
			data : getdata,
			brandID : id
		},
		function(response) 
		{	
			$.each(response, function(index, value){
				var brandID = value.Brand_id;
				var BrandFPID = null;
				var brandLabel = value.Brand_Label;
				var brandName = value.Brand_name;
				var templateURL = value.Template_directory;
				var packageStatus = value.Brand_packaging;
				var maxPackage = value.Brand_max_packaging;
				var packStatus = "Off";
				var maxPackageStatus = "Off";
				if(packageStatus == 0)
					packStatus = '<i class="fa fa-toggle-off fa-3 brand-package-status" ></i>';
				else if(packageStatus == 1)
					packStatus = '<i class="fa fa-toggle-on fa-3 brand-package-status" ></i>';
				
				if(maxPackage == 0)
					maxPackageStatus = '<i class="fa fa-toggle-off fa-3 brand-package-status"></i>';
				else if(maxPackage == 1)
					maxPackageStatus = '<i class="fa fa-toggle-on fa-3 brand-package-status"></i>';
				
				
				var theme = styleType(brandLabel);
				
				$("#view-brand").append('<div class="col-md-3 '+theme+'">'+
											 '<div class="col-md-12 brand-header '+theme+'-header ">'+
											 		'<h1>'+ brandLabel +'</h1>'+
											 		'<small>Brand Label</small>'+
											 '</div>'+
											 '<div class="col-md-12 brand-body">'+
											 	'<small> Brand Name</small>'+
											 	'<h3>'+ brandName +'</h3>'+
											 '</div>'+
											 '<div class="row brand-information">'+
										 		'<div class="col-md-12 brand-feat">'+
										 			'<small> Feature Photo </small>'+
										 			'<h5>'+ brandName +'</h5>'+
										 		'</div>'+
										 		'<div class="col-md-12 brand-template">'+
									 				'<small> Template URL </small>'+
									 				'<a href="#"><h4>'+ templateURL +'</h4></a>'+
								 				'</div>'+
								 				'<div class="col-md-6 brand-package">'+
								 					'<small> Package Status   </small>'+
								 					maxPackageStatus +
								 				'</div>'+
								 				'<div class="col-md-6 brand-package">'+
							 						'<small> Package Maximum   </small>'+
							 						maxPackageStatus +
							 					 '</div>'+
							 					'<div class="col-md-12 update">'+
							 						'<button type="button" class="update-brand" id="'+brandID+'">UPDATE</button>'+
							 						
							 					'</div>'+
										 	'</div>'+
										 '</div>'
									);
			
				$(".update-brand").on("click", addEvent);
				
			});
			
			
		}
	);
}

/*function displayBrands(id){
	console.log(id);
	var value = getAllBrands(id);
	console.log(value);

		
}*/

function styleType(brandLabel){
	
	var selected_theme = 'theme-HeadCaseDesign';
	var themes = ['soldier','sports','arts'];
	
	for(i = 0; i < themes.length;i++){
		var theme = themes[i];
		
		if(theme == 'soldier')
			list =  ['SBS'];
		
		else if(theme == 'sports')
			list =  ['LFC','NUFC'];
		
		
		var result = search_array(brandLabel, list);
		if(result == 'soldier'){
			selected_theme = 'theme-'+result;
			return selected_theme;
		}	
		else if(result == 'sports'){
			selected_theme = 'theme-'+result;
			return selected_theme;
		}

	}
	
	

	
	return selected_theme;
	
}

function search_array(stringToSearch, listOfString) {
	var type = "";
	
    for(var i in listOfString) {

        if(type == stringToSearch){
        	
        	
        	return type;
        }
        
      
        
        
    }
    return type;
}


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
	$.get('brandServlet', 
	{
		brandLabel : label,
		data : getdata
	},	
		function(response) 
		{		
			if(response)
				{
					document.getElementById("status-brand_label").innerHTML = " Brand label already exist.";
					document.getElementById("add-txt-brand_directory").value = "templates_ebay/" + label.toLowerCase();
				}
			else
				{
				
					document.getElementById("status-brand_label").innerHTML = "";
					document.getElementById("add-txt-brand_directory").value = "templates_ebay/" + label.toLowerCase();
				}	
		});
}

function BrandValidation()
{
	var brand_name = document.getElementById("add-txt-brand_name").value;
	var brand_label = document.getElementById("add-txt-brand_label").value;
	var brand_directory = document.getElementById("add-txt-brand_directory").value;
	var brand_FPID = document.getElementById("add-txt-brand_FPID").value;
	var brand_label_status = document.getElementById('status-brand_label').innerHTML;
	if(brand_name.length < 1)
		{
			window.alert("Brand name section should not be empty.");
			document.getElementById("add-txt-brand_name").focus();
			return false;
		}
	
	else if(brand_label.length < 1)
		{
			window.alert("Brand label section should not be empty.");
			document.getElementById("add-txt-brand_label").focus();
			return false;
		}
	
	else if((brand_directory.length < 1) ||(brand_directory == "templates_ebay/"))
		{
			window.alert("Brand directory section should not be empty.");
			document.getElementById("add-txt-brand_directory").focus();
			return false;
		}
	
	else if(brand_FPID.length < 1)
		{
			window.alert("Brand FPID section should not be empty.");
			document.getElementById("add-txt-brand_FPID").focus();
			return false;
		}
	
	else if (brand_label_status != "")
		{
			window.alert("Please change brand label.");
			document.getElementById("add-txt-brand_label").select();
			return false;		
		}
	else
		{
			return true;
		}
}


function getBrandID()
{
	var getdata = "Get BrandID";	
	$.get('brandServlet', 
	{
		data : getdata
	},	
		function(response) 
		{		
		
			if(response)
				{
					document.getElementById("add-txt-brand_FPID").value = response;
				}
			else
				{
				document.getElementById("add-txt-brand_FPID").value = "";
				}	
		});
}
function addBrandValidation(){
	var brand_name = document.getElementById("add-txt-brand_name").value;
	var brand_label = document.getElementById("add-txt-brand_label").value;
	var brand_directory = document.getElementById("add-txt-brand_directory").value;
	var brand_FPID = document.getElementById("add-txt-brand_FPID").value;
	var brand_packaging = 0;
	var brand_max_packaging = 0;
		if ($('#add-cbo-packaging').is(":checked"))
		{
			brand_packaging = 1;
		}
		else
		if ($('#add-cbo-max_packaging').is(":checked"))
		{
			brand_max_packaging = 1;
		}
		
	
	var status = BrandValidation();
	if(status){
		addBrandTable(brand_name,brand_label,brand_directory,brand_FPID,brand_packaging,brand_max_packaging);
		
	}
	
}
function addBrandTable(brand_name,brand_label,brand_directory,brand_FPID,brand_packaging,brand_max_packaging){
	var data = "Add Brand";
	$.post('brandServlet',
			{
				method : data,
				brand_name : brand_name,
				brand_label : brand_label,
				brand_directory : brand_directory,
				brand_FPID : brand_FPID,
				brand_packaging : brand_packaging,
				brand_max_packaging : brand_max_packaging				
			},	
				function(response) 
				{	
					console.log("If descriptio added" + response);
					if(response){
						alert("OMG! may error :(!");
					}
					else{
					
					alert("Done adding new brand!");
					$('#add-brand-modal').modal('hide');
					
					}
				
				
			});
}


function displayBrandInfo(brandID){
	clear("update-brand-modal");
	
}
function addEvent(e){
	var eventClass = e.currentTarget.className;
	
	if(eventClass == 'btn-add-brand'){	
		getBrandID();
		$('#add-brand-modal').modal({show:true})
	}
	
	else if(eventClass == 'update-brand'){
		$('#update-brand-modal').modal();
		var brandID = e.currentTarget.id
		displayBrandInfo(brandID);
		addBrandValidation();
	}
}