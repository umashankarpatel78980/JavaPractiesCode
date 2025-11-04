console.log('hello');
//VARIABLE
//Automaticaly
Name="rohan"
name="Ashi"
console.log(name);
num=33
console.log(num);
floatNum=88.8
console.log(floatNum);
//var
//redeclear
var a=5;
var a=6;
console.log(a);
//reupdate
var b=3;
b=4;
console.log(b);
//globle scope
{
    b=9
}
console.log(b);

//let
// not-redeclear
// let c=4;
// let c=5;
//reupdate
let c=5;
c=6;
console.log(c);
//local scope
let d=3;
{
  let  d=100;
  console.log(d);
}
console.log(d);

//const
const e=34;
{
    const e=21;
    console.log(e);
    
}
console.log(e);
let x = null;
x=4
console.log(x);
let y;
console.log(typeof x);
console.log(typeof y);

function f1(str){
 let x=10;
}

f1("umashankar")

//console.log(z);//ReferenceError: document is not defined

var p=10;
var p=20;
 p=50;
//console.log(p); 
function print(){
  var p=3
  console.log(p);
}
console.log(p);
print();

//console.log(r);//undefined
 var r=10;
 //console.log(s);//ReferenceError: Cannot access 's' before initialization
 //let s=19;//temporal dead zone 


console.log("hii i am umashankar"+"i'm from khandwa");
console.log("hii i am umashankar","i'm from khandwa");
let name1='umashankar';
let grp=8;
console.log(`hii i am ${name1} i'm from ${grp} batch`);

let s=function(){
  console.log("my name is umashankar");
}
let code=(a,b)=>{ console.log("hello") 
  return a+b};
console.log(code(2,3));

let arr=[1,2,3,"ram",4,5,6,7];
console.log(arr);
for(let i=0;i<arr.length;i++){
  console.log(arr[i]);
  
}
arr.push(12);
console.log(arr);
arr.pop(12);
console.log(arr);
arr.unshift(12);
console.log(arr);
arr.shift(12);
console.log(arr);
let arr1=new Array([7,8,9,10,11,12])
console.log(arr.concat(arr1));
arr.pop(0);
console.log(arr);
arr.pop();

let zrr=[1,2,3,4,5,6,7]
console.log(zrr);
console.log(zrr.slice(2,4));
console.log(zrr);
console.log(zrr.splice(2,4));
console.log(zrr);
console.log(zrr.includes(4));
console.log(zrr.includes(7));
console.log(zrr);
console.log(zrr.lastIndexOf(5));
console.log(zrr.lastIndexOf(7));
console.log(zrr);

let res=[1,2,3,4,5,6,7,8];
let res1=res.map(i=>i*2);
console.log(res1);
let res2=res.filter(i=>{return i==4||i==2})
console.log(res2);

//for(let i=0;i<=4;i++){
  for(let j=0;j<=4;j++){
    console.log("*".repeat(j));
  }
//}

