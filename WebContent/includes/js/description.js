$(document).ready(function(){
	
	$('#brand-down').click(function(){
		if($(this).hasClass("fa-chevron-circle-down")){
			$(this).removeClass("fa-chevron-circle-down");
			$(this).addClass("fa-chevron-circle-up");
			$("#container-brands").slideToggle( "fast" );
			displayBrands();
		}
		else{
			$(this).removeClass("fa-chevron-circle-up");
			$(this).addClass("fa-chevron-circle-down");
			$("#container-brands").slideToggle( "medium" );
		}
				
	});
	
	$('#product-down').click(function(){
		if($(this).hasClass("fa-chevron-circle-down")){
			$(this).removeClass("fa-chevron-circle-down");
			$(this).addClass("fa-chevron-circle-up");
			$("#container-products").slideToggle( "fast" );
			var brand = $('#hidden-brand').val();
			
			displayproductType(brand);
			var product = $('#hidden-product').val();
			
			//displayDescription(brand,product,0);
			
		}
		else{
			$(this).removeClass("fa-chevron-circle-up");
			$(this).addClass("fa-chevron-circle-down");
			$("#container-products").slideToggle( "medium" );
		}
				
	});
	
	$('#language-down').click(function(){
		if($(this).hasClass("fa-chevron-circle-down")){
			$(this).removeClass("fa-chevron-circle-down");
			$(this).addClass("fa-chevron-circle-up");
			$("#container-languages").slideToggle( "fast" );
			var brand = $('#hidden-brand').val();
			var product = $('#hidden-product').val();
			
			displayLanguages(brand,product);
		}
		else{
			$(this).removeClass("fa-chevron-circle-up");
			$(this).addClass("fa-chevron-circle-down");
			$("#container-languages").slideToggle( "medium" );
		}
				
	});
	
	$("#clau").click(function(){
		$("#update-description").dialog({
			modal: true
			
		});
		console.log("test");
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
	if(eventClass == 'description-edit'){
		console.log(e);
	}
}
function clear(type){
	if(type=='brands'){
		document.getElementById("filter-brand-list").innerHTML="";
		document.getElementById("filter-product-list").innerHTML="";
		document.getElementById("filter-language-list").innerHTML="";
		document.getElementById("display-record").innerHTML="";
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
			$('#display-record').append('<div class="col-lg-4 col-md-4 col-sm-3 col-xs-3">'+
											'<div id="desciption-id'+value.DescriptionID+'" class="description-container">'+
												'<div class="panel panel-primary">'+
													' <div class="panel-heading">'+
														'<div class="description-product">'+
															'<span class="product-type-label">'+producttype_Code+'</span>'+
														'</div>'+
														'<div class="description-brands">'+
															'<span class="brands-label">'+value.BrandLabel+'</span>'+
														'</div>'+
														'<div class="description-languages">'+
															'<span class="language-label">'+value.Language+'</span>'+
														'</div>'+
														'<div class="description-edit" id="desID'+value.DescriptionID+'">'+
															'<button type="button" class="btn-edit">'+
															'<label class="description-id" >'+ +'</label>'+
															'<span>Update Description</span>'+
														'</div>'+
													'</div>'+
													'<div class="panel-content">'+
														'<div class="display-subtitle">'+
															'<span class="">'+value.Subtitle+'</span>'+
														'</div>'+
														'<div class="description-content">'+
															description_content+
														'</div>'+
														'<div class="description-features">'+
															'<ul><li>'+feat+'</li></ul>'+
														'</div>'+
														'<div class="description-supplied">'+
															value.Supplied+
														'</div>'+
														'<div class="description-save">'+
															value.Save+
														'</div>'+
													'</div>'+
												'</div>'+
											'</div>'+
										'</div>'
//											'<div class="descripiton-info">'+
//												
//												'<div class="description-brands-language">'+
//													
//												'</div>'+
//												
//												'<div class="description-edit" id="desID'+value.DescriptionID+'">'+
//													'<button type="button" class="btn-edit">'+
//													'<label class="description-id" >'+ +'</label>'+
//													'<span>Update Description</span>'+
//												'</div>'+
//											'</div>'+
//											
//										//'</div>'+
//										'<div class="descripiton-details">'+
//											'<div class="description-content">'+
//												description_content+
//											'</div>'+
//											'<div class="description-other">'+
//												'<div class="description-features">'+
//													'<ul><li>'+feat+'</li></ul>'+
//												'</div>'+
//												'<div class="description-supplied">'+
//													value.Supplied+
//												'</div>'+
//												'<div class="description-save">'+
//													value.Save+
//												'</div>'+
//												
//											'</div>'+
//										'</div>'+
//										'</div'
										);
//			var tr = "<tr>";
//			var td1 = "<td>" + value.DescriptionID + "</td>";
//			var td2 = "<td>" + value.BrandLabel + "</td>";
//			var td3 = "<td>" + value.ProductCode + "</td>";
//			var td4 = "<td>" + value.Language + "</td>";
//			var td5 = "<td>" + value.Description + "</td></tr>";
//			 $("#tbl-description").append(tr+td1+td2+td3+td4+td5); 
			
		});
		$(".description-edit").on("click", addEvent);
	});
}

















