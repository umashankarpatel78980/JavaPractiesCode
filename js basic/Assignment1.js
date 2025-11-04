//  Write a program to find length of a string.
let s='umashankar patel'
console.log(s.length)//16

/*   Write a program to take two strings as input from the user.
 Confirm that the strings are equal*/

//  let string1 = prompt("Enter the first string:");
//  let string2 = prompt("Enter the second string:");
//  if (string1 === string2) {
//    alert("The strings are equal.");
//  } else {
//    alert("The strings are not equal.");
//  }

/*  Write a program to find total number of alphabets,
 digits or special character in a string.*/
let s4="umashankarpatel78980@gmail.com";
let alpCount=0;
let digCount=0;
let speCount=0;
for(let i=0;i<s4.length;i++){
    let char=s4[i];
    if(char>="a"||char<="z"||char>="A"||char<="Z"){
        alpCount++;
    }else if(/[0-9]/.test(char)){
        digCount++;
    }else{
        speCount++;
    }
}
console.log("alpCount=",alpCount,"digCount=",digCount,"speCount=",speCount);//alpCount= 23 digCount= 5 speCount= 2

/*  Write a program to convert lowercase string to uppercase.*/
let s5="umashankarpatel";
console.log(s5.toUpperCase());//UMASHANKARPATEL

/*  Write a program to find reverse of a string. */
function reverse(str){
    let reverse="";
    for(let i=str.length-1;i>=0;i--){
     reverse+=str[i];
    }
    return (reverse);
}
console.log(reverse("UmashankarPatel"));


/*  Write a program to convert string into lowercase without any library function. */
let lowerStr=(str)=>{
    let lowercase="";
    for(let i=0;i<str.length;i++){
        let a=str.charCodeAt(i);
        if (a >= 65 && a <= 90) {
        lowercase += String.fromCharCode(a + 32);
        } else {
        lowercase += str[i];
        }
    }
     return lowercase;
}
console.log(lowerStr("UmaShAnKar pATel"));

/*  Write a program to accept a string and check if it is palindrome or not? */
function palindrom(str){
let rev="";
for(let i=str.length-1;i>=0;i--){
 rev+=str[i];
}
if(str.toLowerCase()===rev.toLowerCase()){
    return "String is palindrom";
}else{
    return "String is not palindrom";
}
}
console.log(palindrom("naman"));


/*  Write a program to count total number of vowels and consonants in a string.*/
function countvowelConstand(str){
    let vowel=0;
    let consonants=0;
    str=str.toLowerCase();
  for(let i=0;i<str.length;i++){
    if(str[i]=="a"||str[i]=="e"||str[i]=="i"||str[i]=="o"||str[i]=="u")  vowel++;
    else consonants++;
   }
 console.log("vowel ="+vowel," consonants ="+consonants);
}
countvowelConstand("Umashankar Patel");

/*  Write a program to find first occurrence of a character in a given string.*/
 function firstOccurrence(str,char){
    str=str.toLowerCase();
    let index=str.indexOf(char);
    if (index !== -1) {
        return `The first occurrence of '${char}' is at index ${index};`
    } else {
        return `Character '${char}' not found.`;
    }
 }
 console.log(firstOccurrence("Umashankar",'a'));
 
 /* write a function that check if two string are anagrams of each other */
 let str1='listen';
 let str2='silent';
 let count=0;
 if(str1.length==str2.length){
    for(let i=0;i<str1.length;i++){
        for(let j=0;j<str2.length;i++){
            
        }
    }
 }
 