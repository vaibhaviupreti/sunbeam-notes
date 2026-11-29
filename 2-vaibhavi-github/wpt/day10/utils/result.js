//single function to handle all get post...requests
function createResult(error,data){
    const result = {}
    if (data){
        result.status = 200
        result.data = data
    }
    else{
        result.status = 500
        result.error = error
    }
    return result
}

module.exports = {createResult}