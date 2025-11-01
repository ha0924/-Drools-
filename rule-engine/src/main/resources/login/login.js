$('#inputBox').submitForm({
    url:"/Document/SubmitDocumentCreate",
    dataType:"text",
    callback:function(data){
        endFileUpload();
        data=eval("("+data+")");
        alert(data.Content);
        if(data.Result > 0){
            location.href = data.Redirect;
        }
    },
    before:function(){
        startFileUpload();
        var errMsg ="";
    }
}).submit();