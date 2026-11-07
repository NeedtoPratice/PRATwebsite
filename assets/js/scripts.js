const welcome = document.getElementById("welcome");
const to = document.getElementById("to");
const intro = document.getElementById("intro");
const question = document.getElementById("question");
const otherWebProfiles = document.getElementById("otherWebProfiles");
let questionClicks = 0;

function setIntroState(active) {
  if (active) {
    welcome.textContent = "Well, COME";
    welcome.style.color = "red";
    to.style.color = "orange";
    to.textContent = "TO THE WEBSITE OF ";
  }
  else {
    welcome.textContent = "WeLc0mE";
    welcome.style.color = "purple";
    to.style.color = "yellow";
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
  questionClicks += 1;

  if (questionClicks === 1) {
    question.textContent = "NeedtoPratice";
    question.style.color = "green"
    question.style.textDecoration = "underline";
    question.style.animation= 
    "spin 5.0s linear infinite, pulse 1.5s ease-in-out infinite";
  }
  else if (questionClicks === 2) {
    otherWebProfiles.hidden =false;
    question.style.textDecoration = "";
    question.style.cursor = "default";
  }
 });
