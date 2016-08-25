<%@include file="header.jsp"%>
<%@include file="main-page.jsp"%>
<script charset="UTF-8" src="includes/js-codes/description.js"></script>
<script src="includes/js-codes/global.js"></script>
<script type="text/javascript" src="CKEditor/ckeditor.js"></script>

<!-- DESCRIPTION FILTER -->
<div class = "row">
	<div class="col-lg-4 col-md-4 col-sm-12 col-xs-12" style="display: flex;">
		<select class="form-control"  name = "view-description-BrandID"  id ="view-description-BrandID" autofocus>
			<option value="0">SELECT - Brands</option>
		</select>
	</div>
	<div class="col-lg-4 col-md-4 col-sm-12 col-xs-12" style="display: flex;">
		<select class="form-control"  name = "view-description-ProductID"  id ="view-description-ProductID" disabled>
			<option value="0">SELECT - Product Type</option>
		</select>
	</div>
	<div class="col-lg-3 col-md-4 col-sm-12 col-xs-12" style="display: flex;">
		<select class="form-control"  name = "view-description-LanguageID"  id ="view-description-LanguageID" disabled>
			<option value="0">SELECT - Language</option>
		</select>
	</div>
	<div class="col-lg-1 col-md-2 col-sm-12 col-xs-12"  style="display: flex;">
		<div class="view-description-add-modal" id = "view-description-add-modal">
			<button  class="fa fa-plus-square fa-2x" type="button"></button>
		</div>
	</div>
</div><br>
	<div id="display-description-filter">						
	</div>
<!-- /DESCRIPTION FILTER -->	
			
<!-- ADD DESCRIPTION MODAL     -->		
<div class="modal fade in" id="add-description-modal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="false" style="display: none;overflow-y:hidden;" >
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header">
				<button type="button" class="close" data-dismiss="modal" aria-hidden="true">×</button>
					<h4 class="modal-title">
						<i class="fa fa-list-alt" aria-hidden="true"></i>
							<span>Add Description</span>
					</h4>
			</div>
			<div class="modal-body" style="height: 80%;overflow-y: auto;">  
			       <%
					    CkEditorData ckEditor = new CkEditorData();
					%>
                     <div id = "descriptionID" ></div>
                        <label>Brands: </label>
                            <select class="form-control"  name = "add-description-BrandID"  id ="add-description-BrandID" autofocus></select>
                            <br>
                        <label>Product Type: </label>
                            <select class="form-control" name = "add-description-ProductID" id="add-description-ProductID"></select>
                         <br> 
                        <label>Language: </label>
                            <select class="form-control" name ="add-description-LanguageID" id ="add-description-LanguageID"></select>
                        <br>
                        <label>Subtitle: </label>
                        <br>
                            <input class="form-control" style="height: 30px; width: 700px;" id="add-description-Subtitle" name="add-description-Subtitle">
                        <br>
                        <label>Description: </label>
                        <br>
                            <textarea name="add-description-Description" id="add-description-Description"></textarea>
                            <ckeditor:replace replace="add-description-Description" basePath="CKEditor/" config="<%=ckEditor.getCkDescription()%>"></ckeditor:replace>
                            
                        <br>                           
                        <label>Features: </label>
                        <br>
                            <textarea class="form-control" style="height: 70px; width: 700px;" name ="add-description-Features" id ="add-description-Features"></textarea>
                        
                        <br>                    
                        <label>Supplied: </label>                        
                        <br>
                            <textarea name="add-description-Supplied" id="add-description-Supplied"></textarea>
                            <ckeditor:replace replace="add-description-Supplied" basePath="CKEditor/" config="<%=ckEditor.getCkSupplied()%>" ></ckeditor:replace>
                        
                        <br>
                        <label>Save: </label>
                        <br>
                            <input class="form-control" style="height: 30px; width: 700px;" name="add-description-Save" id="add-description-Save">	
                            	
				</div>
				<div class="modal-footer">
					<button data-dismiss="modal" class="btn btn-default" type="button">Close</button>
					<button class="btn btn-success" type="button" id = "add-new-description">Save</button>                                    
				</div>
		</div>
	</div>
</div>
<!-- /ADD DESCRIPTION MODAL     -->
	
<!-- UPDATE DESCRIPTION MODAL     -->
<div class="modal fade in" id="update-description-modal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="false" style="display: none;overflow-y:hidden;" >
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header">
				<button type="button" class="close" data-dismiss="modal" aria-hidden="true">×</button>
					<h4 class="modal-title">
						<i class="fa fa-list-alt" aria-hidden="true"></i>
							<span>Update Description</span>
					</h4>
			</div>
			<div class="modal-body" style="height: 80%;overflow-y: auto;">  
                     <div id = "descriptionID" ></div>
                        <label>Brands: </label>
                            <select class="form-control"  name = "update-description-BrandID"  id ="update-description-BrandID" autofocus></select>
                            <br>
                        <label>Product Type: </label>
                            <select class="form-control" name = "update-description-ProductID" id="update-description-ProductID"></select>
                         <br> 
                        <label>Language: </label>
                            <select class="form-control" name ="update-description-LanguageID" id ="update-description-LanguageID"></select>
                        <br>
                        <label>Subtitle: </label>
                        <br>
                            <input class="form-control" style="height: 30px; width: 700px;" id="update-description-Subtitle" name="update-description-Subtitle">
                        <br>
                        <label>Description: </label>
                        <br>
                            <textarea name="update-description-Description" id="update-description-Description"></textarea>
                            <ckeditor:replace replace="update-description-Description" basePath="CKEditor/" config="<%=ckEditor.getCkDescription()%>"></ckeditor:replace>
                            
                        <br>                           
                        <label>Features: </label>
                        <br>
                            <textarea class="form-control" style="height: 70px; width: 700px;" name ="update-description-Features" id ="update-description-Features"></textarea>
                        
                        <br>                    
                        <label>Supplied: </label>                        
                        <br>
                            <textarea name="update-description-Supplied" id="update-description-Supplied"></textarea>
                            <ckeditor:replace replace="update-description-Supplied" basePath="CKEditor/" config="<%=ckEditor.getCkSupplied()%>" ></ckeditor:replace>
                        
                        <br>
                        <label>Save: </label>
                        <br>
                            <input class="form-control" style="height: 30px; width: 700px;" name="update-description-Save" id="update-description-Save">	
                            <input name="update-description-DescriptionID" id="update-description-DescriptionID" style="display:none;">					
				</div>
				<div class="modal-footer">
					<button data-dismiss="modal" class="btn btn-default" type="button">Close</button>
					<button class="btn btn-success" type="button" id = "update-new-description">Save</button>                                    
				</div>
		</div>
	</div>
</div>
<!-- /UPDATE DESCRIPTION MODAL     -->                                            

<%@include file="footer.jsp"%>
