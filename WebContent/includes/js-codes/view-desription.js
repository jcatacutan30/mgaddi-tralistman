/**
 * 
 */

$(document).ready(function() {	
	getBrand();
//populate brands
	
//	var getdata = "Brand";
//	$.get('updateDescriptionServlet', 
//			{
//				data : getdata				
//			},
//			function(response) 
//			{	
//				var products = $("#cboBrands");
//				$.each(response, function(index, value) 
//				{
//
//					$('#brand-ul').append('<li id="brand'+index+'"class="brand-item">'+value+'</li>');
//					//$('<div>').val(index).text(value).appendTo(products);
//				
//				});
//				$('#brand-ul li').on("click",addEvent);
//	
//			});

	
	//populate Product types based on selected brand
//	$('#cboBrands').change(function(event) 
//			{		
//				var brand = document.getElementById("cboBrands").value;
//				if(brand == "0")
//					{			
//						clearDesccriptionData();
//						var lang = $("#cboProductTypes");
//						lang.find('option').remove();		
//						var select = document.getElementById('cboProductTypes');
//						select.options[select.options.length] = new Option('SELECT', '0');	
//						document.getElementById("cboProductTypes").disabled = true;	
//						clearLanguage();
//					}
//				else
//					{
//						clearDesccriptionData();	
//						clearLanguage();
//						document.getElementById("cboProductTypes").disabled = false;	
//							var getdata = "Product type";
//							$.get('updateDescriptionServlet', 
//							{
//								data : getdata,
//								brandID : brand
//							},
//							function(response) 
//							{	
//								var products = $("#cboProductTypes");
//								products.find('option').remove();
//								var select = document.getElementById('cboProductTypes');
//								select.options[select.options.length] = new Option('SELECT', '0');
//								$.each(response, function(index, value) 
//								{
//									$('<option>').val(index).text(value).appendTo(products);
//								});
//					
//								
//							});
//					}
//			
//			});
//	
//populate Product types based on selected product type

	$('#cboProductTypes').change(function(event) 
		{		
			var prodType = document.getElementById("cboProductTypes").value;
			if(prodType == "0")
				{
				clearDesccriptionData();
				clearLanguage();
				}
			else
				{
				clearDesccriptionData();
					var brand = document.getElementById("cboBrands").value; 
					var getdata = "Language";
					document.getElementById("cboLanguages").disabled = false;
					$.get('updateDescriptionServlet', 
					{
						data : getdata,
						brandID : brand,
						productType : prodType
						
					},
					function(response) 
					{
						var products = $("#cboLanguages");
						products.find('option').remove();
						var select = document.getElementById('cboLanguages');
						select.options[select.options.length] = new Option('SELECT', '0');
						$.each(response, function(index, value) 
						{
							$('<option>').val(index).text(value).appendTo(products);
						});	
					});
				}
			

		});
	
	
	//get all data
	$('#cboLanguages').change(function(event) 
		{		
		var language = document.getElementById("cboLanguages").value; 
		if(language == "0")
			{
			clearDesccriptionData();			
			}
		else
			{
			var prodType = document.getElementById("cboProductTypes").value;
			var brand = document.getElementById("cboBrands").value; 
			var getdata = "Get All";
			$.get('updateDescriptionServlet', 
					{
						data : getdata,
						brandID : brand,
						productType : prodType,
						languageID : language					
					},
					function(response) 
					{	
						var subtitle = document.getElementById("txtSubtitle");
						var description = CKEDITOR.instances.txtDescription;
						var features = document.getElementById("txtFeatures");
						var supplied = CKEDITOR.instances.txtSupplied;
						var save = document.getElementById("txtSave");
	
						$.each(response, function(index, value) 
						{					
							if(index == 1)
							{
								description.setData(value);
							}
							else if(index == 2)
							{
								features.value = value;
							}
							else if(index == 3)
							{
								value = value.replace('</p>%0d%0a%0d%0a<p class="note">','</p><p><em>');
								value = value.replace('</p>%0d%0a<p>','<br />');
								value = value.replace('</em></p>','</p>');
								supplied.setData(value);
							}
							else if(index == 4)
							{
								save.value = value;
							}
							else if(index == 5)
							{
								subtitle.value = value;
							}									
							
						});
					});	
			}
				
		});
	
});
function addEvent(e){
	
	var eventClass = e.currentTarget.className;
	if(eventClass == 'brand-item'){
		var brand = e.currentTarget.id;
		var res = brand.slice(5);//console.log(res);
		$('#hidden-brand').val(res);
		$('#txt-brand').val(e.currentTarget.innerText);
		getproduct(res);
	}
	
	if(eventClass == 'product-item'){
		var product = e.currentTarget.id;
		var res = product.slice(7);
		var brand_id = $('#hidden-brand').val();
		$('#hidden-product').val(res);
		$('#txt-product').val(e.currentTarget.innerText);
		
		getLanguage(brand_id , res);
	}
	
	if(eventClass == 'language-item'){
		var language = e.currentTarget.id;
		var res = language.slice(8);
		var brand_id = $('#hidden-brand').val();
		var product_id_id = $('#hidden-product').val();
		$('#hidden-language').val(res);
		$('#txt-language').val(e.currentTarget.innerText);
		alert(product_id_id);
		
		displayDescription(brand_id,product_id_id,res);
	}
	//return res;

}

function getBrand(){
	var getdata = "Brand";
	var brandID ="";
	$.get('updateDescriptionServlet', 
			{
				data : getdata				
			},
			function(response) 
			{	
				var products = $("#cboBrands");
				$.each(response, function(index, value) 
				{

					$('#brand-ul').append('<li id="brand'+index+'"class="brand-item">'+value+'</li>');
					//$('<div>').val(index).text(value).appendTo(products);
				
				});
				$('#brand-ul li').on("click",addEvent);
				var brandID = $('#hidden-brand').val();
		});

}	

function getproduct(brandID){
	var brand = brandID ;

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
						
						$('#product-ul').append('<li id="product'+index+'"class="product-item">'+value+'</li>');
						//$('<option>').val(index).text(value).appendTo(products);
					});
					$('#product-ul li').on("click",addEvent);
					
				});
		
}

function getLanguage(brand,product){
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
			
			$('#language-ul').append('<li id="language'+index+'"class="language-item">'+value+'</li>');
			//$('<option>').val(index).text(value).appendTo(products);
		});
		$('#language-ul li').on("click",addEvent);
				
			});
}

function displayDescription(brand, product,language){
	var getdata = "Get All";
	//console.log("brnad = "+brand+" Product Type = "+"Language = "+language);
	$.get('updateDescriptionServlet', 
	{
		data : getdata,
		brandID : brand,
		productType: product,
		languageID : language
		
	},
	function(response) 
	{	
		alert(response);
		//console.log(response[1]);
		$("#subtitle").append(response[5]);
		var des =response[1];
		
		des =  des.replace('</p>%0d%0a%0d%0a<p class="note">','</p><p><em>');
		des = des.replace('</p>%0d%0a<p>','<br />');
		des = des.replace('</em></p>','</p>');
		console.log(des);
		$("#description").append(des);
		$("#feature").append(response[2]);
		$("#supplied").append(response[3]);
		$("#save").append(response[4]);
		$.each(response, function(index, value) 
		{
			
			
		});
		//$('#language-ul li').on("click",addEvent);
				
			});
}




function clearDesccriptionData()
{
	//document.getElementById("txtSubtitle").value ="";
	//CKEDITOR.instances.txtDescription.setData("");
	//document.getElementById("txtFeatures").value = "";
	//CKEDITOR.instances.txtSupplied.setData("");
	//document.getElementById("txtSave").value = "";
};

function clearLanguage()
{
//	var lang = $("#cboLanguages");
//	lang.find('option').remove();		
//	var select = document.getElementById('cboLanguages');
//	select.options[select.options.length] = new Option('SELECT', '0');	
//	document.getElementById("cboLanguages").disabled = true;	
};