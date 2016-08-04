/**
 * THIS IS WHERE ALL FUNCTION FOR ALL SYSTEMS
 */

/* THIS IS WHERE EVENT HANDLER*/
function addEvent(e){
	/*THIS IS WHERE THE CLASS IS IDENTIFY
	 * IT WILL USED TO ACCESS THE VALUE
	 * */
	var eventClass = e.currentTarget.className;
	
	/*FOR BRANDING PAGE*/
	
	/* ####### THIS WILL TRIM FOR THE CLASS OF THE FILTERING COMBO-BOX ON BRANDS #######*/
	eventClass = eventClass.replace("form-control ", "");
	
	if(eventClass == 'brand-list'){
		var brandID = e.currentTarget.value;
		clearHTMLTAGS("combo-box-branding");
		getAllBrands(brandID);
	}
	
	else if(eventClass == 'update-brand'){
		$('#update-brand-modal').modal();
		var brandID = e.currentTarget.id
		//console.log(brandID);
		displayBrandInfo(brandID);
		//addBrandValidation();
	}
		
}

function clearHTMLTAGS(type){
	/*
	 * THIS FUNCTION WILL CLEAR ALL HTML OR VALUE FOR THE SPECIFIC TYPE
	 * */
	
	/*THIS IS FOR BRANDING PAGE*/
	if(type == 'combo-box-branding'){ 							/*THIS SPECIFIC FILTERING FOR THE COMBO-BOX OF THE BRANDING PAGE*/
		document.getElementById("view-brand").innerHTML="";
	}
	else if(type == 'update-brand-modal'){						/*THIS SPECIFIC MODAL FOR THE UPDATE*/
		
		$("#update-txt-brand_name").val("");
		$("#update-txt-brand_label").val("");
		$("#update-txt-brand_directory").val("");
		$("#update-txt-brand_FPID").val("");
		$("#update-cbo-packaging").val("");
		$("#update-cbo-max_packaging").val("");
	}
		
}



/* FOR BRANDS*/

function getBrands() 											/*THIS FUNCTION IS TO DISPLAY THE LIST OF BRANDS, USED FOR FILTERING*/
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
			
			$("#view-cboBrands").on("change", addEvent);
		});	
	
}


