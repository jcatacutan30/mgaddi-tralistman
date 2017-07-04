<%@include file="header.jsp"%>
<%@include file="main-page.jsp"%>
<script src="includes/js-codes/global.js"></script>
<script src="includes/js-codes/lineup_titles.js"></script>

  <script src="https://ajax.googleapis.com/ajax/libs/jquery/1.12.4/jquery.min.js"></script>
  <script src="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/js/bootstrap.min.js"></script>
  
<!-- LINEUP TITLE FILTER -->
<div class = "row">
	<div class="col-xs-3" >
	        <input type="search" class="form-search" placeholder="Search..." title = "Search Lineup titles" id = "lineupTitles-search" autofocus />
	</div>
	<div class="col-xs-3" >
		<select  name = "lineupTitles-filter-dropdown"  id ="lineupTitles-filter-dropdown" class = "form-search-select" >
			<option value="0">Filter by</option>
		    <option value="1">Brand Label</option>
		    <option value="2">Language</option>
		    <option value="3">Lineup Title</option>
		    <option disabled>---------------------</option>
		    <option value="0">All</option>            
		</select>
	</div>
	<div class="col-xs-3"  style="display: flex;">
       	<div class="button-add-modal" id = "view-lineupTitles-add-modal">
            <button  class="fa fa-plus-square fa-2x" type="button"></button>
		</div>
     </div>
     <div class="col-xs-3"  style="display: flex;">
       	<p></p>
     </div>
</div>

<br>
<div class = "filter-table">
	<table id = "lineupTitles-table" class="table table-striped table-bordered">
        <thead>
            <tr>
                <th class="col-xs-1">Lineup ID</th>           
                <th class="col-xs-1">Brand Label</th>
                <th class="col-xs-3">Brand Name</th>
                <th class="col-xs-1">Language</th>
                <th class="col-xs-3">Title</th>
                <th class="col-xs-1">Edit</th>
            </tr>
        </thead>
        <tbody></tbody>
	</table>
	<div id="pagination"></div>
</div>    
<!-- /LINEUP TITLE FILTER -->

<!-- ADD LINEUP TITLE MODAL -->
<div class="modal fade in" id="add-lineupTitles-modal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="false" style="display: none;">
	<div class="modal-dialog">
		<div class="modal-content" id = "modal-content-lineupTitles">
			<div class="modal-header">
				<button type="button" class="close" data-dismiss="modal" aria-hidden="true">×</button>
					<h4 class="modal-title">
						<i class="fa fa-list-alt" aria-hidden="true"></i>
							<span>Add Lineup Titles</span>
					</h4>
			</div>
 			<div class="modal-body"> 
 				<!-- <input type="radio" name="lineupTitle-option" id = "lineupTitle-option" value="By File" checked> By File<br><br> -->
				<form id = "add-lineupTitle-form" enctype="multipart/form-data" method = "post" >
					<input type="file" id="myFile" name = "myFile" accept="application/vnd.openxmlformats-officedocument.spreadsheetml.sheet, application/vnd.ms-excel"><br>
				</form>	
				<!--<button type="button" id = "add-lineupTitle-SampleFormat"> Export Format</button><br>
				<hr>
				 <input type="radio" name="lineupTitle-option" id = "lineupTitle-option" value="By Lineup"> By Lineup<br><br>
				<label>Lineup label:</label>
				<input class="form-control" name="add-lineupTitles-LineupLabel" id="add-lineupTitles-LineupLabel"><br>
				<label>Language:</label><br>
 				<select  name = "add-lineupTitles-LanguageID"  id ="add-lineupTitles-LanguageID" class="form-control">  
				</select><br>
				<label>Title:</label><br>
				<input class="form-control" name="add-lineupTitles-Title" id="add-lineupTitles-Title"><br> -->
						
<!-- <div class="container">
  <h3>Tabs</h3>
  <ul class="nav nav-tabs">
    <li class="active"><a href="#">By File</a></li>
    <li><a href="#">By Lineup</a></li>
  </ul>
  <br>
  <p><strong>Note:</strong> This example shows how to create a basic navigation tab. It is not toggleable/dynamic yet (you can't click on the links to display different content)- see the last example in the Bootstrap Tabs and Pills Tutorial to find out how this can be done.</p>
</div>	 -->					
			</div>
			<div class="modal-footer">
					<button data-dismiss="modal" class="btn btn-default" type="button">Close</button>
					<button class="btn btn-success" type="button" id = "add-new-lineupTitles"> Save</button>                                   
			</div>
		</div>
	</div>
</div>

<!-- ADD LINEUP TITLE MODAL -->






<%-- <%@include file="footer.jsp"%> --%>