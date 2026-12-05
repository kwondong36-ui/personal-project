/**
isEmpty(obj, msg)
	obj:form.input상자이름,  msg:공백일때, alert 메세지
 */
function isEmpty(obj, msg){
	var val = obj.value;
	var result= false;
	
	if(val == ""){
		alert(msg);
		obj.focus();
		result = true;
		}
		return result;
	}