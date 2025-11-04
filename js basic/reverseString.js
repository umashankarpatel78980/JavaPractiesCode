let arr=[1,2,3,4,2,1,3];
let arr1=arr.filter((value,index,self)=>self.indexOf(value)===index);
console.log(arr1);
