
function createResponse(error,data){
    const response={}
    if(error){
        response.status = 500
        response.data = error
        response.message = "Server Error"
    }else{
        response.status = 200
        response.data = data
        response.message = "Success!"
    }
    return response
}
module.exports = {createResponse}