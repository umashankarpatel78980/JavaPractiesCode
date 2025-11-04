console.log("-------------------(40)------------------");
// promise => future me ja ke execute hota hai
//promise creation =>
const promiseOne=new Promise(function(resolve,reject){
//do an async task, DB calls, cryptography, network
setTimeout(function(){
    console.log('Async task is compelete');
    resolve();
},1000)
});
promiseOne.then(function(){
    console.log("promise consumed");
});

new Promise(function(resolve,reject){
    setTimeout(function(){
        console.log('Async task 2 compelete ');
        resolve();
    },1000);
}).then(function(){
    console.log("Async 2 resolved");
});

//data consuption and feach the value
const promiseThree=new Promise(function(resolve,reject){
    setTimeout(function(){
        resolve({username:"chai",email:"chai@example.com"})
    },1000);
})
promiseThree.then(function(user){
    console.log(user);
})

const promiseFour=new Promise(function(resolve,reject){
    setTimeout(() => {
        let error=false;//true;//
        if(!error){
            resolve({username:"umashankar",password:"1234"});
        }else{
            reject("ERROR: somthing went wrong");
        }
    }, 1000);
});
promiseFour.then((user)=>{//then jo he wo resolve ki value ko recive karta hai
    console.log(user);
    return user.username;
}).then((username)=>{// nested then privious then ki sub value ko recive karta hai
    console.log(username);
}).catch(function(error){// catch reject ki error ko recive karta hai
    console.log(error);
}).finally(()=>{// finally display the value after resolved or rejected
    console.log("the promise is either resolved or rejected");
})


const promiseFive=new Promise(function(resolve,reject){
    setTimeout(() => {
        let error=false;//true;//
        if(!error){
            resolve({username:"javascript",password:"1234"});
        }else{
            reject("ERROR: JS went wrong");
        }
    }, 1000);
});
async function consumePromiseFive(){
    try{
        const response=await promiseFive 
        console.log(response);
        console.log(response.username);
    }
    catch(error){
        console.log(error);
    }
    finally{
        console.log("the promise is either resolved or rejected");
    }
}
consumePromiseFive();

console.log("-------------------(41)------------------");
async function getAllUsers(){
    try{
        const response=await fetch('https://jsonplaceholder.typicode.com/users');
        const data=await response.json();
        console.log(data);
    }
    catch(error){
        console.log("ERROR:",error);
    }
}

fetch('https://jsonplaceholder.typicode.com/users')
.then((response)=>{return response.json();})
.then((data)=>{console.log(data);})
.catch((error)=>{console.log(error);});

console.log("-------------------(42)------------------");
// ES-6 
// object oriented
// object literal
const user={
    username:"umashankar",
    address:"chichgohan",
    signedIn:true,
    getUserDetails:function(){
        console.log("Got user details from database");
        //console.log(username);//error
        console.log(this.username);//umashankar
        console.log(this);//{username:'umashankar',address:'chichgohan',signedIn:true,getUserDetails:[Function: getUserDetails]}
    }
}
console.log(user.username);
console.log(user.getUserDetails());
console.log(this);//{}

function User(username,loginCount,isLoggedIn){
    this.username=username;
    this.loginCount=loginCount;
    this.isLoggedIn=isLoggedIn;
    this.greeting=function(){
        console.log(`welcome ${this.username}`);
    }
   // return this;
}
const userOne=new User("hitesh",12,true);
const userTwo=new User("umashankar",13,false);
console.log(userOne);//User { username: 'hitesh', loginCount: 12, isLoggedIn: true, greeting: [Function (anonymous)] }
console.log(userTwo);//User { username: 'umashankar', loginCount: 13, isLoggedIn: false, greeting: [Function (anonymous)] }

//instansof in javascript

console.log("-------------------(43)------------------");

//classes
class User1{
    constructor(username,email,password){
       this.username=username;
       this.email=email;
       this.password=password;
    }
    enccryptPassword(){
        return `${this.password}abc`
    }
    changeUserName(){
        return `${this.username.toUpperCase()}`
    }
}
const chai=new User1("chai","chai@gmail.com","123");
console.log(chai.enccryptPassword);//123abc
console.log(chai.changeUserName());//CHAI

//behide the scene
function User(username,email,password){
    this.username=username;
    this.email=email;
    this.password=password;
}
User.prototype.enccryptPassword=function(){
    return `${this.password}abc`
}
User.prototype.enccryptPassword=function(){
    return `${this.username.toUpperCase()}`
}
const tea=new User1("tea","tea@gmail.com","123");
console.log(tea.enccryptPassword);//123abc
console.log(tea.changeUserName());//TEA

//inheritance
class User2{
    constructor(username){
        this.username=username;
    }
    logme(){
        console.log(`USERNAME IS ${this.username}`);
        
    }
}
class Teacher extends User2{
    constructor(username,email,password){
        super(username);
        this.email=email;
        this.password=password;
    }
    addCourse(){
        console.log(`A new Course was added by ${this.username}`)
    }
}
const chai1=new Teacher("chai","chai@teacher.com","123");
chai1.addCourse();//A new Course was added by chai
const masalaChai=new User2("masalaChai");
masalaChai.logme();
console.log(chai===masalaChai);//false
console.log(chai1 instanceof User2);//
console.log(chai1 instanceof Teacher);

//staticProperte

//call 

console.log("-------------------(46)------------------");
//bind.html
console.log("-------------------(47)------------------");
     // console.log(Math.PI);//3.141592653589793
     // Math.PI=5;//override nhi hoti hai 
     // console.log(Math.PI);//3.141592653589793
//getOwnPropertyDescriptor() ka use object ki hidding property ki jankari nikalne ke liye kiya jata hai
const descripter=Object.getOwnPropertyDescriptor(Math,"PI");
console.log(descripter);//{value: 3.141592653589793,writable: false,enumerable: false,configurable: false}

const chai11={
    name:'ginger chai',
    price:250,
    isAvailable:true,
    orderchai:function(){
      console.log("chai nhi bni");
    }
}
console.log(chai11);//{ name: 'ginger chai', price: 250, isAvailable: true }
console.log(Object.getOwnPropertyDescriptor(chai11));//undefined
console.log(Object.getOwnPropertyDescriptor(chai11,"name"));//{value: 'ginger chai',writable: true,enumerable: true,configurable: true}

Object.defineProperty(chai,"name",{
    writable:false,enumerable:false //true=>name:ginger chaiprice:250 isAvailable:true orderchai:function(){console.log("chai nhi bni");}
})
console.log(Object.getOwnPropertyDescriptor(chai,"name"));//{value: 'ginger chai',writable:false,enumerable: false,configurable: true}

//object ke uper itrate karne ke liye
//for (const [key,value] of Object) {//object is not defined
for (let [key,value] of Object.entries(chai)) {
    console.log(`${key}:${value}`);//price:250 isAvailable:true orderchai:function(){console.log("chai nhi bni");}
    if(typeof value!='function'){ 
    console.log(`${key}:${value}`);//price:250 isAvailable:true 
}
}

console.log("-------------------(48)------------------");
//getter setter and stack overflow

//class base
class Temp{
    constructor(email,password){
        this.email=email,
        this.password=password//yaha par bhi value (assin/set) ho rhi hai
    }
    get email(){
        return this._email.toUpperCase();
    }
    set email(value){//stronger compare to constroctor
        this._email=value;//yaha par bhi value (assin/set) ho rhi hai
    }
    get password(){
        return `${this._password}ram`;
    }
    set password(value){//stronger 
        this._password=value;//yaha par bhi value (assin/set) ho rhi hai
    }
}
const hitesh=new User1("umashankar@.ai","123");
console.log(hitesh.password);//123ram
console.log(hitesh.email);//UMASHANKAR@.AI

//function base
function Users(email,password){
    this._email=email;
    this._password=password;
    Object.defineProperty(this,'email',{
        get:function(){return this._email.toUpperCase()},
        set:function(){ this._email=value}
    })
    Object.defineProperty(this,'password',{
        get:function(){return this._password.toUpperCase()},
        set:function(){ this._password=value}
    })
}
const code=new Users("chai@.ai","chai");//object function
console.log(code._password);//chai
console.log(code._email);//chai@.ai

//object base
const temp={
    _email:'code@123gmail.com',
    _password:'abc',
    get email(){return this._email.toUpperCase();},
    set email(value){this.email=value},
    get password(){return this._password.toUpperCase();},
    set password(value){this._password=value}
}
const tea1=Object.create(Temp);
console.log(tea1.email);//CODE@123GMAIL.COM
console.log(tea1.password);//ABC

console.log("-------------------(49)------------------");
//lexical scoping and closures
//inner function outer function ki properties access kar sakta hai
//but outter function inner function ki properties access nhikar sakta
function init(){
    let name="Mozzila";
    function displayName(){
        console.log(name);
    }
    displayName();
}
init();

//closures
//is me funtion nhi return hota yha par pura lexical scope retun hota hia
function makeFunc(){
    const name="crome"
    function displayName(){
        console.log(name);
    }
    return displayName;
}
const myFunc=makeFunc();
myFunc();

//closure.html

console.log("-------------------(49)------------------");
// story
console.log("------------------(50)--------------------");
// JSVU(javascript version updater)

//const arr=[];
//%DebugPrint(arr);

// %debugging ke liye v8-debugging engine kause kiya jata hai
// usko downllode karna hoga

//javascript me array two typs ke hai
// 1) continious(PACKED) 2) Holey
// optimize three type se hota hai
//1)  SMI(small integer) 2)packed element 3)double(float,string, function)

const arrTwo=[1,2,3,4,5];
//PACKED_SMI_ELEMENT
arrTwo.push(6.0);
//PACKED_DOUBLE_ELEMENT
arrTwo.push('7');
//PACKED_PACKED_ELEMENT

//ek bar ese PACKED_SMI_ELEMENT se PACKED_DOUBLE_ELEMENT banane ke bad ham use wapas se PACKED_SMI_ELEMENT 
// nhi bana sakte PACKED_DOUBLE_ELEMENT ko delete karne ke bad bhi ham PACKED_SMI_ELEMENT nhi bana sakte
 
arrTwo[10]=11;
// yaha par 5 length tak hi element hai lekin hamne 10 index par element put kiya hai to yee
//HOLEY_ELEMENT ban gya hai kyoki isme multiple types included hai(number ,float ,gap  hai)
const arrThree=[1,2,,4,5];
//Holey_SMI_ELEMENT

console.log(arrTwo);//[1,2,3,4,5,6,'7',<3 empty item>,11]
console.log(arrTwo.length);//11
console.log(arrTwo[9]);//undefined
console.log(arrTwo[12]);//undefined

//bound check
//hasOwnProperty(arrTwo,9);
//hasOwnProperty(arrTwo.prototype,10);
//hasOwnProperty(Object.prototype,10);

//optimized => continious(PACKED) array => SMI > Double > Pacaked
//          => Holey array => H_SMI > H_Double > H_Pacaked