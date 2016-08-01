<%@include file="header.jsp"%>
<%@include file="main-page.jsp"%>
               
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
                	<div class="col-lg-4 col-md-4 col-sm-12 col-xs-12" style="display: flex;">
	                	<select class="form-control"  name = "view-cboLanguages"  id ="view-cboLanguages" disabled>
	                                <option value="0">Language</option>
	                	</select>
                	</div>
                </div>
				<br>
					<div id="display-record">						
					</div>
				

<div class="modal fade in" id="myModal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="false" style="display: none;">
	<div class="modal-dialog">
		<div class="modal-content">
			<div class="modal-header">
				<button type="button" class="close" data-dismiss="modal" aria-hidden="true">×</button>
					<h4 class="modal-title">
						<i class="fa fa-list-alt" aria-hidden="true"></i>
							<span>Description Update</span>
					</h4>
			</div>
 			<div class="modal-body">
 			<!-- UPDATE DESCRIPTION MODAL     -->
                    <%
                        CkEditorData ckEditor = new CkEditorData();
                     %>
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
