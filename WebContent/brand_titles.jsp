<%@include file="header.jsp"%>
<%@include file="main-page.jsp"%>
<script src="includes/js-codes/global.js"></script>
<script src="includes/js-codes/brand_titles.js"></script>

<!-- BRAND TITLE FILTER -->
<div class = "row">
	<div class="col-xs-3" >
	        <input type="search" class="form-search" placeholder="Search..." title = "Search brand titles" id = "brandTitles-search" autofocus />
	</div>
	<div class="col-xs-3" >
		<select  name = "brandTitles-filter-dropdown"  id ="brandTitles-filter-dropdown" class = "form-search-select" >
			<option value="0">Filter by</option>
		    <option value="1">Brand Name</option>
		    <option value="2">Language</option>
		    <option value="3">Brand Title</option>
		    <option disabled>---------------------</option>
		    <option value="0">All</option>            
		</select>
	</div>
	<div class="col-xs-3"  style="display: flex;">
       	<div class="button-add-modal" id = "view-brandTitles-add-modal">
            <button  class="fa fa-plus-square fa-2x" type="button"></button>
		</div>
     </div>
     <div class="col-xs-3"  style="display: flex;">
       	<p></p>
     </div>
</div>

<br>
<div class = "filter-table">
	<table id = "brandTitles-table" class="table table-striped table-bordered">
        <thead>
            <tr>
                <th >Brand ID</th>           
                <th >Brand Label</th>
                <th>Brand Name</th>
                <th>Language</th>
                <th>Brand Title</th>
                <th>Edit</th>
                <!-- <th class="col-xs-1 ">Brand Name</th>
                <th class="col-xs-2 bgColor-UK table-header">English - UK</th>
                <th class="col-xs-2 bgColor-US table-header">English - US</th>
                <th class="col-xs-2 bgColor-DE table-header">German</th>
                <th class="col-xs-2 bgColor-IT table-header">Italian</th>
                <th class="col-xs-2 bgColor-JP table-header">Japanese</th> -->
            </tr>
        </thead>
        <tbody></tbody>
	</table>
	<div id="pagination"></div>
</div>    
<!-- /BRAND TITLE FILTER -->


<!-- ADD BRAND TITLE MODAL -->
<div class="modal fade in" id="add-brandTitles-modal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="false" style="display: none;">
	<div class="modal-dialog">
		<div class="modal-content" id = "modal-content-brandTitles">
			<div class="modal-header">
				<button type="button" class="close" data-dismiss="modal" aria-hidden="true">×</button>
					<h4 class="modal-title">
						<i class="fa fa-list-alt" aria-hidden="true"></i>
							<span>Add Brand Titles</span>
					</h4>
			</div>
 			<div class="modal-body"> 
 			<input type="file" id="myFile">
 			
 				<label>Brand</label>
 				<select class="form-control"  name = "add-brandTitles-BrandID"  id ="add-brandTitles-BrandID"></select><br>
 				<label>Brand Name</label>
 				<input class="form-control" name="add-brandTitles-BrandName" id="add-brandTitles-BrandName"><br>
 					<table id = "brandTitles-add-table" class="table table-striped table-bordered">
						<thead>
						    <tr>
						    	<th>Language</th>
						        <th>Brand Title</th>
						    </tr>
					    </thead>
					    <tbody>
					    </tbody>
					</table> 					 								
			</div>
			<div class="modal-footer">
					<button data-dismiss="modal" class="btn btn-default" type="button">Close</button>
					<button class="btn btn-success" type="button" id = "add-new-brandTitles"> Save</button>                                   
			</div>
		</div>
	</div>
</div>

<!-- ADD BRAND TITLE MODAL -->


<%-- <%@include file="footer.jsp"%> --%>