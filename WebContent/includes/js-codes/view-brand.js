
$(document).ready(function() 
{	

	getAllBrands();
		

	
}); 

function getAllBrands(brandID)
{
	var getdata = "Get All"
	$.get('viewBrandServlet',
	{
		data : getdata
	},	
		function(response) 
		{	
			$.each(response, function(index, value) 
			{
				var BrandFPID = null;
				if(value.BrandFPID != "NONE")
					{
						BrandFPID = getFeaturePhoto(value.BrandFPID);
					}
				var Brand_label ='<div class = "row brands">'
								+'	<div id = "view-brand" class = "col-lg-9 brand-container">'
								+'		<div class = "row-eq-height">'
								+'			<div class = "brand-information">'
								+'				<div class="brand-label">'
								+'					<span class = "view-brand-label">'+ value.Brand_Label +'</span><br>'
								+'					<label class = "brand-label-field">Brand Label</label>'
								+'				</div>'
								+'			<div class = "brand-line"></div>'
								+' 			<div class = "col-lg-9 brand-name">'
								+'				<div class = "brand-name-data">'
								+'					<h5>Brand name: '+ value.Brand_name +'</h5>'
								+'				</div>'
								+'			</div>'
								+'			</div>'
								+'		</div>'
								+ '</div>';
				
				
				
				
				$("#view-brand-page").append(Brand_label);
			});
		
		
	});
}

function getFeaturePhoto(data)
{
	
}