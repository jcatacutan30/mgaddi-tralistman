<%@include file="header.jsp"%>
<%@include file="main-page.jsp"%>
   <script src="includes/js-codes/product.js"></script>
      <script src="includes/js-codes/global.js"></script>
   
	<div class = "row">
	   		<div class="col-lg-4 col-md-4 col-sm-12 col-xs-12" style="display: flex;">
		     	<select class="form-control"  name = "view-cboBrands"  id ="view-cboBrands" autofocus>
	                 <option value="0">Produsct Type</option>
	            </select>
	     	</div>
	     	<div class="col-lg-1 col-md-2 col-sm-12 col-xs-12"  style="display: flex;">
	        	<div class="btn-add-products" id = "btn-add-products">
	                <button  class="fa fa-plus-square fa-2x" type="button"></button>
				</div>
	      	</div>
	     	
	     </div>
	<br>
	<!--  ###### Display Brand ###### -->
<div id="view-product" class="branding-style">
</div>
	
	
<div class="modal fade in" id="add-product-modal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="false" style="display: none;">
	<div class="modal-dialog">
		<div class="modal-content" id = "modal-content-productype">
			<div class="modal-header">
				<button type="button" class="close" data-dismiss="modal" aria-hidden="true">×</button>
					<h4 class="modal-title">
						<i class="fa fa-list-alt" aria-hidden="true"></i>
							<span>Add Product type</span>
					</h4>
			</div>
 			<div class="modal-body">  
 			
 					<label>Product code:</label> 
					<input class="form-control" style="height: 30px; width: 300px;"	name="add-txt-product_code" id="add-txt-product_code">
					<div id = "status-product_code"> </div><br>
					<label>Product Description:</label>
					<input class="form-control" style="height: 30px; width: 300px;" name="add-txt-product_description" id="add-txt-product_description">
					<div id = "status-brand_label"> </div><br>
					<label>Color ID:</label> 
					<select class="form-control add-cbo-color_id"  name = "add-cbo-color_id"  id ="add-cbo-color_id" autofocus>
	                 	<option value="0">SELECT</option>
	            	</select><br>				
					<input  type="checkbox" id="add-chk-strawberry_image" name = "add-chk-strawberry_image">Has Strawberry image 			
 			</div>
				<div class="modal-footer">
					<button data-dismiss="modal" class="btn btn-default" type="button">Close</button>
					<button class="btn btn-success" type="button" id = "btn-product-save"> Save</button>                                   
				</div>
		</div>
	</div>
</div>
   
   
   <%@include file="footer.jsp"%>