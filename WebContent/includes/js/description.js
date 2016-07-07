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
	
			

});
function addEvent(e){
	var eventClass = e.currentTarget.className;
	
	if(eventClass == 'filter-brand-record'){
		var clear_field = "brands";
		clear(clear_field);
		var brands = e.currentTarget.textContent;
		var brand = e.currentTarget.id;
		$("#txt-brands").val(brands);
		$("#brand-down").removeClass("fa-chevron-circle-up");
		$("#brand-down").addClass("fa-chevron-circle-down");
		$("#container-brands").slideToggle( "medium" );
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
		$("#container-products").slideToggle( "medium" );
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
		
		
	}
}
function clear(type){
	if(type=='brands'){
		document.getElementById("filter-brand-list").innerHTML="";
		document.getElementById("filter-product-list").innerHTML="";
		document.getElementById("filter-language-list").innerHTML="";
		$("#txt-products").val("");
		$("#txt-languages").val("");
		
	}
	
	if(type=='products'){
		
		document.getElementById("filter-language-list").innerHTML="";
		$("#txt-languages").val("");
	}
	if(type=='languages'){
		
		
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
			$('#filter-brand-list').append('<li class="filter-brand-record" id="brand'+index+'">'+value+'</li>');		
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
			console.log(index);
			var tr = "<tr>";
			var td1 = "<td>" + value.DescriptionID + "</td>";
			var td2 = "<td>" + value.BrandLabel + "</td>";
			var td3 = "<td>" + value.ProductCode + "</td>";
			var td4 = "<td>" + value.Language + "</td>";
			var td5 = "<td>" + value.Description + "</td></tr>";
			 $("#tbl-description").append(tr+td1+td2+td3+td4+td5); 
			
		});
	});
}

















