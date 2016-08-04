<%@include file="header.jsp"%>
<%@include file="main-page.jsp"%>
   <script src="includes/js-codes/brand.js"></script>

	<div class = "row">
   		<div class="col-lg-4 col-md-4 col-sm-12 col-xs-12" style="display: flex;">
	     	<select class="form-control"  name = "view-cboBrands"  id ="view-cboBrands" autofocus>
                 <option value="0">Brands</option>
            </select>
     	</div>
     	<div class="col-lg-1 col-md-2 col-sm-12 col-xs-12"  style="display: flex;">
        	<div class="btn-add-brand" id = "btn-add-brand">
                <button  class="fa fa-plus-square fa-2x" type="button"></button>
			</div>
      	</div>
     	
     </div>
<br>

<div class="modal fade in" id="add-brand-modal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="false" style="display: none;">
	<div class="modal-dialog">
		<div class="modal-content-brand">
			<div class="modal-header">
				<button type="button" class="close" data-dismiss="modal" aria-hidden="true">×</button>
					<h4 class="modal-title">
						<i class="fa fa-list-alt" aria-hidden="true"></i>
							<span>Add brand</span>
					</h4>
			</div>
 			<div class="modal-body">  
 			
 					<label>Brand name:</label> 
					<input class="form-control" style="height: 30px; width: 300px;"	name="add-txt-brand_name" id="add-txt-brand_name"><br>
					<label>Brand label:</label>
					<input class="form-control" style="height: 30px; width: 300px;" name="add-txt-brand_label" id="add-txt-brand_label">
					<div id = "status-brand_label"> </div><br>
					<label>Template Directory:</label> 
					<input class="form-control" style="height: 30px; width: 300px;" name="add-txt-brand_directory" id="add-txt-brand_directory"><br>
					<label>BrandFPID:</label> 
					<input class="form-control" style="height: 30px; width: 300px;" name="add-txt-brand_FPID" id="add-txt-brand_FPID" onkeypress="return checkValue(event)"><label id = "status-brand_FPID"> </label><br>
					<input  type="checkbox" id="add-cbo-packaging" name = "cbo-packaging">Packaging
					<input type="checkbox" id="add-cbo-max_packaging" name="cbo-max_packaging">Maximum size of packaging
 			
 			</div>
				<div class="modal-footer">
					<button data-dismiss="modal" class="btn btn-default" type="button">Close</button>
					<button class="btn btn-success" type="button" id = "btn-update-description"> Save</button>                                   
				</div>
		</div>
	</div>
</div>

				
	<div id="view-brand" class="branding-style"></div>
	
<%@include file="footer.jsp"%>