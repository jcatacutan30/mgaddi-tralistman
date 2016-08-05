<%@include file="header.jsp"%>
<%@include file="main-page.jsp"%>
<script src="includes/js-codes/description.js"></script>
<script src="includes/js-codes/global.js"></script>
<!-- <script src="includes/js-codes/description-functions.js"></script>
<script src="includes/js-codes/add-description.js"></script> -->

                <div class = "row">
               		<div class="col-lg-4 col-md-4 col-sm-12 col-xs-12" style="display: flex;">
	                	<select class="form-control"  name = "view-cboBrands"  id ="view-cboBrands" autofocus>
	                                <option value="0">Brands</option>
	                	</select>
	                </div>
	                <div class="col-lg-4 col-md-4 col-sm-12 col-xs-12" style="display: flex;">
	                	<select class="form-control"  name = "view-cboProductTypes"  id ="view-cboProductTypes" disabled>
	                                <option value="0">Product Type</option>
	                	</select>
                	</div>
                	<div class="col-lg-3 col-md-4 col-sm-12 col-xs-12" style="display: flex;">
	                	<select class="form-control"  name = "view-cboLanguages"  id ="view-cboLanguages" disabled>
	                                <option value="0">Language</option>
	                	</select>
                	</div>
                	<div class="col-lg-1 col-md-2 col-sm-12 col-xs-12"  style="display: flex;">
                		<div class="btn-add-description" id = "btn-add-description">
                		<button  class="fa fa-plus-square fa-2x" type="button"></button>
						</div>
                	</div>
                </div>
				<br>
					<div id="display-record">						
					</div>
					
<div class="modal fade in" id="add-description-modal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="false" style="display: none;overflow-y:hidden;">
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
                            <select class="form-control"  name = "add-cboBrands"  id ="add-cboBrands" autofocus>
                                <option value="0">SELECT</option>
                            </select>
                            
                            <br>
                        <label>Product Type: </label>
                            <select class="form-control" name = "add-cboProductTypes" id="add-cboProductTypes">
                                <option value="0">SELECT</option>
                            </select>
                            
                         <br> 
                        <label>Language: </label>
                            <select class="form-control" name ="add-cboLanguages" id ="add-cboLanguages">
                                <option value="0">SELECT</option>
                            </select>
                            
                        <br>
                        <label>Subtitle: </label>
                        <br>
                            <input class="form-control" style="height: 30px; width: 700px;" id="add-txtSubtitle" name="add-txtSubtitle">
                            
                        <br>
                        <label>Description: </label>
                        <br>
                            <textarea name="addtxtDescription" id="addtxtDescription"></textarea>
                            <ckeditor:replace replace="addtxtDescription" basePath="CKEditor/" config="<%=ckEditor.getCkDescription()%>"></ckeditor:replace>
                            
                        <br>                           
                        <label>Features: </label>
                        <br>
                            <textarea class="form-control" style="height: 70px; width: 700px;" name ="add-txtFeatures" id ="add-txtFeatures"></textarea>
                        
                        <br>                    
                        <label>Supplied: </label>                        
                        <br>
                            <textarea name="addtxtSupplied" id="addtxtSupplied"></textarea>
                            <ckeditor:replace replace="addtxtSupplied" basePath="CKEditor/" config="<%=ckEditor.getCkSupplied()%>" ></ckeditor:replace>
                        
                        <br>
                        <label>Save: </label>
                        <br>
                            <input class="form-control" style="height: 30px; width: 700px;" name="add-txtSave" id="add-txtSave">				
				</div>
				<div class="modal-footer">
					<button data-dismiss="modal" class="btn btn-default" type="button">Close</button>
					<button class="btn btn-success" type="button" id = "btn-save-description">Save</button>                                    
				</div>
		</div>
	</div>
</div>
				
<!-- UPDATE DESCRIPTION MODAL     -->
<div class="modal fade in" id="update-description-modal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="false" style="display: none;overflow-y:hidden;">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header">
				<button type="button" class="close" data-dismiss="modal" aria-hidden="true">×</button>
					<h4 class="modal-title">
						<i class="fa fa-list-alt" aria-hidden="true"></i>
							<span>Description Update</span>
					</h4>
			</div>
 			<div class="modal-body" style="height: 80%;overflow-y: auto;">                  
                     <div id = "descriptionID" ></div>
                        <label>Brands: </label>
                            <select class="form-control"  name = "cboBrands"  id ="cboBrands" autofocus>
                                <option value="0">SELECT</option>
                            </select>
                            
                            <br>
                        <label>Product Type: </label>
                            <select class="form-control" name = "cboProductTypes" id="cboProductTypes">
                                <option value="0">SELECT</option>
                            </select>
                            
                         <br> 
                        <label>Language: </label>
                            <select class="form-control" name ="cboLanguages" id ="cboLanguages">
                                <option value="0">SELECT</option>
                            </select>
                            
                        <br>
                        <label>Subtitle: </label>
                        <br>
                            <input class="form-control" style="height: 30px; width: 700px;" id="txtSubtitle" name="txtSubtitle">
                            
                        <br>
                        <label>Description: </label>
                        <br>
                            <textarea name="txtDescription" id="txtDescription"></textarea>
                            <ckeditor:replace replace="txtDescription" basePath="CKEditor/" config="<%=ckEditor.getCkDescription()%>"></ckeditor:replace>
                            
                        <br>                           
                        <label>Features: </label>
                        <br>
                            <textarea class="form-control" style="height: 70px; width: 700px;" name ="txtFeatures" id ="txtFeatures"></textarea>
                        
                        <br>                    
                        <label>Supplied: </label>                        
                        <br>
                            <textarea name="txtSupplied" id="txtSupplied"></textarea>
                            <ckeditor:replace replace="txtSupplied" basePath="CKEditor/" config="<%=ckEditor.getCkSupplied()%>" ></ckeditor:replace>
                        
                        <br>
                        <label>Save: </label>
                        <br>
                            <input class="form-control" style="height: 30px; width: 700px;" name="txtSave" id="txtSave">
                            <input name="updateDescriptionID" id="updateDescriptionID" style="display:none;">	
			</div>
				<div class="modal-footer">
					<button data-dismiss="modal" class="btn btn-default" type="button">Close</button>
					<button class="btn btn-success" type="button" id = "btn-update-description">Save changes</button>  
                             
				</div>
		</div>
	</div>
</div>
<!-- /UPDATE DESCRIPTION MODAL     -->                                            

<%@include file="footer.jsp"%>
