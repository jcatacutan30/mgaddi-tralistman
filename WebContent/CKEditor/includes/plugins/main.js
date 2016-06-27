$(document).ready(function() {

});

function addfilter(e){
	 var eventClass = e.target.className;
	 console.log(eventClass);
	 if(eventClass == 'brands')
	    {
	        $("#textValaue").text("");
	        var clearing = "location";
	        clear(clearing);
	        var productLocation = e.currentTarget.textContent;
	        var filterLocation = $("#txt-productLocation").val(productLocation);
	        var valLocation = filterLocation.val();
	        $("#location-list").slideToggle();
	        $("#btn-location").removeClass('fa-chevron-circle-up');
	        $("#btn-location").addClass('fa-chevron-circle-down');
	        updatetype(valLocation);
	    }
}