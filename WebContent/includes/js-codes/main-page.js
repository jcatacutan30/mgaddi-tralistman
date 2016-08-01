$(document).ready(function()
{
	 $('#sub-menu-description').click(function(){
		 $("#main-page-header").append('<h3 class="page-header" id = "main-page-header"><i class="fa fa-laptop"></i>Description</h3>');
		 
/*		 $("#main-page-header").innerHTML = "Description";
*/	  	
	 });


	  // Hide Overflow of Body on DOM Ready //
	$(document).ready(function(){
	    $("body").css("overflow", "hidden");
	});

	// Show Overflow of Body when Everything has Loaded //
	  $('.carousel').carousel({
	      interval: 5000 //changes the speed
	  });

	  $(document).ready(function(){
	      var height = $(window).height();
	      console.log(height);
	      $("#viewportdiv").niceScroll("#wrapperdiv",{cursorcolor:"#00F"});
	      
	     
	  });
});

function clickDescription(){
	
}