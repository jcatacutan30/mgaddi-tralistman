<%@include file="header.jsp"%>
<body>
    <section id="container" class="">
        <%@include file="sidebar.jsp"%>
        <!--sidebar end-->

        <!--main content start-->
        <section id="main-content" style="">
            <section class="wrapper">
                <!--overview start-->
                <div class="row" style="height: 45px; padding: 0px 15px; border-bottom: 5px solid #1f282f;margin-bottom: 5px;">
                    <div class="col-lg-12">
                        <h3 class="page-header"><i class="fa fa-laptop"></i> Dashboard</h3>
                    </div>

                </div>
                
                <div class="row">
					<div class="col-lg-4 col-md-4 col-sm-12 col-xs-12" style="display: flex;">
						<input id="txt-brands" type="text" class="form-control description-textbox" placeholder="Brands" readonly>
						<i id="icon-brands" class="fa fa-chevron-circle-down fa-4" aria-hidden="true" style="margin-left: 15px;font-size: 37px;"></i>
						
						
					</div><!--/.col-->
				
					<div class="col-lg-4 col-md-4 col-sm-12 col-xs-12" style="display: flex;">
						<input id="txt-products" type="text" class="form-control" placeholder="Language">
						<i id="icon-products" class="fa fa-chevron-circle-down fa-4" aria-hidden="true" style="margin-left: 15px;margin-left: 15px;font-size: 37px;""></i>		
					</div><!--/.col-->	
					
					<div class="col-lg-4 col-md-4 col-sm-12 col-xs-12" style="display: flex;">
						<input id="txt-languages" type="text" class="form-control" placeholder="Brands">
						<i id="icon-languages" class="fa fa-chevron-circle-down fa-4" aria-hidden="true" style="margin-left: 15px; margin-left: 15px;font-size: 37px;""></i>		
					</div><!--/.col-->
					
				</div>
				<div id="group-container" class="row list-group" style="display:none;">
					<div id="brand-list" class="col-lg-4 col-md-4 col-sm-12 col-xs-12 description-list" style="display:none;">
						<ul id="filter-brand-list">
							
						</ul>
						<input type="text" id="hidden-brand" style="display:none;">
					</div>
					<div  id="product-list" class="col-lg-4 col-lg-offset-4 col-md-4 col-md-offset-4 col-sm-12 col-xs-12 description-list" style="display:none;">
						<ul id="filter-product-list">
							
						</ul>
						<input type="text" id="hidden-product" style="display:none;">
					</div>
					<div  id="language-list" class="col-lg-4 col-lg-offset-8 col-md-4 col-md-offset-8 col-sm-12 col-xs-12 description-list" style="display:none;">
						<ul id="filter-language-list">
							
						</ul>
						
					</div>
				</div>	
				
					<div id="display-record">						
					</div>
				
            </section>
			
      	
				
                <!-- footer Section -->
                <div class="row">
					<hr>
					<!-- Footer -->
                	<footer>
                    	<div class="row">
                        	<div class="col-lg-12" style="text-align:center">
                            	<p>Copyright © Your Website 2014</p>
                        	</div>
                   		</div>
               		</footer>

           		</div>
		</section>
    </section>
    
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
                                              

                             
<script>

  // Hide Overflow of Body on DOM Ready //
$(document).ready(function(){
    $("body").css("overflow", "hidden");
    var brand = 2;
   	var res = 9;
    displayDescription(brand,res,0);
});

// Show Overflow of Body when Everything has Loaded //

</script>
 <script>
  $('.carousel').carousel({
      interval: 5000 //changes the speed
  });

  $(document).ready(function(){
      var height = $(window).height();
      console.log(height);
    //  $(".desc").niceScroll({cursorwidth: '10px', autohidemode: false, zindex: 999 });
      
     
      getCountDescriptionChar();
  });
  function getCountDescriptionChar(){
	  
  }
    </script>
</body>
</html>