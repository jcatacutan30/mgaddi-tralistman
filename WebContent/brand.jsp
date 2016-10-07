<%@include file="header.jsp"%>
<%@include file="main-page.jsp"%>
<script src="includes/js-codes/global.js"></script>
<script src="includes/js-codes/brand.js"></script>

<!-- BRAND FILTER -->
<div class = "row">
	<div class="col-xs-3" >
	        <input type="search" class="form-search" placeholder="Search..." title = "Search brand" id = "brand-search" autofocus />
	</div>
	<div class="col-xs-3" >
		<select  name = "brand-filter-dropdown"  id ="brand-filter-dropdown" class = "form-search-select">
			<option value="0">Filter by</option>
		    <option value="BrandID">Brand ID</option>
		    <option value="Name">Brand Name</option>
		    <option value="Label">Brand Label</option>
		    <option value="BrandFPID">Brand FPID</option>
		    <option disabled>---------------------</option>
		    <option value="0">All</option>            
		</select>
	</div>
	<div class="col-xs-3"  style="display: flex;">
       	<div class="button-add-modal" id = "view-brand-add-modal">
            <button  class="fa fa-plus-square fa-2x" type="button"></button>
		</div>
     </div>
     <div class="col-xs-3"  style="display: flex;">
       	<p></p>
     </div>
</div>

<br>
<div class = "filter-table" >
	<table id = "brands-table" class="table table-striped table-bordered">
        <thead>
            <tr>
                <th>Brand ID</th>
                <th>Brand Name</th>
                <th>Brand Label</th>
                <th>TemplateDirectory</th>
                <th>BrandFPID</th>
                <th>HasPackaging</th>
                <th>HasMaxSizePackaging</th>
                <th>IsCustom</th>
                <th>ENOnly</th>
                <th>Edit</th>
            </tr>
        </thead>
        <tbody></tbody>
	</table>
	<div id="pagination"></div>
</div>    
<!-- /BRAND FILTER -->

<!-- ADD BRAND MODAL -->
<div class="modal fade in" id="add-brand-modal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="false" style="display: none;">
	<div class="modal-dialog">
		<div class="modal-content" id = "modal-content-brand">
			<div class="modal-header">
				<button type="button" class="close" data-dismiss="modal" aria-hidden="true">×</button>
					<h4 class="modal-title">
						<i class="fa fa-list-alt" aria-hidden="true"></i>
							<span>Add brand</span>
					</h4>
			</div>
 			<div class="modal-body">  
 					<label>Brand name:</label> 
						<input class="form-control" style="height: 30px; width: 300px;"	name="add-brand-BrandName" id="add-brand-BrandName"><br>
					<label>Brand label:</label>
					<input class="form-control" style="height: 30px; width: 300px;" name="add-brand-BrandLabel" id="add-brand-BrandLabel">
					<div id = "add-brand-BrandLabelStatus"></div><br>
					<label>Template Directory:</label> 
					<input class="form-control" style="height: 30px; width: 300px;" name="add-brand-BrandDirectory" id="add-brand-BrandDirectory"><br>
					<input type="checkbox" id="add-brand-HasOwnBrandFPID" name="add-brand-HasOwnBrandFPID" checked>BrandFPID
					<select class="form-control"  name = "add-brand-BrandFPID"  id ="add-brand-BrandFPID" disabled></select>
					<br>
					<div class = "row">
						<div class = "col-sm-5">
							<input  type="checkbox" id="add-brand-HasPackaging" name = "add-brand-HasPackaging">HasPackaging
						</div>
						<div class = "col-sm-7">
							<input type="checkbox" id="add-brand-HasMaxSizePackaging" name="add-brand-HasMaxSizePackaging">HasMaxSizePackaging
						</div>
					</div><br>
					<div class = "row">
						<div class = "col-sm-5">
							<input type="checkbox" id="add-brand-IsCustom" name="add-brand-IsCustom">IsCustom
						</div>
						<div class = "col-sm-7">
							<input type="checkbox" id="add-brand-ENOnly" name="add-brand-ENOnly">ENOnly
						</div>	 			
 					</div>	
 								
			</div>
			<div class="modal-footer">
					<button data-dismiss="modal" class="btn btn-default" type="button">Close</button>
					<button class="btn btn-success" type="button" id = "add-new-brand"> Save</button>                                   
			</div>
		</div>
	</div>
</div>
<!-- ADD BRAND MODAL -->


<!-- update BRAND MODAL -->
<div class="modal fade in" id="update-brand-modal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="false" style="display: none;">
	<div class="modal-dialog">
		<div class="modal-content" id = "modal-content-brand">
			<div class="modal-header">
				<button type="button" class="close" data-dismiss="modal" aria-hidden="true">×</button>
					<h4 class="modal-title">
						<i class="fa fa-list-alt" aria-hidden="true"></i>
							<span>Update Brand</span>
					</h4>
			</div>
 			<div class="modal-body">  
 					<label>Brand name:</label> 
						<input class="form-control" style="height: 30px; width: 300px;"	name="update-brand-BrandName" id="update-brand-BrandName"><br>
					<label>Brand label:</label>
					<input class="form-control" style="height: 30px; width: 300px;" name="update-brand-BrandLabel" id="update-brand-BrandLabel">
					<div id = "update-brand-BrandLabelStatus"></div><br>
					<label>Template Directory:</label> 
					<input class="form-control" style="height: 30px; width: 300px;" name="update-brand-BrandDirectory" id="update-brand-BrandDirectory"><br>
					<label>BrandFPID:</label> 
					<input type="checkbox" id="update-brand-HasOwnBrandFPID" name="update-brand-HasOwnBrandFPID" style="display:none">
					<select class="form-control"  id="update-brand-BrandFPID"  name="update-brand-BrandFPID"></select>
					<br>
					<div class = "row">
						<div class = "col-sm-5">
							<input  type="checkbox" id="update-brand-HasPackaging" name = "update-brand-HasPackaging">HasPackaging
						</div>
						<div class = "col-sm-7">
							<input type="checkbox" id="update-brand-HasMaxSizePackaging" name="update-brand-HasMaxSizePackaging">HasMaxSizePackaging
						</div>
					</div><br>
					<div class = "row">
						<div class = "col-sm-5">
							<input type="checkbox" id="update-brand-IsCustom" name="update-brand-IsCustom">IsCustom
						</div>
						<div class = "col-sm-7">
							<input type="checkbox" id="update-brand-ENOnly" name="update-brand-ENOnly">ENOnly
						</div>	 			
 					</div>	
 					<input name="update-brand-BrandID" id="update-brand-BrandID" style="display:none;">
 								
			</div>
			<div class="modal-footer">
					<button data-dismiss="modal" class="btn btn-default" type="button">Close</button>
					<button class="btn btn-success" type="button" id = "update-new-brand"> Save changes</button>                                   
			</div>
		</div>
	</div>
</div>
<!-- update BRAND MODAL -->

	
<%-- <%@include file="footer.jsp"%> --%>