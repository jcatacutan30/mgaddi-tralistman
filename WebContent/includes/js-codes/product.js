$(document).ready(function(){
	getBrandList(brand);
	getAllProducts();
	$('#btn-add-products').on('click',function() {											//DISPLAY MODAL	
		var colors = "add-cbo-color_id";
		getAllColors(colors);
		$('#add-product-modal').modal({show:true});			
	});
	
	$('#btn-product-save').on('click',function() {											//SAVE NEW PRODUCT TYPE
		addProduct();		
	});
		
	$('#add-txt-product_code').on('input',function() {										//CHECK IF PRODUCT CODE IS EXISTING TO DATABASE
		var product_code = document.getElementById("add-txt-product_code").value;
		product_code = product_code.toUpperCase();
		check_product_code(product_code);
		document.getElementById("add-txt-product_code").value = product_code;				
	});
	
});
function getProductList() 											/*THIS FUNCTION IS TO DISPLAY THE LIST OF BRANDS, USED FOR FILTERING*/
{
	var getdata = "Get Product type";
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
			
			$("#view-cboBrands").on("change", addEvent);
		});	
	
}
function productValidation(){
	var product_code = document.getElementById("add-txt-product_code").value;
	var product_description = document.getElementById("add-txt-product_description").value;
	var product_color_id = document.getElementById("add-cbo-color_id").value;
	var product_code_status = document.getElementById('add-chk-strawberry_image').innerHTML;
	if(product_code.length < 1)
	{
		window.alert("Product code section should not be empty.");
		document.getElementById("add-txt-product_code").focus();
		return false;
	}

	else if(product_description.length < 1)
		{
			window.alert("Product Description section should not be empty.");
			document.getElementById("add-txt-product_description").focus();
			return false;
		}
	
	else if(product_color_id == "0")
		{
			window.alert("Please select color ID.");
			document.getElementById("add-cbo-color_id").focus();
			return false;
		}
	else if(product_code_status != "")
	{
		window.alert("Please change product code.");
		document.getElementById("add-chk-strawberry_image").focus();
		return false;
	}
	else{
		return true;
	}
	
}
function addProduct(){
	var status = productValidation();
	console.log(status);
	var product_code = document.getElementById("add-txt-product_code").value;
	var product_description = document.getElementById("add-txt-product_description").value;
	var product_color_id = document.getElementById("add-cbo-color_id").value;
	var product_strawberry_image = 0;
	if ($('#add-chk-strawberry_image').is(":checked"))
	{
		product_strawberry_image = 1;
	}
	if(status){
		addProductTable(product_code,product_description,product_color_id,product_strawberry_image);
		
		
	}
}
function addProductTable(product_code,product_description,product_color_id,product_strawberry_image){
	var data = "Add Product";	
	$.post('productServlet',
	{
		method : data,
		product_code : product_code,
		product_description : product_description,
		product_color_id : product_color_id,
		product_strawberry_image : product_strawberry_image		
	},	
		function(response) 
		{	
			if(response){
				alert("Done adding new product type.");
				$('#add-product-modal').modal('hide');
			}
			else{
				alert("Error adding product type");
			}
			
		});
}
function check_product_code(product_code){
	var getdata = "Check Product Code";	
	$.get('productServlet', 
	{
		method : getdata,
		product_code : product_code
	},	
		function(response) 
		{		
		console.log(response);
			if(response){
				document.getElementById("status-product_code").innerHTML = " Product code already exist.";
			}
			else{				
			document.getElementById("status-product_code").innerHTML = "";
			}	
		});
	
}

function getAllProducts(){	
	//GET ALL PRODUCT TYPES
	var getdata = "Get All Products";	
	$.get('productServlet', 
	{
		method : getdata
	},	
		function(response) 
		{		
		$.each(response, function(index, value) 
				{
					console.log(value);
					var colorID = value.colorID;
					var colorCode = value.color_code;
					var colorName = value.color_description;
					var productID = value.productID;
					var productCode = value.product_code;
					var productColorID = value.product_colorId;
					var productName = value.product_description;
					var productLabel = productCode+'-'+colorCode;
					$("#view-product").append('<div class="col-md-3 theme-HeadCaseDesign">'+
													'<div class="row brand-information">'+
														'<div class="row" style="padding: 0px;margin: 0px;border-bottom: 2px solid #4183D7;">'+
															'<div class="col-md-4" style="margin-bottom: 2%;padding-top: 0px;">'+
																'<small> Color Code</small>'+
															 	'<h3 style="margin-top: 0;">'+ colorCode +'</h3>'+
															'</div>'+
															'<div class="col-md-8" style="text-align: right;margin-bottom: 2%;">'+
																'<small> Color Name</small>'+
																'<h3 style="margin-top: 0;">'+ colorName +'</h3>'+
															 '</div>'+
														'</div>'+
														'<div class="row" style="padding: 0px;margin: 0px;">'+
														'<div class="col-md-4" style="margin-bottom: 2%;padding-top: 0px;">'+
																'<small> Product Code</small>'+
																'<h3 style="margin-top: 0;">'+ productCode +'</h3>'+
															'</div>'+
															'<div class="col-md-8" style="text-align: right;margin-bottom: 2%;">'+
																'<small> Product Name</small>'+
																'<h5 style="margin-top: 0;">'+ productName +'</h5>'+
															 '</div>'+
														'</div>'+
													'</div>'+
													
													'<div class="row brand-header theme-HeadCaseDesign-header ">'+
												 		'<h1>'+ productLabel +'</h1>'+
												 		'<small>Brand Label</small>'+
											 		'</div>'+
											'</div>'
											
											);

				});
			
		});
	
}


function addEvent(e){
	var eventClass = e.currentTarget.className;
	if(e.delegateTarget.id == 'btn-product-save'){
		
	}
}

