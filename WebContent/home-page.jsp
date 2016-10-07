<%@include file="header.jsp"%>
<body class="home-img3-body">
    <section id="container" class="">
        <%@include file="sidebar.jsp"%>
        <!--sidebar end-->

        <!--main content start-->
        <section id="main-content" style="">
            <section class="wrapper" style="padding: 0px 15px; border-bottom: 5px solid #1f282f;background-color: #67A4C1;">
                <!--overview start-->
                <div class="row" style="height: 45px; ">
                    <!-- <div class="col-lg-12"> -->
                    <div class="col-lg-4 col-md-4 col-sm-12 col-xs-12">	
                        <h3 class="page-header"><i class="fa fa-laptop"></i> Dashboard</h3>
                    </div>
                         <%
							String userName = null;
							Cookie[] cookies = request.getCookies();
							if(cookies !=null){
							for(Cookie cookie : cookies){
								if(cookie.getName().equals("username")) userName = cookie.getValue();
							}
							}
							if(userName == null) response.sendRedirect("index.jsp");
							%>
					<div class="col-lg-4 col-md-4 col-sm-12 col-xs-12">							
						<h3 class="page-header"><i class="fa fa-user"></i>Hi <%=userName %></h3>
                    </div>     
                    <div class="col-lg-4 col-md-4 col-sm-12 col-xs-12">							
							<form action="logoutServlet" method="post">
								<input type="submit" value="Logout" >
							</form>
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
                <div class="carousel-inner" style="height:110px;;">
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

				<div class="row" style="height: 800px;overflow-y: auto;width: 101%;margin-top: 0.5%;">
                    
                    <div class="row" style="margin:0px;padding: 0% 2%;">
                    	<div class="col-lg-12">
	                        <h1 class="page-header">
	                            Welcome to Management System
	                        </h1>
	                    </div>
                    </div>
                    <div class="row"style="margin:0px;padding:0% 2%;">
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
	                                <h4>Photo Doodle</h4>
	                            </div>
	                            <div class="panel-body">
	                                <img src="http://www.elcellonline.com/atg/1DPHTDO/TP-CR-IPH6-2.jpg" width="250px" height="250px">
	                                <a href="#" class="btn btn-default">Display all</a>
	                            </div>
	                        </div>
	                    </div>
	                    <div class="col-lg-4">
	                        <div class="panel panel-default" style="text-align: center;">
	                            <div class="panel-heading">
	                                <h4>Song Titles</h4>
	                            </div>
	                            <div class="panel-body">
	                                <img src="http://www.elcellonline.com/atg/ACDCHEL/TP-CR-IPH5-2.jpg" width="250px" height="250px">
	                                <a href="#" class="btn btn-default">Display all</a>
	                            </div>
	                        </div>
	                    </div>
	                    <div class="col-lg-4">
	                        <div class="panel panel-default" style="text-align: center;">
	                            <div class="panel-heading">
	                                <h4>Cosmic Swirls</h4>
	                            </div>
	                            <div class="panel-body">
	                                <img src="http://www.elcellonline.com/atg/AGCSWIR/TP-CR-G9300-2.jpg" width="250px" height="250px">
	                                <a href="#" class="btn btn-default">Display all</a>
	                            </div>
	                        </div>
	                    </div>
	                    <div class="col-lg-4">
	                        <div class="panel panel-default" style="text-align: center;">
	                            <div class="panel-heading">
	                                <h4>Aztec Animal Faces</h4>
	                            </div>
	                            <div class="panel-body">
	                                <img src="http://www.elcellonline.com/atg/AZAN2/TP-CR-IPADMINI2-2.jpg" width="250px" height="250px">
	                                <a href="#" class="btn btn-default">Display all</a>
	                            </div>
	                        </div>
	                    </div>
	                    <div class="col-lg-4">
	                        <div class="panel panel-default" style="text-align: center;">
	                            <div class="panel-heading">
	                                <h4>Bearded Bravado</h4>
	                            </div>
	                            <div class="panel-body">
	                                <img src="http://www.elcellonline.com/atg/BEARD/TP-CR-IPH6-2.jpg" width="250px" height="250px">
	                                <a href="#" class="btn btn-default">Display all</a>
	                            </div>
	                        </div>
	                    </div>
                    </div>
                    
                     <div class="row" style="margin:0px;padding:0% 2%;">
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

                </div>
                <!-- /.row -->

                <!-- Portfolio Section -->
               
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

</body>
</html>