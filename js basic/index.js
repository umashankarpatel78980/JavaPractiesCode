document.addEventListener('DOMContentLoaded', function() {
    const button = document.getElementById('myButton');
    button.addEventListener('click', function() {
        alert('Button clicked!');
    });
});
let e = document.querySelector('#myButton');
e.addEventListener('click', function(event){
    console.log("hello "+event.target.textContent);
});