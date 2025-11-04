//JavaScript => most popular programming language
// web page ,easy to learn ,object orinted ,scripting language(write text for perform task)
// crossplatform, translated 
//not compiled(it is execute on engines -> chrome-v8 engine,internet Explorer-chakra,mozilla-spider monkey)


console.log("--------------------(4)-----------------");
const accountId=144553
let accountEmail="umashankarpatel78980@gmail.com"
var  accountPassword="12345"
accountCity="jaipur"
let accountState  //undefined
//accountId=2  //not allowed
accountEmail="umashankarp78980@gmail.com"
accountPassword="56789"
accountCity="indore"
/* prefer not to use var becouse of issue in block scope and functional scope */
console.log(accountId);
console.table([accountId,accountEmail,accountPassword,accountCity,accountState]);

console.log("-------------------(5)----------------");

"use Strict"; //treat all js code as newer version
//alert(3+3);//we are using nodejs not browser 
// console.log(3+3) console.log("uma");
// consol.log(3
//            +
//           3);//code readability should be high
let name="umashankar" 
let age =21
let isLoggedIn=false   
let state= null   
let mobailNo;    //undefined
//     (PRIMITIVE DATATYPE)
//  number => 2 to power 53
//  bigint
//  string => ""
//  boolean => true/false
//  null => standalone value
//  undefined =>
//  symbol => unique
//     (NON-PRIMITIVE DATATYPE)
//  object
console.log(typeof "uma");//String
console.log(typeof age);//number
console.log(typeof null);//object
console.log(typeof undefined);//undefined

console.log("-------------------(6)----------------");
let score= 11;
let score1="11";
let score2="11abc";
let score3;
let score4=null;
let score5 =true;

console.log(typeof score);//number
console.log(typeof (score1));//string
console.log(typeof (score2));//string
console.log(typeof (score3));// undefind
console.log(typeof (score4));// object
console.log(typeof score5);//boolean


let valueInNumber=Number(score1);
console.log(valueInNumber);// 11
console.log( typeof valueInNumber);// number
let valueInNumber1=Number(score2);
console.log(valueInNumber1);// NaN => not a number
console.log( typeof valueInNumber1);//number
let valueInNumber2=Number(score3);
console.log(valueInNumber2);//NaN
let valueInNumber3=Number(score4);
console.log(valueInNumber3);//0
let valueInNumber4=Number(score5);
console.log(valueInNumber4);// 1 -> true,0 -> false

let isLoggedIn1 =true;
let isLoggedIn2 ="";
let isLoggedIn3 ="ram";
let isLoggedIn4 =false;
let booleanIsLoggedIn1 = Boolean(isLoggedIn1);
console.log(booleanIsLoggedIn1);//true
let booleanIsLoggedIn2 = Boolean(isLoggedIn2);
console.log(booleanIsLoggedIn2);//false
let booleanIsLoggedIn3 = Boolean(isLoggedIn3);
console.log(booleanIsLoggedIn3);//true
let booleanIsLoggedIn4 = Boolean(isLoggedIn4);
console.log(booleanIsLoggedIn4);//false

let someNumber=33;
let stringNumber=String(someNumber);
console.log(stringNumber);
console.log(typeof stringNumber);


console.log("-------------------(7)------------------");
let value = 3;
let nagValue = -value;
console.log(nagValue);// -3
console.log(2**3);// 2 ki power 3
console.log("1"+ 2 +2);//122
console.log(1 + 2 +"2");//32

let prePost=4;
console.log(++prePost);// 5
console.log(prePost++);// 5
console.log(++prePost);// 7

console.log("-------------------(8)------------------");
console.log("2">1);//true
console.log("02">1);//true
console.log(null>0);//false
console.log(null==0);//false
console.log(null>=0);//true
console.log("2"==2);//(loosy equality oprater) true => value == value
console.log("2"===2);//(stricy equality oprater) false => value/datatype === value/datatype

console.log("-------------------(9)------------------");
// PRIMITIVE DATATYPES ==>there are 7 types =>
//   String,Number,Boolean,Null,undifined,Symbol,BigInt    
let pDatatype1= "abc";
let pDatatype2=11;
let pDatatype3 =true;
let pDatatype4=null;
let pDatatype5;
let pDatatype6=Symbol('123');
let pDatatype7=123456789011223344556677889900n;//in last (n) is symbol of bigint datatype 

// NON-PRIMITIVE DATATYPE (REFERENCE)==> Array,Objects,Functions
let array1=["abc","pqr","xyz"];
console.log(typeof array1);//object

let object1={
    name:"umashankar",
    age:22
};
console.log(typeof object1);//object

let myFunction=function(){
    console.log("hello");
}
console.log(typeof myFunction);//function

console.log("-------------------(10)------------------");
// Stack memory => copy deta hai (primitive datatype)
let number=9685035259;
let newNumber=number;
console.log(number);//9685035259
console.log(newNumber);//9685035259
newNumber=7898076424;
console.log(number);//9685035259
console.log(newNumber);//7898076424

//heap memory => refrence deta hai(non-primitive datatype)
let userOne ={
    email:"user@google.com",
    upi:"user@ybl"
};
let userTwo=userOne;
console.log(userOne.email);//user@google.com
console.log(userTwo.email);//user@google.com
userTwo.email="uma@google.com";
console.log(userOne.email);//uma@google.com
console.log(userTwo.email);//uma@google.com

console.log("-------------------(11)------------------");

//-------(string)----------
const name1="uma";
const repoCount=50;
console.log(name1+ repoCount+"value");//uma50value
console.log(`Hello my name is ${name1} and my repo count is ${repoCount}`);

const gameName =new String('umashankar');//object
console.log(gameName[0]);//u
console.log(gameName.__proto__);//{}
console.log(gameName.length);//10
console.log(gameName.toUpperCase());//UMASHANKAR
console.log(gameName.charAt(4));//h
console.log(gameName.indexOf('h'));//4
console.log(gameName.replace('a','p'));//umpshankr
console.log(gameName.replaceAll('a','g'));//umgshgnkgr
console.log(gameName.includes('shan'));//true
console.log(gameName.concat("patel"));//umashankarpatel
console.log(gameName.substring(0,4));//umas
const newOne="  uma  ";
console.log(newOne);//"  uma  "
console.log(newOne.trim());//"uma"
const longString="this-is-my-pen";
console.log(longString.split("-"));//[ 'this', 'is', 'my', 'pen' ]

console.log("-------------------(12)------------------");
//----------(Number)----------
const scorenum=400;
console.log(scorenum);//400
const balance=new Number(100);
console.log(balance);//[Number: 100]
console.log(balance.toString().length);//3
console.log(balance.toFixed(1));//100.0
const otherNumber=123.8966;
console.log(otherNumber.toPrecision(4));//123.9
const hundreds=1000000;
console.log(hundreds.toLocaleString('en-IN'));//10,00,000

//-----------(Math)------------
console.log(Math);//object [math] {}
console.log(Math.abs(-4));//4
console.log(Math.round(4.6));//5
console.log(Math.ceil(4.6));//5
console.log(Math.ceil(4.4));//5
console.log(Math.floor(4.7));//4
console.log(Math.floor(4.2));//4
console.log(Math.max(1,3,4,7,2));//7
console.log(Math.min(1,3,4,7,2));//1
console.log(Math.random());//rendom number bitween 0 to 1 in point 
console.log(Math.random()*10+1);//if we want to get number greater than 1
console.log(Math.floor(Math.random()*10)+1);//minimum rounded value

console.log("-------------------(13)------------------");
//-----------(Date)---------
let myDate=new Date();
console.log(myDate.toString());// Sun Sep 29 2024 14:30:45 GMT+0530 (India Standard Time)
console.log(myDate.toDateString());// Sun Sep 29 2024
console.log(myDate.toLocaleString());// 29/9/2024, 2:31:51 pm
console.log(typeof myDate);//object
let myCreateDate=new Date(2023,0,23);//("2023-0-23")yyyy-mm-dd //("01-14-2023")dd-mm-yyyy
console.log(myCreateDate.toDateString());//Mon Jan 23 2023// day mm dd yyyy
let myCreateDate1=new Date(2023,0,23,5,3);
console.log(myCreateDate1.toLocaleString());// 23/1/2023, 5:03:00 am// dd/mm/yyyy,h:m:s
console.log(myCreateDate1.getTime());//1674430380000
let myTimeStamp=Date.now();
console.log(myTimeStamp);//1727601560069
console.log(Math.floor(Date.now()/1000));//1727601560
let newDate=new Date();
console.log(newDate);
console.log(newDate.getMonth());//8 starting month 0
console.log(newDate.getDay());//0    starting day 0 -> sunday
console.log(`The Month ${newDate.getMonth()} and the Day ${newDate.getDay()}`);
console.log(newDate.toLocaleString('default',{weekday:"long"}));//sunday

console.log("-------------------(14)------------------");
//-------------(Array)--------------
const myArr=[0,1,2,3,4,5,6];
const myBrr=['xyz',"abc",'pqr'];
const myCrr=new Array(1,2,3,4);
console.log(myArr);
//[
//   0, 1, 2, 3,
//    4, 5, 6
//  ]
console.log(myBrr);//[ 'xyz', 'abc', 'pqr' ]
console.log(myCrr);//[ 1, 2, 3, 4 ]
myCrr.push(7);
console.log(myCrr);//[ 1, 2, 3, 4, 7]
myCrr.pop();
console.log(myCrr);//[ 1, 2, 3, 4 ]
myCrr.unshift(9);
console.log(myCrr);//[ 9, 1, 2, 3, 4 ]
myCrr.shift();
console.log(myCrr);//[ 1, 2, 3, 4 ]
const newArr=myCrr.join();
console.log(myCrr);//[ 1, 2, 3, 4 ]
console.log(newArr);//1,2,3,4

// slice , splice
console.log("A",myCrr);//A [ 1, 2, 3, 4 ]
const myn1=myCrr.slice(1,3);
console.log(myn1);//[ 2, 3 ]
console.log("B",myCrr);//B [ 1, 2, 3, 4 ]
const myn2=myCrr.splice(1,3);
console.log(myn2);//[ 2, 3, 4 ]
console.log("C",myCrr);//C [ 1 ]
 
console.log("-------------------(15)------------------");
const another_array=[1,2,3,[4,5,6,],7,[8,9,1[4,5]]];
const real_another_array=another_array.flat(Infinity);
console.log(real_another_array);
console.log(Array.isArray("Hitesh"));//false
console.log(Array.from("Hitesh"));//[ 'H', 'i', 't', 'e', 's', 'h' ]
let a=100;
let b=200;
let c=300;
console.log(Array.of(a,b,c));//[ 100, 200, 300 ]

console.log("-------------------(16)------------------");
//object literals
// in pair => key : value
// symbol
const mySym=Symbol("Key1");
const jsuser={
    name:"Umashankar",
    age:18,
    location:"jaipur",
    email:"umashankarpatel78980@gmail.com",
    isLoggedIn:false,
    lastaloginDays:["monday","sunday"],
    "full Name":"Umashankar Patel",
    [mySym]:"mykey1",
    greeting: function() {
        return "Hello js user";
      },
      greetingTwo:function(){
        console.log(`Hello js user ${this.name}`);
    }
};
//(value access):
console.log(jsuser.email);//umashankarpatel78980@gmail.com
console.log(jsuser["email"]);//umashankarpatel78980@gmail.com
//console.log(jsuser.full name);//error accour
//console.log(jsuser."full Name");//error accour
console.log(jsuser["full Name"]);// Umashankar Patel
console.log(jsuser[mySym]);//mykey1
//(value change):
jsuser.email="umashankap78980@gmail.com";
console.log(jsuser.email);//umashankap78980@gmail.com
Object.freeze(jsuser);// now we can't change value after freeze the object
jsuser.email="umashankar78980@gmail.com";
console.log(jsuser.email);//umashankap78980@gmail.com
console.log(jsuser);
console.log(jsuser.greeting());
console.log(jsuser.greetingTwo());

console.log("-------------------(17)------------------");
//const tinderUser=new object();//singunton
const tinderUser1={};//non-singunton
tinderUser1.id="123abc";
tinderUser1.name="sammy";
tinderUser1.isLoggedIn=false;
console.log(tinderUser1);//{ id: '123abc', name: 'sammy', isLoggedIn: false }
console.log(Object.keys(tinderUser1));//[ 'id', 'name', 'isLoggedIn' ]
console.log(Object.values(tinderUser1));//[ '123abc', 'sammy', false ]
console.log(Object.entries(tinderUser1));//[ [ 'id', '123abc' ], [ 'name', 'sammy' ], [ 'isLoggedIn', false ] ]
console.log(tinderUser1.hasOwnProperty('isLoggedIn'));//true
console.log(tinderUser1.hasOwnProperty('isLogged'));//false

const regularUser={
    email:"some@gmail.com",
    fullname:{
        userfullname:{
             fristname:"umashankar",
             lastname:"patel"
        }
    }
};
console.log(regularUser.fullname.userfullname.fristname);//umashankar
const obj1={1:"a",2:"b"};
const obj2={3:"a",4:"b"};
const obj3={obj1,obj2};
console.log(obj3);//{ obj1: { '1': 'a', '2': 'b' }, obj2: { '3': 'a', '4': 'b' } }
const obj4=Object.assign(obj1,obj2);//(target,source)
console.log(obj4);//{ '1': 'a', '2': 'b', '3': 'a', '4': 'b' }
const obj5=Object.assign({},obj1,obj2);//(target,source)
console.log(obj5);//{ '1': 'a', '2': 'b', '3': 'a', '4': 'b' }
const obj6={...obj1,...obj2};//splet opretor
console.log(obj6);//{ '1': 'a', '2': 'b', '3': 'a', '4': 'b' }

console.log("-------------------(18)------------------");
//de-structur
const course={
    coursename:"js in hindi",
    price:"999",
    courseInstructor:"hitesh"
}
console.log(course.courseInstructor);
const{courseInstructor}=course;
console.log(courseInstructor);//hitesh
const{courseInstructor:instructor}=course;
console.log(instructor);//hitesh

//api => json(java script object notation)
// {
//     "name":"umashankar",
//     "course":"javaScript",
//     "price":"free"
// }

// [
//     {},
//     {},
//     {}
//  ]
