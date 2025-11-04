console.log("-------------------(19)------------------");
function addTwoNumber(num1,num2){/*parameter*/
    console.log(num1+num2);
}
addTwoNumber;//refrence
addTwoNumber(/*argument*/);//NaN(Not a Number)
addTwoNumber(3,4);//7
addTwoNumber(3,"4");//34
addTwoNumber(3,"a");//3a
addTwoNumber(3,null);//3
addTwoNumber(3,true);//4

function addTwoNumber1(num1,num2){/*parameter*/
    let result=num1+num2;
    return result;
    //return num1+num2;
}
const result=addTwoNumber1(12,13);
console.log("result : ",result);//result :  25

console.log("-------------------(20)------------------");
function loginUserMassage(username){
//function loginUserMassage(username="sum"){//in this case if block not execute whenever
    if(username===undefined){//(!username)
        console.log("please enter a username");
        return;
    }
    return `${username} just logged in`;
}
console.log(loginUserMassage("umashankar"));//umashankar just logged in
console.log(loginUserMassage(""));// just logged in
console.log(loginUserMassage());//please enter a username   undifined 

function calculateCardPrice(...num1){//rest opretor
      return num1;
}
console.log(calculateCardPrice(200,400,500,2000));//[ 200, 400, 500, 2000 ]

// use object in function
const user={
    username:"ram",
    price:199
}
function handleObject(anyobject){
    console.log(`Usename is ${anyobject.username} and price is ${anyobject.price}`);
}
handleObject(user);//Usename is ram and price is 199
handleObject({username:"ram",price:199});//Usename is ram and price is 199

//use array infunction
const arr=[12,32,45,32];
function returnSecondValue(getArray){
    return getArray[1];
}
console.log(returnSecondValue(arr));//32
console.log(returnSecondValue([100,200,300,400]));//200

console.log("-------------------(21)------------------");
let a=10;const b=20;var c=30;
console.log(a,b,c);
if(true){
    let p=100;//local scope and changeable
    const q=200;//local scope and unchangeable
    var r=300;//globle scope and changeable
}
//console.log(p);// local scope or blocked scope
//console.log(q);// local scope or blocked scope
console.log(r);//globle scope

console.log("-------------------(22)------------------");
//closures=> function within function
//scope in function
function one(){
const username="umashankar";
function two(){
    const website="youtube";
    console.log(username);//umashankar
}
//console.log(website);//error occure because we can't feach inner function property
two();
}
one();

// scope in if-else
if(true){
    const username="umashankar";
    if(username=="umashankar"){
        const website="youtube";
        console.log(username+website);// umashankar youtube
    }
    //console.log(website);//error occure because we can't feach inner function property
}
//console.log(username);//error occure because we can't feach inner function property

console.log(addone(5));//6
function addone(num){
    return num+1;
}
//addone();//execute but not diplay output becouse don't log the output

//console.log(addTwo(5));//if we assine the funtion in variable so we can't call the function before the declaration
const addTwo= function(num){
    return num+1;
}
//addTwo(5);//execute but not diplay output becouse don't log the output

console.log("-------------------(23)------------------");
// this => refer the current constand and apply only object type data
const user1={
    username:"umashankar",
    price:999,
    welcomeMassage:function(){
        console.log(`${this.username}, welcome to website`);
        console.log(this);
    }
}
user1.welcomeMassage();//umashankr, welcome to website
//using this keyword { username: 'umashankar', price: 999,welcomeMassage: [Function: welcomeMassage]}
user1.username="spatel";
user1.welcomeMassage();//spatel, welcome to website
//using this keyword { username: 'spatel', price: 999,welcomeMassage: [Function: welcomeMassage]}
console.log(this);//{}

//Arrow function
//function syntex =>
const chai=function(){
    let username="umashankar"
    console.log(this.username);//undefined
}
chai();
// arrow function syntex =>
const code= (num1,num2) => {
    let username="umashankar"
    console.log(this.username);//undefined
}
console.log(code(2,3));//5

const code1= (num1,num2) =>{ return num1+num2 };//explicitlly
console.log(code1(3,7));//10

const code2= (num1,num2) =>(num1+num2);//implicitlly
console.log(code2(7,7));//14

const code3= (num1,num2) =>num1+num2;//implicitlly
console.log(code3(3,7));//10

//const code4= () =>(username:"umashankar");// if we want to return object so perenthecis is important
//console.log(code4());// 

const code5= () =>({username:"umashankar"});
console.log(code5());//{ username: 'umashankar' }

console.log("-------------------(24)------------------");
//(IIFE) =>immediatly invoked function expression(it's used for sudenlly execution after creating funtion)
//globle scope ke polution se problem hoti hai usko htane ke liye (IIFE) ka use kiya jata hai
//Named IIFE
(function chaiAndCode(){
    console.log(`DataBase connection`);
})();
// unnamed IIFE
( (name) => {
   console.log(`DataBase connection two ${name}`);
})("sharma");

console.log("-------------------(25)------------------");
//               Javascript Execution Context
//                             /\
//                            /  \
//  {}globel execution context    function execution context
//               |                             
//refer Kiya Jata Hai(this)    

//                         js code
//                            /\
//       memory Creation phase   execution phase 
//                |                       |
//  sabhi variable ko undefined      jo value assing ki thi unki value
//    assing kiya jata hai            and Arthmetic opration 
