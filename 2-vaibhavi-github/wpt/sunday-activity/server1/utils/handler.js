function createResult(error,result){
    if(error){
        return {status:500, error}
    }else{
        return {status:200, result}
    }
}
module.exports = {createResult}