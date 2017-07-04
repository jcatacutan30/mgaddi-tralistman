$(document).ready(function() {
	$('#view-lineupTitles-add-modal').on('click',addEvent);
	$('#add-new-lineupTitles').on('click',addEvent);

});


function addEvent(e) {
	var eventClass = e.currentTarget.className;
	var eventId = e.delegateTarget.id;
	if (eventId == 'view-lineupTitles-add-modal') {
		displayAddLineupTitleModal();	
	} else if (eventId == 'add-new-lineupTitles') {
		addLineupTitle();	
	}

}


function displayAddLineupTitleModal(){
	 $('#add-lineupTitles-modal').modal({
	    	show: true
	 });	
}

function clearAddLineupTitleModal(){
	
}

function addLineupTitleValidation() {
	var path = $('#myFile').val();
	if (path == "") {
		alert("Please select file!");
		$('#myFile').focus();
		return false;
	} else {
		return true;
	}
}

function addLineupTitle(){
	var status = addLineupTitleValidation();
	if (status == true){
		$.ajax({
			 url : 'LineupTitleServlet',
			 type: 'POST',
		     dataType:'json',
		     async: false,
		     data:  new FormData(document.getElementById("add-lineupTitle-form")),
		     mimeType:"multipart/form-data",
		     contentType: false,
		     cache: false,
		     processData:false,	
		     success: function(response){
					/*var rows = [];
					rows.push("LineupLabel,LanguageID,Title");
					$.each(response, function(index, value){
						rows.push(value.LineupLabel+","+value.languageID+","+value.lineupTitle);				
					});	
					rows = rows.join("\n");						
					var uri = 'data:text/csv;charset=utf-8,' + encodeURIComponent(rows);
					var download_link = document.createElement('a');
					download_link.href = uri;
					download_link.download = "lineup_title-log.csv";
					document.body.appendChild(download_link);
					download_link.click();
					document.body.removeChild(download_link);		*/
		    	 
		    	 var rows = [];
					$.each(response, function(index, value){
						rows.push(value.LineupLabel+"\t"+value.languageID+"\t"+value.lineupTitle);				
					});	
					rows = rows.join("\n");						
					var uri = 'data:text/json;charset=utf-8,' + encodeURIComponent(rows);
					var download_link = document.createElement('a');
					download_link.href = uri;
					download_link.download = "lineup_title-log.txt";
					document.body.appendChild(download_link);
					download_link.click();
					document.body.removeChild(download_link);		
		     	},
		     error: function(response) 
			     {
		    	 console.log('Error = ' + JSON.stringify(response));
			     }          
		   });	
		console.log("asd");
	}
	 
}