console.log("-------------------(31)------------------");
//DOM (Document Object Modal) dom manupulation
//                     Window
//                       |
//                    DOcument
//                       |
//                      HTML
//                      /  \
//                  Head    Body
//                 /   /       |
//             title  meta     div - attribute
//               /     |          /      \
//      text node  attribute    h1         p
//                             /  \         \
//                    attribute  text node   text node 

console.log("-------------------(32)------------------");
//All dom selectors nodelist and HTML collection
//dom1.html

console.log("-------------------(33)------------------");
//dom2.html

console.log("-------------------(34)------------------");
// dom3.hthl

console.log("-------------------(35)------------------");
// project 1 colorChanger
// project 2 BMIGenertor
// project 3 DigitalClock
// project 4 NumberGuessingGame

console.log("-------------------(36)------------------");
// java script me sabhi events sequencially run hote hai
//if we click on the (id='owl')content so give massage that 'owl clicked' 
document.getElementById('owl').onclick=function(){
    alert("owl clicked");
}
// best choise is eventlitener because it's give propogation ability  
document.getElementById('owl').addEventListener( 'click',function(){
    alert("owl clicked");
});
//attachEvent()

// type,timestamp,defaultPrevented
// target,toElement,srcElement,currentTarget
// clintX,clintY,screenX,screenY
// altkey,ctrlkey,shiftkey,keyCode
document.getElementById('owl').addEventListener( 'click',function(e){
    console.log(e);
},false);

//event propogation //true/false
// if we click frist child content so frist display child content after parent content will display through bubling
document.getElementById('image').addEventListener( 'click',function(e){
    console.log("clicked inside the ul");
},true);

document.getElementById('owl').addEventListener( 'click',function(e){
    console.log("owl clicked");
},false);

//stop propogation
//it is used for previent bubling 
document.getElementById('owl').addEventListener( 'click',function(e){
    console.log("owl clicked");
},false);

document.getElementById('owl').addEventListener( 'click',function(e){
    console.log("owl clicked");
    e.stopPropagation();
},false);

//preventDefault
// is is used for prevent default action like form submition,button click etc
document.getElementById('google').addEventListener( 'click',function(e){
    e.preventDefault();
    e.stopPropagation();
    console.log("google clicked");
},false);

document.querySelector('#images').addEventListener('click',function(e){
    console.log(e.target.parentNode);
    let removeit=e.target.perentNode;
    removeit.remove();
    //removeit.parentNode.removeChild(removeit); 
});
document.querySelector('#images').addEventListener('click',function(e){
    console.log(e.target.tagName);
    if(e.target.tagName==='IMG'){ 
        console.log(e.target.id);
        let removeit=e.target.perentNode;
        removeit.remove();
    }
});

console.log("-------------------(37)------------------");
//async code

//javascript is a synchronous(one by one execute code),single threaded(ek hi thread per sab execute hoga)

//execution context => execute one line of code at a time(each operation waits for the last one to complete before executing)

//blocking code => block the flow of program -> read file sync
//non-blocking code => does not block execution -> read file async

console.log("-------------------(38)------------------");
//project1 unlimitedColor based on async
//project2 keyboardcheck

console.log("-------------------(39)------------------");
// api.github.com/users/(username)   and randomuser.me
// api padne ki website => json formatter
// api request => XMLHttpRequest
// console.log(); => debugging tool,ye runtime engut karta hai,
// v8 ke under scr ke under d8 me jo =>d8-console.cc hi console.log(); hai or interner working bhi
