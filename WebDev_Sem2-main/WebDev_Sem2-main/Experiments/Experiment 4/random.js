function GetData(data) {
    return new Promise((resolve, reject) => {
        setTimeout(() => {
            console.log("data", data);
            resolve("successful");
        }, 1000);
    });
}

let p = GetData(123);

const getPromise = () => {
    return new Promise((resolve, reject) => {
        console.log("I am a promise");
    });
};