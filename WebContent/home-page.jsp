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
    <title>Tralistman</title>
</head>
<body class="home-img3-body">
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
                        <a class="" href="description-page.jsp">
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
            <section class="wrapper" style="padding: 0px 15px; border-bottom: 5px solid #1f282f;background-color: #67A4C1;">
                <!--overview start-->
                <div class="row" style="height: 45px; ">
                    <div class="col-lg-12">
                        <h3 class="page-header"><i class="fa fa-laptop"></i> Dashboard</h3>
                    </div>

                </div>
            </section>
            <header id="myCarousel" class="carousel slide">
                <!-- Indicators -->
                <ol class="carousel-indicators" >
                    <li data-target="#myCarousel" data-slide-to="0" class="active"></li>
                    <li data-target="#myCarousel" data-slide-to="1"></li>
                    <li data-target="#myCarousel" data-slide-to="2"></li>
                </ol>

                <!-- Wrapper for slides -->
                <div class="carousel-inner" style="height: 300px;">
                    <div class="item active">
                        <div class="fill" style="background-image:url('includes/images/banner-GOT-KeyArt.jpg');"></div>
                        <div class="carousel-caption">
                            <h2>HBO Game of Thrones</h2>
                        </div>
                    </div>
                    <div class="item">
                        <div class="fill" style="background-image:url('includes/images/banner-NUFC.jpg');"></div>
                        <div class="carousel-caption">
                            <h2>Newcastle United Football Club</h2>
                        </div>
                    </div>
                    <div class="item">
                        <div class="fill" style="background-image:url('includes/images/banner-EMOJI-SpeechBubbles.jpg');"></div>
                        <div class="carousel-caption">
                            <h2>Emoji</h2>
                        </div>
                    </div>
                </div>

                <!-- Controls -->
                <a class="left carousel-control" href="#myCarousel" data-slide="prev">
                    <span class="icon-prev"></span>
                </a>
                <a class="right carousel-control" href="#myCarousel" data-slide="next">
                    <span class="icon-next"></span>
                </a>
            </header>

			<div class="container">
                <div class="row">
                    <div class="col-lg-12">
                        <h1 class="page-header">
                            Welcome to Management System
                        </h1>
                    </div>
                    <div class="col-lg-4">
                        <div class="panel panel-default" style="text-align: center;">
                            <div class="panel-heading">
                                <h4>HBO Game of Thrones</h4>
                            </div>
                            <div class="panel-body">
                                <img src="http://www.elcellonline.com/atg/GTKYART/TP-CR-IPH6-2.jpg" width="250px" height="250px">
                                <a href="#" class="btn btn-default">Display all</a>
                            </div>
                        </div>
                    </div>
                    <div class="col-lg-4">
                        <div class="panel panel-default" style="text-align: center;">
                            <div class="panel-heading">
                                <h4>HBO Game of Thrones</h4>
                            </div>
                            <div class="panel-body">
                                <img src="http://www.elcellonline.com/atg/GTKYART/TP-CR-IPH6-2.jpg" width="250px" height="250px">
                                <a href="#" class="btn btn-default">Display all</a>
                            </div>
                        </div>
                    </div>
                    <div class="col-lg-4">
                        <div class="panel panel-default" style="text-align: center;">
                            <div class="panel-heading">
                                <h4>HBO Game of Thrones</h4>
                            </div>
                            <div class="panel-body">
                                <img src="http://www.elcellonline.com/atg/GTKYART/TP-CR-IPH6-2.jpg" width="250px" height="250px">
                                <a href="#" class="btn btn-default">Display all</a>
                            </div>
                        </div>
                    </div>
                    <div class="col-lg-4">
                        <div class="panel panel-default" style="text-align: center;">
                            <div class="panel-heading">
                                <h4>HBO Game of Thrones</h4>
                            </div>
                            <div class="panel-body">
                                <img src="http://www.elcellonline.com/atg/GTKYART/TP-CR-IPH6-2.jpg" width="250px" height="250px">
                                <a href="#" class="btn btn-default">Display all</a>
                            </div>
                        </div>
                    </div>
                    <div class="col-lg-4">
                        <div class="panel panel-default" style="text-align: center;">
                            <div class="panel-heading">
                                <h4>HBO Game of Thrones</h4>
                            </div>
                            <div class="panel-body">
                                <img src="http://www.elcellonline.com/atg/GTKYART/TP-CR-IPH6-2.jpg" width="250px" height="250px">
                                <a href="#" class="btn btn-default">Display all</a>
                            </div>
                        </div>
                    </div>
                    <div class="col-lg-4">
                        <div class="panel panel-default" style="text-align: center;">
                            <div class="panel-heading">
                                <h4>HBO Game of Thrones</h4>
                            </div>
                            <div class="panel-body">
                                <img src="http://www.elcellonline.com/atg/GTKYART/TP-CR-IPH6-2.jpg" width="250px" height="250px">
                                <a href="#" class="btn btn-default">Display all</a>
                            </div>
                        </div>
                    </div>

                </div>
                <!-- /.row -->

                <!-- Portfolio Section -->
                <div class="row">
                    <div class="col-lg-12">
                        <h2 class="page-header">Product Types Available</h2>
                    </div>
                    <div class="col-md-4 col-sm-6">
                        <img class="img-responsive img-portfolio img-hover" src="http://elcellonline.com/listingimages2/templates_ebay/constantimages/casestyles/main-nav-9.png" alt="">

                    </div>
                    <div class="col-md-4 col-sm-6">
                        <img class="img-responsive img-portfolio img-hover" src="http://elcellonline.com/listingimages2/templates_ebay/constantimages/casestyles/main-nav-3.png" alt="">
                    </div>
                    <div class="col-md-4 col-sm-6">
                        <img class="img-responsive img-portfolio img-hover" src="http://elcellonline.com/listingimages2/templates_ebay/constantimages/casestyles/main-nav-10.png" alt="">
                    </div>
                    <div class="col-md-4 col-sm-6">
                        <img class="img-responsive img-portfolio img-hover" src="http://elcellonline.com/listingimages2/templates_ebay/constantimages/casestyles/main-nav-5.png" alt="">
                    </div>
                    <div class="col-md-4 col-sm-6">
                        <img class="img-responsive img-portfolio img-hover" src="http://elcellonline.com/listingimages2/templates_ebay/constantimages/casestyles/main-nav-6.png" alt="">
                    </div>
                    <div class="col-md-4 col-sm-6">
                        <img class="img-responsive img-portfolio img-hover" src="http://elcellonline.com/listingimages2/templates_ebay/constantimages/casestyles/main-nav-7.png" alt="">
                    </div>
                    <div class="col-md-4 col-sm-6">
                        <img class="img-responsive img-portfolio img-hover" src="http://elcellonline.com/listingimages2/templates_ebay/constantimages/casestyles/main-nav-8.png" alt="">
                    </div>
                    <div class="col-md-4 col-sm-6">
                        <img class="img-responsive img-portfolio img-hover" src="http://elcellonline.com/listingimages2/templates_ebay/constantimages/casestyles/main-nav-4.png" alt="">
                    </div>
                    <div class="col-md-4 col-sm-6">
                        <img class="img-responsive img-portfolio img-hover" src="http://elcellonline.com/listingimages2/templates_ebay/constantimages/casestyles/main-nav-1.png" alt="">
                    </div>
                </div>
                <!-- /.row -->

                <!-- Features Section -->
                <div class="row">
                   <!--  <div class="col-lg-12">
                        <h2 class="page-header">Modern Business Features</h2>
                    </div>
                    <div class="col-md-6">
                        <p>The Modern Business template by Start Bootstrap includes:</p>
                        <ul>
                            <li><strong>Bootstrap v3.2.0</strong>
                            </li>
                            <li>jQuery v1.11.0</li>
                            <li>Font Awesome v4.1.0</li>
                            <li>Working PHP contact form with validation</li>
                            <li>Unstyled page elements for easy customization</li>
                            <li>17 HTML pages</li>
                        </ul>
                        <p>Lorem ipsum dolor sit amet, consectetur adipisicing elit. Corporis, omnis doloremque non cum id reprehenderit, quisquam totam aspernatur tempora minima unde aliquid ea culpa sunt. Reiciendis quia dolorum ducimus unde.</p>
                    </div>
                    <div class="col-md-6">
                        <img class="img-responsive" src="http://placehold.it/700x450" alt="">
                    </div>
                </div>-->
                <!-- /.row -->

	              <!--  <hr> -->
	
	                <!-- Call to Action Section -->
	                <!-- <div class="well">
	                    <div class="row">
	                        <div class="col-md-8">
	                            <p>Lorem ipsum dolor sit amet, consectetur adipisicing elit. Molestias, expedita, saepe, vero rerum deleniti beatae veniam harum neque nemo praesentium cum alias asperiores commodi.</p>
	                        </div>
	                        <div class="col-md-4">
	                            <a class="btn btn-lg btn-default btn-block" href="#">Call to Action</a>
	                        </div>
	                    </div>
	                </div> -->
	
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
			</div>
               

        </section>
    </section>
	<script>

  // Hide Overflow of Body on DOM Ready //
$(document).ready(function(){
    $("body").css("overflow", "hidden");
});

// Show Overflow of Body when Everything has Loaded //
$(window).load(function(){
    $("body").css("overflow", "visible");        
    var nice=$('html').niceScroll({cursorborder:"",cursorcolor:"#333333",cursorwidth:"8px", boxzoom:true, autohidemode:false});

});
</script>
    <script>
        $('.carousel').carousel({
            interval: 5000 //changes the speed
        })

        $(document).ready(function(){
            var height = $(window).height();
            console.log(height);
            $("#viewportdiv").niceScroll("#wrapperdiv",{cursorcolor:"#00F"});
        });
    </script>
</body>
</html>