<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
     <%@page import="tralistman.config.CkEditor"%>
	<%@page import="tralistman.model.CkEditorData"%>
	<%@taglib uri="http://ckeditor.com" prefix="ckeditor"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="description" content="Centralized Content Listing Management">
    <meta name="author" content="Edwin Abuan && Ma. Edralyn Rose Gaddi">

    <!-- Bootstrap CSS -->
    <link href="includes/css/bootstrap.min.css" rel="stylesheet">
    <!-- bootstrap theme -->
    <link href="includes/css/bootstrap-theme.css" rel="stylesheet">
    <!--external css-->
    <!-- font icon -->
    <link href="includes/css/elegant-icons-style.css" rel="stylesheet" />
    <link href="includes/css/font-awesome.min.css" rel="stylesheet" />
    <!-- owl carousel -->
    <link rel="stylesheet" href="includes/css/owl.carousel.css" type="text/css">
    <!-- full calendar css-->

    <link href="includes/css/widgets.css" rel="stylesheet">
    <link href="includes/css/equal-height-columns.css" rel="stylesheet">
  
    <link href="includes/css/style-responsive.css" rel="stylesheet" />
      <link href="includes/css/style.css" rel="stylesheet">
    <!-- HTML5 shim and Respond.js IE8 support of HTML5 -->
    <!--[if lt IE 9]>
    <script src="includes/js/html5shiv.js"></script>
    <script src="includes/js/respond.min.js"></script>
    <script src="includes/js/lte-ie7.js"></script>
    <![endif]-->
    <script src="includes/js/jquery.js"></script>
    <script src="includes/js/jquery-ui-1.10.4.min.js"></script>
    <script src="includes/js/jquery-1.8.3.min.js"></script>
    <script type="text/javascript" src="includes/js/jquery-ui-1.9.2.custom.min.js"></script>
    <!-- bootstrap -->
    <script src="includes/js/bootstrap.min.js"></script>
    <!-- nice scroll -->
    <script src="includes/js/jquery.scrollTo.min.js"></script>
    <script src="includes/js/jquery.nicescroll.js" type="text/javascript"></script>
    <!-- charts scripts -->
    <script src="includes/plugins/jquery-knob/js/jquery.knob.js"></script>
    <script src="includes/js/jquery.sparkline.js" type="text/javascript"></script>
    <script src="includes/js/owl.carousel.js" ></script>
    <script src="includes/js/jquery.rateit.min.js"></script>
    <!-- custom select -->
    <script src="includes/js/jquery.customSelect.min.js" ></script>
    <!--custome script for all page-->
    <script src="includes/js/scripts.js"></script>
    <!-- custom script for this page-->
    <script src="includes/js/jquery.autosize.min.js"></script>
    <script src="includes/js/jquery.placeholder.min.js"></script>
    <script src="includes/js/sparklines.js"></script>
    <script src="includes/js/jquery.slimscroll.min.js"></script>
    <script src="includes/js/description.js"></script>
    
   
    <title>Tralistman</title>
</head>
<body>
    <section id="container" class="">
        <aside>
            <div id="sidebar"  class="nav-collapse ">
                <!-- sidebar menu start-->
                <ul class="sidebar-menu">
                    <li class="active">
                        <a class="" href="#">
                            <i class="icon_house_alt"></i>
                            <span>Listing Management</span>
                        </a>
                    </li>
                    <li class="sub-menu">
                        <a href="javascript:;" class="">
                            <i class="icon_desktop"></i>
                            <span>Required Fields</span>
                            <span class="menu-arrow arrow_carrot-right"></span>
                        </a>
                        <ul class="sub">
                            <li><a class="" href="#">Product Types</a></li>
                            <li><a class="" href="#">Brands</a></li>
                            <li><a class="" href="#">Languages</a></li>
                        </ul>
                    </li>
                    <li class="sub-menu">
                        <a class="" href="home.jsp">
                            <i class="icon_document_alt"></i>
                            <span>Description</span>
                        </a>
                    </li>



                </ul>
                <!-- sidebar menu end-->
            </div>
        </aside>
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
						<i id="icon-products" class="fa fa-chevron-circle-down fa-4" aria-hidden="true" style="margin-left: 15px;margin-left: 15px;font-size: 37px;"></i>		
					</div>
					<!--/.col-->	
					
					<div class="col-lg-4 col-md-4 col-sm-12 col-xs-12" style="display: flex;">
						<input id="txt-languages" type="text" class="form-control" placeholder="Brands">
						<i id="icon-languages" class="fa fa-chevron-circle-down fa-4" aria-hidden="true" style="margin-left: 15px; margin-left: 15px;font-size: 37px;"></i>		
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
				<!-- 	<div class="row description-ID">
						<div id="sample" class="description-container">
							<div class="row-eq-height">
								<div class="col-lg-3 description-information">
									<div class="col-lg-6 descript-product"> 
											<span>HC</span>
									</div>
									<div class="col-lg-4 descript-brand">
										<span> AG</span>
									</div>
									<div class="col-lg-2 descript-language">
										<span>UK</span>
									</div>
									<div class="col-lg-12 subtitle-text">
										<h3>OFFICIAL ONE DIRECTION 1D LEATHER WALLET CASE FOR</h3>
									</div>
								
								</div>
								<div class="col-lg-9 description-content">
									<div class="description-data col-lg-7">
										<h5>Description: </h5>
										<p>Are you a true 'Directioner' or know someone that is? Why not treat yourself or someone special to an official One Direction licensed case.</p>
										<p><span class="emphasize">Designed for modern lifestyle.</span> One Direction's soft leather wallet style mobile case has been handmade to 
										be stylish and functional.</p>
										<p>
											<span class="emphasize">Refined style and protection.</span> This stylish case suits any occasion whist keeping your mobile device 
											protected and functional. It is designed to be sleek enough for your pocket, yet secure with its magnetic closure system to hold your mobile 
											device whilst allowing easy access to ports and sockets.
										</p>
										<p>
											<span class="emphasize">Form meets function.</span> This wallet conveniently features three slots to hold your credit cards and cash. And
											 when it is time to relax you can set your mobile device to your preferred viewing angle with its adaptable angular mechanism to watch 
											 videos, check newsfeed or go social - the perfect partner for your mobile device.
										 </p>
										 <p>
										 	<span class="emphasize">Impressive prints and designs.</span> For those with a taste for the latest fashion trends, we offer the widest 
										 	selection of One Direction designs to fit your personality and unique sense of style.
									 	</p>
								 	</div>
								 	<div class="col-lg-5 description-feature-supplied-part">
								 		<div class="row feature-supplied-group">
								 			<div class="col-lg-6 col-md-6 col-sm-12 col-xs-12 feature-group">
									 			<h5>Features</h5>
									 				<ul style="padding-left: 6%;">
									 					<li>Official licensed One Direction product</li>
									 					<li>Handcrafted leather construction</li>
									 					<li>Multiple card slots for ID or credit cards</li>
									 					<li>Multi-view stand. Ideal for watching movies</li>
									 					<li>Magnetic closure system</li>
									 					<li>Full access to all ports and speakers</li>
							 						</ul>
									 		</div>
									 		<div class="col-lg-6 col-md-6 col-sm-6 col-xs-6 supplied-group" >
									 			<h5>Supplied</h5>
									 			<p>1 x Official licensed One Direction Leather Wallet Case</p>
									 			<p>Mobile device not supplied</p>
									 			<p class="note">Check out our eBay Shop to browse our huge selection of originally designed protective cases for your mobile device.</p>
									 		</div>
								 		</div>
								 		<div class="row description-save-update-group">
								 			<div class="col-lg-9 col-md-8 save-group">
								 				<h5>Save:</h5>
								 				<p>Free Worldwide Shipping</p>
								 			</div>
								 			<div class="col-lg-3 update-group">
								 				<i class="fa fa-pencil fa-3x"></i>
								 			</div>
								 		</div>
								 	</div>
								 	
								</div>
							</div>
						</div>
					</div> -->
				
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
	<div class="modal-dialog modal-lg" >
    	<div class="modal-content">
        	<div class="modal-header">
            	<button type="button" class="close" data-dismiss="modal" aria-hidden="true">×</button>
                	<h4 class="modal-title" id="groupID">
                		<span></span>
                	</h4>
            </div>
		        <div class="modal-body">

<!-- UPDATE DESCRIPTION MODAL	 -->
					<%
				        CkEditorData ckEditor = new CkEditorData();
				     %><br>    
					<form method="post" name="frm-updDescription" action = "updateDescriptionServlet">					
					    <label>Brands: </label>
						    <select name = "cboBrands"  id ="cboBrands" autofocus>
						        <option value="0">SELECT</option>
						    </select>
						    
					    	<br><br>
					    <label>Product Type: </label>
						    <select  name = "cboProductTypes" id="cboProductTypes">
						        <option value="0">SELECT</option>
						    </select>
						    
					    		<br><br>
					    <label>Language: </label>
						    <select name ="cboLanguages" id ="cboLanguages">
						        <option value="0">SELECT</option>
						    </select>
						    
					    		<br><br>
					    <label>Subtitle: </label>
					    <br>
					    	<input style="height: 50px; width: 700px;" id="txtSubtitle" name="txtSubtitle">
					    	
					    		<br><br>
					    <label>Description: </label>
					    <br>
					    	<textarea name="txtDescription" id="txtDescription"></textarea>
					    	<ckeditor:replace replace="txtDescription" basePath="CKEditor/" config="<%=ckEditor.getCkDescription()%>"></ckeditor:replace>
					    	<br><br>
					    	
					    <label>Features: </label>
					    <br>
					    	<textarea style="height: 70px; width: 700px;" name ="txtFeatures" id ="txtFeatures"></textarea>
					    
					    <br><br>					    
					    <label>Supplied: </label>					    
					    <br>
					    	<textarea name="txtSupplied" id="txtSupplied"></textarea>
					    	<ckeditor:replace replace="txtSupplied" basePath="CKEditor/" config="<%=ckEditor.getCkSupplied()%>" ></ckeditor:replace>
					    
					    <br><br>
					    <label>Save: </label>
					    <br>
					    	<input style="height: 50px; width: 700px;" name="txtSave" id="txtSave">
					   
					    <br><br>
					    	<button type="submit" id = "btnEditDescription">UPDATE DESCRIPTION</button>
					</form>
<!-- /UPDATE DESCRIPTION MODAL	 -->

				</div>
					<div class="modal-footer">
				    	<button data-dismiss="modal" class="btn btn-default" type="button">Close</button>
				        	<button class="btn btn-success" type="button">Save changes</button>
				    </div>
    	</div>
	</div>
</div>

<script>

  // Hide Overflow of Body on DOM Ready //
$(document).ready(function(){
    $("body").css("overflow", "hidden");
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
      $("#viewportdiv").niceScroll("#wrapperdiv",{cursorcolor:"#00F"});
      
     
      getCountDescriptionChar();
  });
  function getCountDescriptionChar(){
	  
  }
    </script>
</body>
</html>