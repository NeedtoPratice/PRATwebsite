const welcome = document.getElementById("welcome");
const to = document.getElementById("to");
const intro = document.getElementById("intro");
const question = document.getElementById("question");
const otherWebProfiles = document.getElementById("otherWebProfiles");
let questionClicks = 0;

function setIntroState(isHover) {
  if (isHover) {
    welcome.textContent = "Well, COME";
    to.textContent = "TO THE WEBSITE OF ";

    switchColor(welcome, randomColor());
    switchColor(to, randomColor());
  }
  else {
    welcome.textContent = "WeLc0mE";
    to.textContent = "to the website of ";

    switchColor(welcome);
    switchColor(to);
  }
}

function randomColor() {
  const hue = Math.floor(Math.random() * 360);
  return `hsl(${hue}, 75%, 65%)`;
}

function switchColor(element, color) {
  if (element.dataset.originalColor === undefined) {
    element.dataset.originalColor = getComputedStyle(element).color;
  }

  if (color === undefined) {
    element.style.color = element.dataset.originalColor;
  } else {
    element.style.color = color;
  }
}

const texts = document.querySelectorAll(
  "#welcome, #to, #question, #splash, #otherWebProfiles a"
);

texts.forEach(function(element){
  element.style.color = randomColor();
});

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
    question.style.color = randomColor();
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
