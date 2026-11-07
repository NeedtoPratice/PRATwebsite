const welcome = document.getElementById("welcome");
const to = document.getElementById("to");
const intro = document.getElementById("intro");
const question = document.getElementById("question");

function setIntroState(active) {
  if (active) {
    welcome.textContent = "Well, COME";
    welcome.style.color = "red";
    to.textContent = "TO THE WEBSITE TO ";
  }
  else {
    welcome.textContent = "WeLc0mE";
    welcome.style.color = "purple";
    to.textContent = "to the website of ";
  }
}

intro.addEventListener("mouseenter", function(){
  setIntroState(true);
 });

intro.addEventListener("mouseleave", function(){
  setIntroState(false);
  });

question.addEventListener("click", function(){
  question.textContent = "NeedtoPratice";
  question.style.color = "green"
  question.style.animation= 
    "spin 5.0s linear infinite, pulse 1.5s ease-in-out infinite";
});
