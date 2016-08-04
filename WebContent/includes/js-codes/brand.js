/**
 * 
 */
function getAllBrands(){
	var getdata = "Get All";
	$.get('viewBrandServlet',
		{
			data : getdata
		},
		function(response) 
		{	
			$.each(response, function(index, value){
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
				console.log('this is '+theme);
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
									 				'<div class="col-md-6">'+
									 					'<small> Package Status   </small>'+
									 					maxPackageStatus +
									 				'</div>'+
									 				'<div class="col-md-6">'+
								 					'<small> Package Maximum   </small>'+
								 					 maxPackageStatus +
								 				'</div>'+
											 	'</div>'+
											 '</div>'
											);
			});
		}
	);
}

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
		
		
		console.log('#######');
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