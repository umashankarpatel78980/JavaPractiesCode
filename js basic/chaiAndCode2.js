console.log("-------------------(26)------------------");
// if(conditon){}(true/false)
// <,>,<=,>=,==,!=,===,!==
// &&,||,!
const isUserLoggedIn=true;
if(isUserLoggedIn){ 
    console.log("isUserLoggedIn");
}
if(2=="2"){ 
    console.log("executed");
}
if(2==="2"){ 
    console.log("executed");
}
else{
    console.log("not executed");
}

const balace=1000;
if(balace>500) console.log("test");
// if(balace>500) console.log("test"),console.log("test2");

const userLoggedIn=true;
const debitCard=true;
loggedInFromGoogle=false;
loggedInFromEmail=true;
if(userLoggedIn&&debitCard){
    console.log("Allow to buy course");
}
if(loggedInFromGoogle||loggedInFromEmail){
    console.log("user logged in");
}

const month=3
switch(month){
case 1:console.log("january");break;
case 2:console.log("feb");break;
case 3:console.log("march");break;
case 4:console.log("april");break;
default:console.log("default case match");break;
}

//falsy value => false,0,-0,BigInt 0n,"",Null,undefined,NaN
//truthy value => "0",'false'," ",[],{},function(){}
const useremail="uma123@gmail.com";
if(useremail){
    console.log("Got user email");
}else{
    console.log("Don't have user email");
}
const emptyarr=[];
if(emptyarr.length===0){
    console.log("Array is empty");
}
const emptyobj={};
if(Object.keys(emptyobj).length===0){
    console.log("object is empty");
}

//Nullish Coalescing Operator (??): null undefined
let val1;
//val1= 5 ?? 10;//5
//val1=null ?? 10;//10
//val1= undefined ??15;//undefined
//val1= null ?? 10 ?? 20;//10

//Terniry oprator
const iceTeaPrice=100;
iceTeaPrice>=80? console.log("less than 80"):console.log("more than 80");

console.log("-------------------(27)------------------");
//for loop
for (let i = 0; i <=10; i++) {
    const element =i;
    if(i==5){
        console.log(i," is best number");
    }
    console.log(element);
}
// Nested loop
for (let i = 1; i <=10; i++) {
    console.log(`Outer loop value: ${i}`);
    for(let j =1;j<=10;j++){
        //console.log(`inner loop value: ${j} and inner loop ${i}`);
        console.log(i+'*'+j+'='+ i*j);
    }
}
// break keyword
for(let i=1;i<=20;i++){
    if(i==5){
        console.log(`Detected 5`);
        break;
    }
    console.log(`value of i is ${i}`);
} 
//continue keyword
for(let i=1;i<=20;i++){
    if(i==5){
        console.log(`Detected 5`);
        continue;
    }
    console.log(`value of i is ${i}`);
}

console.log("-------------------(28)------------------");
//while loop
let myarr=['ram','raj','ramu ','rahul'];
let arr=0;
while (arr<myarr.length) {
    console.log(`value is ${myarr[arr]}`);
    arr=arr+1;
}
//do-while loop
let score=11;
do{
 console.log(`score is ${score}`);
 score++;
}while (score<=10) ;
    
console.log("-------------------(29)------------------");
//for of loop => use for iterate on array & string
const arr1=[1,2,3,4,5];
for (const num of arr1) {
    console.log(num);
}
const greetings="Hello World";
for (const greet of greetings) {
    console.log(`each char is ${greet}`);
}
//maps => it is a object,store unique value  in form of (key,value)pair and not have duplicat value
const map=new Map();
map.set('IN',"India");
map.set('USA',"United State of America");
map.set('Fr',"France");
map.set('IN',"India");//not store this value
console.log(map);//Map(3) { 'IN' => 'India', 'USA' => 'United State of America', 'Fr' => 'France' }
for (const key of map) {
    console.log(key);//[ 'IN', 'India' ][ 'USA', 'United State of America' ][ 'Fr', 'France' ]
}
for (const [key,value] of map) {
    console.log(key,':-',value);//IN :- India USA :- United State of America Fr :- France
}
const myObject ={
    game1:'nfs',
    game2:'spiderman'
};//we can't iterate object using for-of loop 
// for (const [key,value] of myObjects) {
//     console.log(key,':-',value);//error
// }

//for-in loop => use for iterate on object and also we can use for-in loop on array & string
const myObject1 ={
    js:'JavaScript',
    cpp:'c++',
    rb:'ruby'
}
for (const key in myObject1) {
    console.log(`${key} shourtcut is for ${myObject1[key]}`);
    //js shourtcut is for JavaScript   cpp shourtcut is for c++    rb shourtcut is for ruby
}

//for-each loop(method)
const coding=['js','rube','java','c++','c'];
coding.forEach(function(value) {
    console.log(value);
});

coding.forEach(value => {
    console.log(value);
});

function printme(item){
    console.log(item);
};
coding.forEach(printme);

coding.forEach(function(value,index,arr) {
    console.log(value,index,arr);//js 0 [ 'js', 'rube', 'java', 'c++', 'c' ]...........................
});

const mycoding=[
    {languageName:"javaScript",
        languageFileName:"js"
    },
    {languageName:"java",
        languageFileName:"java"
    },
    {languageName:"python",
        languageFileName:"py"
    }
]
mycoding.forEach((item)=>{
    console.log(item.languageName);
})

console.log("-------------------(30)------------------");
//we can't return value in forEach() 
//we can return value in filter()
//filter (method)
const myNum=[1,2,3,4,5,6,7,8,9,10];
const newNum=myNum.filter((num)=>num>5);
console.log(newNum);//[ 6, 7, 8, 9, 10 ]

const myNum1=[1,2,3,4,5,6,7,8,9,10];
const newNum1=[];
myNum1.forEach((num)=>{
    if(num>5){
        newNum1.push(num)
    }
});console.log(newNum1);//[ 6, 7, 8, 9, 10 ]
//let userBooks=books.filter((bk)=>bk.genre==="History");
//console.log(userBooks);
//let userBooks=books.filter((bk)=>{return bk.pubish>=1995 && bk.genre==="History");
//console.log(userBooks);

const myNum2=[1,2,3,4,5,6,7,8,9,10];
const newNums=myNum2.map((num)=>num+10);
console.log(newNums);//[11, 12, 13, 14, 15, 16, 17, 18, 19, 20]

//chainning
const num=myNum2.map((num)=>num*10).map((num)=>num+1).filter((num)=>num>=40);
console.log(num);//[10,20,30,40,50,60,70,80,90,100]=>[11,21,31,41,51,61,71,81,91,101]=>[41, 51,  61, 71,81, 91, 101]

// reduce()
const mynum3=[1,2,3,4];
const initialValue=0;
let myTotal=mynum3.reduce(function(accumlator,currentValue){return accumlator+currentValue},initialValue);
//accumlator=intialValue at only frist time
console.log(myTotal);//10
myTotal=mynum3.reduce((accumlator,currentValue)=>accumlator+currentValue,initialValue);
console.log(myTotal);//10
