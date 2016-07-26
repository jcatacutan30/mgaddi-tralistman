<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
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
    <link href="includes/css/style.css" rel="stylesheet">
    <link href="includes/css/style-responsive.css" rel="stylesheet" />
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
					<div class="row" style="padding: 2px 17px;">
						<div id="" class="description-container">
							<div class="row-eq-height">
								<div class="col-lg-3" style="background-color: #6CA6D3;padding: 0;color: #fff;">
									<div class="col-lg-6" style="padding: 2% 2%;font-size: 3rem;border-bottom: 5px solid #fff;border-right: 2px solid #fff;text-align: center;"> 
											<span>HC</span>
									</div>
									<div class="col-lg-4" style="padding: 2% 0%;font-size: 3rem;text-align: center;border-bottom: 5px solid #fff;border-right: 2px solid #fff;">
										<span> AG</span>
									</div>
									<div class="col-lg-2" style="padding: 2% 0%;font-size: 3rem;text-align: center;border-bottom: 5px solid #fff;">
										<span>UK</span>
									</div>
									<div class="col-lg-12" style="padding: 9% 3%;text-align: center;">
										<h3 style="line-height: 1;padding-top: 12%;">OFFICIAL ONE DIRECTION 1D LEATHER WALLET CASE FOR</h3>
									</div>
									<footer>
										
												  Update
										
									</footer>
								</div>
								<div class="col-lg-9" style="border-top: 2px solid #6CA6D3;border-bottom: 2px solid #6CA6D3;border-right: 2px solid #6CA6D3;background-color: #fff;">
									<div class="description-content col-lg-7" style="border-right: 2px solid #6CA6D3;">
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
								 	<div class="col-lg-5">
								 		
								 		<div class="row">
								 			<div class="col-lg-7">
									 			<h5>Features</h5>
									 				<ul>
									 					<li>Official licensed One Direction product</li>
									 					<li>Handcrafted leather construction</li>
									 					<li>Multiple card slots for ID or credit cards</li>
									 					<li>Multi-view stand. Ideal for watching movies</li>
									 					<li>Magnetic closure system</li>
									 					<li>Full access to all ports and speakers</li>
							 						</ul>
									 		</div>
									 		<div class="col-lg-5">
									 			<h5>Supplied</h5>
									 			<p>1 x Official licensed One Direction Leather Wallet Case</p>
									 			<p>Mobile device not supplied</p>
									 			<p class="note">Check out our eBay Shop to browse our huge selection of originally designed protective cases for your mobile device.</p>
									 		</div>
								 		</div>
								 		<div class="row" style="margin-top:0px;">
								 			<div class="col-lg-12">
								 				<h5>Save:</h5>
								 				<p>Free Worldwide Shipping</p>
								 			</div>
								 			
								 		</div>
								 	</div>
								</div>
							</div>
						</div>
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
        })

        $(document).ready(function(){
            var height = $(window).height();
            console.log(height);
            $("#viewportdiv").niceScroll("#wrapperdiv",{cursorcolor:"#00F"});
            
            $('#icon-brands').click(function(){
        		if($(this).hasClass("fa-chevron-circle-down")){
        			$(this).removeClass("fa-chevron-circle-down");
        			$(this).addClass("fa-chevron-circle-up");
        			$('#product-list').hide();
        			$('#language-list').hide();
        			$('#brand-list').show();
        			$('#group-container').slideToggle('slow');
        			displayBrands();
        			
        		}
        		else{
        			$(this).removeClass("fa-chevron-circle-up");
        			$(this).addClass("fa-chevron-circle-down");
        			$('#group-container').slideToggle('medium');
        			
        		}
        		
      
            });
            
            $('#icon-products').click(function(){
        		if($(this).hasClass("fa-chevron-circle-down")){
        			$(this).removeClass("fa-chevron-circle-down");
        			$(this).addClass("fa-chevron-circle-up");
        			
        			$('#language-list').hide();
        			$('#brand-list').hide();
        			$('#product-list').show();
        			$('#group-container').slideToggle('medium');
        			var brand = $('#hidden-brand').val();
        			displayproductType(brand);
        		}
        		else{
        			$(this).removeClass("fa-chevron-circle-up");
        			$(this).addClass("fa-chevron-circle-down");
        			$('#group-container').slideToggle('medium');
        		}
        		
      
            });
            
            $('#icon-languages').click(function(){
        		if($(this).hasClass("fa-chevron-circle-down")){
        			$(this).removeClass("fa-chevron-circle-down");
        			$(this).addClass("fa-chevron-circle-up");
        			$('#product-list').hide();
        			$('#brand-list').hide();
        			$('#language-list').show();
        			$('#group-container').slideToggle('medium');
        			var brand = $('#hidden-brand').val();
        			var product = $('#hidden-product').val();
        			displayLanguages(brand,product);
        		}
        		else{
        			$(this).removeClass("fa-chevron-circle-up");
        			$(this).addClass("fa-chevron-circle-down");
        			$('#group-container').slideToggle('medium');
        		}
        		
      
            });
        });
    </script>
</body>
</html>