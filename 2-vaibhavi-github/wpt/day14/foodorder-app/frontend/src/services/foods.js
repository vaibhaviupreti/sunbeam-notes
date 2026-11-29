import axios from "axios"
import { BASE_URL } from "./config"

export async function findAllFoods() {
    const url = BASE_URL + "/foods"
    const response = await axios.get(url)
    // if login is success, return (food)
    const resp = response.data
    if(resp?.status === 'success')
        return resp.data
    throw new Error(resp?.error)
}