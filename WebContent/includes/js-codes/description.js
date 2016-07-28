$(document).ready(function(){
	
//	$('#brand-down').click(function(){
//		if($(this).hasClass("fa-chevron-circle-down")){
//			$(this).removeClass("fa-chevron-circle-down");
//			$(this).addClass("fa-chevron-circle-up");
//			$("#container-brands").slideToggle( "fast" );
//			displayBrands();
//		}
//		else{
//			$(this).removeClass("fa-chevron-circle-up");
//			$(this).addClass("fa-chevron-circle-down");
//			$("#container-brands").slideToggle( "medium" );
//		}
//				
//	});
//	
//	$('#product-down').click(function(){
//		if($(this).hasClass("fa-chevron-circle-down")){
//			$(this).removeClass("fa-chevron-circle-down");
//			$(this).addClass("fa-chevron-circle-up");
//			$("#container-products").slideToggle( "fast" );
//			var brand = $('#hidden-brand').val();
//			
//			displayproductType(brand);
//			var product = $('#hidden-product').val();
//			
//			//displayDescription(brand,product,0);
//			
//		}
//		else{
//			$(this).removeClass("fa-chevron-circle-up");
//			$(this).addClass("fa-chevron-circle-down");
//			$("#container-products").slideToggle( "medium" );
//		}
//				
//	});
//	
//	$('#language-down').click(function(){
//		if($(this).hasClass("fa-chevron-circle-down")){
//			$(this).removeClass("fa-chevron-circle-down");
//			$(this).addClass("fa-chevron-circle-up");
//			$("#container-languages").slideToggle( "fast" );
//			var brand = $('#hidden-brand').val();
//			var product = $('#hidden-product').val();
//			
//			displayLanguages(brand,product);
//		}
//		else{
//			$(this).removeClass("fa-chevron-circle-up");
//			$(this).addClass("fa-chevron-circle-down");
//			$("#container-languages").slideToggle( "medium" );
//		}
//				
//	});
	
	 $('#icon-brands').click(function(){
	  		if($(this).hasClass("fa-chevron-circle-down")){
	  			$(this).removeClass("fa-chevron-circle-down");
	  			$(this).addClass("fa-chevron-circle-up");
	  			var clear_field = 'brands';
	  			clear(clear_field);
	  			$('#product-list').hide();
	  			$('#language-list').hide();
	  			$('#brand-list').show();
	  			$('#group-container').slideToggle('slow');
	  			displayBrands();
	  			
	  		}
	  		else{
	  			$(this).removeClass("fa-chevron-circle-up");
	  			$(this).addClass("fa-chevron-circle-down");
	  			$('#group-container').slideToggle('medium');
	  			
	  		}
	  		

	      });
	      
	      $('#icon-products').click(function(){

	    		  if($(this).hasClass("fa-chevron-circle-down")){
	  	  			$(this).removeClass("fa-chevron-circle-down");
	  	  			$(this).addClass("fa-chevron-circle-up");
	  	  			var clear_field = 'products';
	  	  			clear(clear_field);
	  	  			$('#product-list').hide();
	  	  			$('#language-list').hide();
	  	  			$('#brand-list').hide();
	  	  			$('#product-list').show();
	  	  			$('#group-container').slideToggle('medium');
	  	  			var brand = $('#hidden-brand').val();
	  	  			displayproductType(brand);
	  	  		  }
  	  			  else{
		  	  			$(this).removeClass("fa-chevron-circle-up");
		  	  			$(this).addClass("fa-chevron-circle-down");
		  	  			$('#group-container').slideToggle('medium');
  	  			  }
	    	  
	  		
	  		

	      });
	      
	      $('#icon-languages').click(function(){
	  		if($(this).hasClass("fa-chevron-circle-down")){
	  			$(this).removeClass("fa-chevron-circle-down");
	  			$(this).addClass("fa-chevron-circle-up");
	  			var clear_field = 'languages';
	  			clear(clear_field);
	  			$('#product-list').hide();
	  			$('#brand-list').hide();
	  			$('#language-list').show();
	  			$('#group-container').slideToggle('medium');
	  			var brand = $('#hidden-brand').val();
	  			var product = $('#hidden-product').val();
	  			displayLanguages(brand,product);
	  		}
	  		else{
	  			$(this).removeClass("fa-chevron-circle-up");
	  			$(this).addClass("fa-chevron-circle-down");
	  			$('#group-container').slideToggle('medium');
	  		}
	  		

	      });
	


});
function addEvent(e){
	var eventClass = e.currentTarget.className;

	if(eventClass == 'filter-brand-record'){
		var clear_field = "brands";
		clear(clear_field);
		var brands = e.currentTarget.textContent;
		var brand = e.currentTarget.id;console.log(brands);
		$("#txt-brands").val(brands);
		$("#brand-down").removeClass("fa-chevron-circle-up");
		$("#brand-down").addClass("fa-chevron-circle-down");
		$("#group-container").slideToggle( "medium" );
		$('#brand-list').hide();
		var res = brand.slice(5);
		$('#hidden-brand').val(res);
		$("#txt-product").prop('readonly',false);
		$("#txt-languages").prop('readonly',false);
	}
	
	if(eventClass == 'filter-product-record'){
		var clear_field = "products";
		clear(clear_field);
		var products = e.currentTarget.textContent;
		var product = e.currentTarget.id;
		$("#txt-products").val(products);
		$("#product-down").removeClass("fa-chevron-circle-up");
		$("#product-down").addClass("fa-chevron-circle-down");
		$('#group-container').slideToggle('medium');
		var res = product.slice(7);
		
		$('#hidden-product').val(res);
		$("#txt-languages").prop('readonly',false);
		var brand = $('#hidden-brand').val();
		
		displayDescription(brand,res,0);
	}
	
	if(eventClass == 'filter-language-record'){
		var clear_field = "languages";
		clear(clear_field);
		var languages = e.currentTarget.textContent;
		$("#txt-languages").val(languages);
		$("#language-down").removeClass("fa-chevron-circle-up");
		$("#language-down").addClass("fa-chevron-circle-down");
		$("#container-languages").slideToggle( "medium" );
		$('#group-container').slideToggle('medium');
		
		
	}
	if(eventClass == 'update-group'){
		
		description_upadate_modal(e);
	}
}

function description_upadate_modal(e){
	var groupID = e.currentTarget.dataset.grp;
	$("#groupID span").text(groupID);
    updDescription(groupID);
    
}

function updDescription(descriptionID)
{
var getdata = "Update Description";
    
    $.get('updateDescriptionServlet', 
    {
        
        data : getdata,
        descriptionID : descriptionID,

        
    },
    function(response) 
    {    
        $.each(response, function(index, value) 
        {
            console.log(index + " " + value);
            var body = ('    <label>Brands: </label> '
                    +'    <select name = "cboBrands"  id ="cboBrands" autofocus> '
                    +'        <option value="0">SELECT</option> '
                    +'    </select> '
                    +'    <br> '
                    +'    <br> '
                    +'    <label>Product Type: </label> '
                    +'    <select  name = "cboProductTypes" id="cboProductTypes" disabled> '
                    +'        <option value="0">SELECT</option> '
                    +'    </select> '
                    +'    <br> '
                    +'    <br> '
                    +'    <label>Language: </label> '
                    +'    <select name ="cboLanguages" id ="cboLanguages" disabled> '
                    +'        <option value="0">SELECT</option> '
                    +'    </select> ');
            $('#modal-body').append(body);
            
        });
        
    });
}

function clear(type){
	if(type=='brands'){
		
		document.getElementById("filter-product-list").innerHTML="";
		document.getElementById("filter-language-list").innerHTML="";
		document.getElementById("display-record").innerHTML="";
		document.getElementById("filter-brand-list").innerHTML="";
		$("#txt-products").val("");
		$("#txt-languages").val("");
		
	}
	
	if(type=='products'){
		
		document.getElementById("filter-language-list").innerHTML="";
		document.getElementById("display-record").innerHTML="";
		$("#txt-languages").val("");
	}
	if(type=='languages'){
		document.getElementById("display-record").innerHTML="";
		
	}
	
}
function displayBrands(){
	
	var getdata = "Brand";
	var brandID ="";
	$.get('updateDescriptionServlet', 
	{
		data : getdata				
	},
	function(response) 
	{	
		$.each(response, function(index, value) 
		{
			$('#filter-brand-list').append('<li class="filter-brand-record" id="brand'+index+'"><i class="fa fa-angle-double-right" aria-hidden="true"></i>    '+value+'</li>');		
		});
		 $("#filter-brand-list li").on("click", addEvent);
		
	});
	 
}
function displayproductType(brand){
	var getdata = "Product type";
	$.get('updateDescriptionServlet', 
	{
		data : getdata,
		brandID : brand
	},
	function(response) 
	{	
		$.each(response, function(index, value) 
	    {
			$('#filter-product-list').append('<li id="product'+index+'"class="filter-product-record">'+value+'</li>');
	    });
	
		$("#filter-product-list li").on("click", addEvent);
					
	});

	 
}
function displayLanguages(brand,product){
	
	var getdata = "Language";
	$.get('updateDescriptionServlet', 
	{
		data : getdata,
		brandID : brand,
		productType: product
	},
	function(response) 
	{	
		$.each(response, function(index, value) 
		{
			
			$('#filter-language-list').append('<li id="language'+index+'"class="filter-language-record">'+value+'</li>');
		});
		$("#filter-language-list li").on("click", addEvent);
				
	});

}
function displayDescription(brand, product, language){
	var getdata = "Get All";
	
	$.get('updateDescriptionServlet', 
	{
		
		data : getdata,
		brandID : brand,
		productType: product,
		languageID : language
		
	},
	function(response) 
	{	
		$.each(response, function(index, value) 
		{
			
			var producttype_Code = "H"+value.ProductCode;
			if(producttype_Code == "HHCCR") producttype_Code= "HC";
			var description_content = value.Description;
			var feat = value.Features;
			var supplied = value.Supplied;
			var brand = value.BrandLabel;
			if((brand == '') || (brand == ' '))
				brand = 'HCD';
			
			var language = value.Language;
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
			description_content = description_content.replace("%0d%0a", "");
			description_content = description_content.replace("</p>%0d%0a<p>", "</p><p>");
			description_content = description_content.replace("</p>%0d%0a<p>", "</p><p>");
			description_content = description_content.replace("</p>%0d%0a<p>", "</p><p>");
			description_content = description_content.replace("</p>%0d%0a", "</p><p>");
			description_content = description_content.replace("</p>%0d%0a%0d%0a<p>", "</p><p>");
			description_content = description_content.replace("</p>%0d%0a%0d%0a<p>", "</p><p>");
			$('#display-record').append('<div class="row description-ID">'+
											'<div id="'+value.DescriptionID+'" class="description-container">'+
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
															'<h3>'+value.Subtitle+'</h3>'+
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
																	value.Supplied+
																'</div>'+
															'</div>'+
															'<div class="row description-save-update-group">'+
																'<div class="col-lg-9 col-md-8 save-group">'+
																	'<h5>Save:</h5>'+
																	value.Save+
																'</div>'+
																'<div class="col-lg-3">'+
																	'<div class="update-group" data-grp="'+value.DescriptionID+'" data-toggle="modal" href="#myModal">'+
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

















