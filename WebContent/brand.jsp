<%@include file="header.jsp"%>
<%@include file="main-page.jsp"%>
   <script src="includes/js-codes/brand.js"></script>

	<div class = "row">
   		<div class="col-lg-4 col-md-4 col-sm-12 col-xs-12" style="display: flex;">
	     	<select class="form-control"  name = "view-cboBrands"  id ="view-cboBrands" autofocus>
                 <option value="0">Brands</option>
            </select>
     	</div>
     	
     </div>
<br>
				
	<div id="view-brand" class="branding-style"></div>
	
<%@include file="footer.jsp"%>
<script>
$(document).ready(function(){
	getAllBrands(0);
	getBrandsDescriptionView();
	$("#view-cboBrands").on('change', function(){
		clear("brand-view");
		var brandID = $(this).val();
		getAllBrands(brandID);
	});
	
	
});
</script>