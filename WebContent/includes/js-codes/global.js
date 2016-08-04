



function getBrands(id)
{
	console.log(id);

	var getdata = "Get Brands";
	$.get('descriptionServlet', 
	{
		method : getdata				
	},
		function(response) 
		{		

			var cboBrands = $("#"+id+"");
			cboBrands.find('option').remove();
			var select = document.getElementById(''+id+'');
			select.options[select.options.length] = new Option('SELECT', '0');
			$.each(response, function(index, value) 
			{
				$('<option>').val(index).text(value).appendTo(cboBrands);
			});
			
		});		
}

function getProductType(id)
{
	var getdata = "Get Product type";
	$.get('descriptionServlet', 
	{
		method : getdata				
	},
		function(response) 
		{	
			var productType =  $("#"+id+"");
			productType.find('option').remove();
			var select = document.getElementById(''+id+'');
			select.options[select.options.length] = new Option('SELECT', '0');
			$.each(response, function(index, value) 
			{
				$('<option>').val(index).text(value).appendTo(productType);
			});
		});	
}

function getLanguage(id)
{
	var getdata = "Get Language";
	$.get('descriptionServlet', 
	{
		method : getdata				
	},
		function(response) 
		{	
			var language =  $("#"+id+"");
			language.find('option').remove();
			var select = document.getElementById(''+id+'');
			select.options[select.options.length] = new Option('SELECT', '0');
			$.each(response, function(index, value) 
			{
				$('<option>').val(index).text(value).appendTo(language);
			});
	
		});	
}

//Get Brands from description_template table
function getBrandsDescriptionView()
{
	var getdata = "View Brands";
	$.get('descriptionServlet', 
	{
		method : getdata				
	},
		function(response){		
			var cboBrands = $("#view-cboBrands");
			$.each(response, function(index, value) 
			{
				$('<option class="brand-list">').val(index).text(value).appendTo(cboBrands);
			});	
			$(".brand-list").on("click", addEvent);
			
		});		
}

//Get Product types from description_template table
function getProductTypesDescriptionView(brandID){
	var getdata = "View Product type";
	$.get('descriptionServlet', 
	{
		method : getdata,
		brandID : brandID
	},
		function(response){	
			var product_type = $("#view-cboProductTypes");
			product_type.find('option').remove();
			var select = document.getElementById('view-cboProductTypes');
			select.options[select.options.length] = new Option('Product Type', '0');
				$.each(response, function(index, value){
					$('<option>').val(index).text(value).appendTo(product_type);
				});								
		});
}

function getLanguageDescriptionView(brandID,productID){
	var getdata = "View Language";
	$.get('descriptionServlet', 
	{
		method : getdata,
		brandID : brandID,
		productID : productID
	},
		function(response){
			var language = $("#view-cboLanguages");
			language.find('option').remove();
			var select = document.getElementById('view-cboLanguages');
			select.options[select.options.length] = new Option('Language', '0');
				$.each(response, function(index, value) 
				{
					$('<option>').val(index).text(value).appendTo(language);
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
	
	else if(type=='products'){
		
		document.getElementById("filter-language-list").innerHTML="";
		document.getElementById("display-record").innerHTML="";
		$("#txt-languages").val("");
	}
	else if(type=='languages'){
		document.getElementById("display-record").innerHTML="";
		
	}
	else if(type == 'brand-view'){
		document.getElementById("view-brand").innerHTML="";
	}
	else if("filter-brand-page"){
		console.log("in");
		document.getElementById("view-brand").innerHTML="";
	}
	
	else if(type == 'update-brand-modal'){
		$("#update-txt-brand_name").val("");
		$("#update-txt-brand_label").val("");
		$("#update-txt-brand_directory").val("");
		$("#update-txt-brand_FPID").val("");
		$("#update-cbo-packaging").val("");
		$("#update-cbo-max_packaging").val("");
	}
	
}


function getAllColors(id){
	var getdata = "Get All Colors";	
	$.get('productServlet', 
	{
		method : getdata
	},	
		function(response) 
		{
			var colors = $("#"+id+"");
			colors.find('option').remove();
			var select = document.getElementById(''+id+'');
			select.options[select.options.length] = new Option('SELECT', '0');
			$.each(response, function(index, value) 
			{
				$('<option>').val(index).text(value).appendTo(colors);
			});	
		
		});
	
}
